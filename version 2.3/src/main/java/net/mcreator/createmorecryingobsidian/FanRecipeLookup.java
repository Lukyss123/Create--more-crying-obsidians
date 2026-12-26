package net.mcreator.createmorecryingobsidian;

import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import com.simibubi.create.content.processing.recipe.StandardProcessingRecipe;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

public class FanRecipeLookup {

	public record Output(ItemStack stack, float chance) {}

	public record Match(ResourceLocation recipeId, List<Output> outputs) {}

	private static final class SideCache {
		RecipeManager manager = null;
		int recipeCount = -1;
		int configVersion = -1;
		List<Pattern> replaced = List.of();
		final Map<String, Optional<Match>> matches = new HashMap<>();
	}

	private static final SideCache CLIENT = new SideCache();
	private static final SideCache SERVER = new SideCache();

	private static List<Pattern> compile(List<String> globs) {
		List<Pattern> list = new ArrayList<>();
		for (String g : globs) {
			if (g == null || g.isBlank()) continue;
			String[] parts = g.trim().split("\\*", -1);
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < parts.length; i++) {
				if (i > 0) sb.append(".*");
				sb.append(Pattern.quote(parts[i]));
			}
			list.add(Pattern.compile(sb.toString()));
		}
		return list;
	}

	private static List<String> collectReplaces(RecipeManager rm) {
		List<String> globs = new ArrayList<>();
		if (WindProcessingRecipes.WIND_PROCESSING == null) return globs;
		for (RecipeHolder<WindProcessingRecipe> h : rm.getAllRecipesFor(WindProcessingRecipes.WIND_PROCESSING))
			globs.addAll(h.value().getReplaces());
		return globs;
	}

	private static synchronized SideCache cache(Level level) {
		SideCache c = level.isClientSide() ? CLIENT : SERVER;
		RecipeManager rm = level.getRecipeManager();
		int count = rm.getRecipes().size();
		int cfg = FanProcessingBridge.getVersion();
		if (c.manager != rm || c.recipeCount != count || c.configVersion != cfg) {
			c.matches.clear();
			c.replaced = compile(collectReplaces(rm));
			c.manager = rm;
			c.recipeCount = count;
			c.configVersion = cfg;
		}
		return c;
	}

	private static boolean blockedBy(SideCache c, String recipeId) {
		if (FanProcessingBridge.isRecipeBlocked(recipeId)) return true;
		for (Pattern p : c.replaced)
			if (p.matcher(recipeId).matches()) return true;
		return false;
	}

	public static synchronized boolean isBlocked(Level level, String recipeId) {
		return blockedBy(cache(level), recipeId);
	}

	public static boolean isKnownWindType(ResourceLocation id) {
		if (id == null) return false;
		String s = id.toString();
		return s.equals("create:splashing") || s.equals("create:haunting")
			|| s.equals("create:smoking") || s.equals("create:blasting");
	}

	private static void addIfPresent(List<RecipeType<?>> list, String id) {
		RecipeType<?> t = BuiltInRegistries.RECIPE_TYPE.get(ResourceLocation.parse(id));
		if (t != null) list.add(t);
	}

	private static List<RecipeType<?>> typesFor(String windType) {
		List<RecipeType<?>> list = new ArrayList<>();
		switch (windType) {
			case "create:splashing" -> addIfPresent(list, "create:splashing");
			case "create:haunting" -> addIfPresent(list, "create:haunting");
			case "create:smoking" -> list.add(RecipeType.SMOKING);
			case "create:blasting" -> {
				list.add(RecipeType.BLASTING);
				list.add(RecipeType.SMELTING);
			}
			default -> {
			}
		}
		return list;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static List<RecipeHolder<?>> holdersOf(RecipeManager rm, RecipeType<?> type) {
		return new ArrayList<>((List) rm.getAllRecipesFor((RecipeType) type));
	}

	public static synchronized Optional<Match> find(Level level, ResourceLocation windType, ItemStack stack) {
		SideCache c = cache(level);

		boolean cacheable = stack.getComponentsPatch().isEmpty();
		String key = windType + "|" + BuiltInRegistries.ITEM.getKey(stack.getItem());
		if (cacheable) {
			Optional<Match> cached = c.matches.get(key);
			if (cached != null) return cached;
		}
		Optional<Match> result = search(level, level.getRecipeManager(), c, windType.toString(), stack);
		if (cacheable) c.matches.put(key, result);
		return result;
	}

	private static Optional<Match> search(Level level, RecipeManager rm, SideCache c, String windType, ItemStack stack) {
		for (RecipeType<?> type : typesFor(windType)) {
			for (RecipeHolder<?> holder : holdersOf(rm, type)) {
				if (blockedBy(c, holder.id().toString())) continue;
				Recipe<?> r = holder.value();

				Ingredient ingredient;
				List<Output> outs = new ArrayList<>();

				if (r instanceof StandardProcessingRecipe<?> spr) {
					if (spr.getIngredients().isEmpty()) continue;
					ingredient = spr.getIngredients().get(0);
					for (ProcessingOutput po : spr.getRollableResults())
						outs.add(new Output(po.getStack().copy(), po.getChance()));
				} else if (r instanceof AbstractCookingRecipe cook) {
					if (cook.getIngredients().isEmpty()) continue;
					ingredient = cook.getIngredients().get(0);
					outs.add(new Output(cook.getResultItem(level.registryAccess()).copy(), 1.0f));
				} else {
					continue;
				}
				if (outs.isEmpty() || !ingredient.test(stack)) continue;
				return Optional.of(new Match(holder.id(), outs));
			}
		}
		return Optional.empty();
	}

	private static void merge(List<ItemStack> list, ItemStack add) {
		if (add.isEmpty()) return;
		for (ItemStack ex : list) {
			if (ItemStack.isSameItemSameComponents(ex, add)) {
				ex.grow(add.getCount());
				return;
			}
		}
		list.add(add.copy());
	}

	public static List<ItemStack> maxResults(List<Output> outputs, int times) {
		List<ItemStack> result = new ArrayList<>();
		for (Output o : outputs)
			merge(result, o.stack().copyWithCount(o.stack().getCount() * times));
		return result;
	}

	public static List<ItemStack> roll(List<Output> outputs, int times, RandomSource random) {
		List<ItemStack> result = new ArrayList<>();
		for (int t = 0; t < times; t++) {
			for (Output o : outputs) {
				int amount = 0;
				for (int i = 0; i < o.stack().getCount(); i++)
					if (random.nextFloat() <= o.chance()) amount++;
				if (amount > 0) merge(result, o.stack().copyWithCount(amount));
			}
		}
		return result;
	}
}