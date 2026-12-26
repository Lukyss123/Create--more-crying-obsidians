package net.mcreator.createmorecryingobsidian.compat.jei;

import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import com.simibubi.create.content.processing.recipe.StandardProcessingRecipe;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import net.mcreator.createmorecryingobsidian.FanProcessingBridge;
import net.mcreator.createmorecryingobsidian.WindProcessingRecipe;
import net.mcreator.createmorecryingobsidian.FanRecipeLookup;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class FanRecipeDisplay {

	public static final boolean SHOW_SMELTING_AND_BLASTING = true;

	private static RecipeManager cachedManager = null;
	private static int cachedCount = -1;
	private static List<RecipeHolder<WindProcessingRecipe>> cache = List.of();

	public static synchronized List<RecipeHolder<WindProcessingRecipe>> get(Level level) {
		FanProcessingBridge.Settings cfg = FanProcessingBridge.get();
		if (!cfg.enabled)
			return List.of();
		RecipeManager rm = level.getRecipeManager();
		int count = rm.getRecipes().size();
		if (rm != cachedManager || count != cachedCount) {
			cache = build(level, rm, cfg);
			cachedManager = rm;
			cachedCount = count;
		}
		return cache;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static List<RecipeHolder<?>> holdersOf(RecipeManager rm, RecipeType<?> type) {
		if (type == null) return List.of();
		return new ArrayList<>((List) rm.getAllRecipesFor((RecipeType) type));
	}

	private static String cookingKey(AbstractCookingRecipe cook, Level level) {
		if (cook.getIngredients().isEmpty()) return null;
		ItemStack[] items = cook.getIngredients().get(0).getItems();
		if (items.length == 0) return null;
		String in = BuiltInRegistries.ITEM.getKey(items[0].getItem()).toString();
		String out = BuiltInRegistries.ITEM.getKey(cook.getResultItem(level.registryAccess()).getItem()).toString();
		return in + "->" + out;
	}

	private static boolean allInputsBlocked(Ingredient ingredient) {
		ItemStack[] items = ingredient.getItems();
		if (items.length == 0) return true;
		for (ItemStack s : items)
			if (!FanProcessingBridge.isInputBlocked(s)) return false;
		return true;
	}

	private static boolean typeDisabled(String windType) {
		return FanProcessingBridge.isWindTypeDisabled(ResourceLocation.parse(windType));
	}

	private static List<RecipeHolder<WindProcessingRecipe>> build(Level level, RecipeManager rm, FanProcessingBridge.Settings cfg) {
		List<RecipeHolder<WindProcessingRecipe>> out = new ArrayList<>();
		int time = Math.max(1, (int) (cfg.baseFanTicks / cfg.speedFactor));

		if (!typeDisabled("create:splashing"))
			for (RecipeHolder<?> h : holdersOf(rm, BuiltInRegistries.RECIPE_TYPE.get(ResourceLocation.parse("create:splashing"))))
				add(out, convert(h, "create:splashing", time, level));

		if (!typeDisabled("create:haunting"))
			for (RecipeHolder<?> h : holdersOf(rm, BuiltInRegistries.RECIPE_TYPE.get(ResourceLocation.parse("create:haunting"))))
				add(out, convert(h, "create:haunting", time, level));

		Set<String> smokingKeys = new HashSet<>();
		for (RecipeHolder<?> h : holdersOf(rm, RecipeType.SMOKING)) {
			if (h.value() instanceof AbstractCookingRecipe cook) {
				String k = cookingKey(cook, level);
				if (k != null) smokingKeys.add(k);
			}
			if (!typeDisabled("create:smoking"))
				add(out, convert(h, "create:smoking", time, level));
		}

		if (SHOW_SMELTING_AND_BLASTING && !typeDisabled("create:blasting")) {
			Set<String> seen = new HashSet<>();
			List<RecipeType<?>> cookTypes = List.of(RecipeType.BLASTING, RecipeType.SMELTING);
			for (RecipeType<?> type : cookTypes) {
				for (RecipeHolder<?> h : holdersOf(rm, type)) {
					if (h.value() instanceof AbstractCookingRecipe cook) {
						String k = cookingKey(cook, level);
						if (k != null && (smokingKeys.contains(k) || !seen.add(k))) continue;
					}
					add(out, convert(h, "create:blasting", time, level));
				}
			}
		}
		return out;
	}

	private static void add(List<RecipeHolder<WindProcessingRecipe>> out, RecipeHolder<WindProcessingRecipe> h) {
		if (h != null) out.add(h);
	}

	private static RecipeHolder<WindProcessingRecipe> convert(RecipeHolder<?> holder, String windType, int time, Level level) {
		if (FanRecipeLookup.isBlocked(level, holder.id().toString())) return null;
		Recipe<?> r = holder.value();

		Ingredient ingredient;
		List<WindProcessingRecipe.Result> results = new ArrayList<>();

		if (r instanceof StandardProcessingRecipe<?> spr) {
			if (spr.getIngredients().isEmpty()) return null;
			ingredient = spr.getIngredients().get(0);
			for (ProcessingOutput po : spr.getRollableResults())
				results.add(new WindProcessingRecipe.Result(po.getStack().copy(), po.getChance()));
		} else if (r instanceof AbstractCookingRecipe cook) {
			if (cook.getIngredients().isEmpty()) return null;
			ingredient = cook.getIngredients().get(0);
			results.add(new WindProcessingRecipe.Result(cook.getResultItem(level.registryAccess()).copy(), 1.0f));
		} else {
			return null;
		}
		if (results.isEmpty()) return null;
		if (allInputsBlocked(ingredient)) return null;

		ResourceLocation newId = ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian",
			"display/" + windType.substring(windType.indexOf(':') + 1) + "/" + holder.id().getNamespace() + "/" + holder.id().getPath());

		return new RecipeHolder<>(newId, new WindProcessingRecipe(
			List.of(new WindProcessingRecipe.Input(ingredient, 1, 1.0f)),
			List.of(),
			results,
			List.of(),
			Optional.of(ResourceLocation.parse(windType)),
			time));
	}
}