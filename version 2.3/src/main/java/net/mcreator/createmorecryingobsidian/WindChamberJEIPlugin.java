package net.mcreator.createmorecryingobsidian.compat.jei;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;

import com.simibubi.create.compat.jei.DoubleItemIcon;
import com.simibubi.create.compat.jei.EmptyBackground;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import net.mcreator.createmorecryingobsidian.WindProcessingRecipe;
import net.mcreator.createmorecryingobsidian.WindProcessingRecipes;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

@JeiPlugin
public class WindChamberJEIPlugin implements IModPlugin {

	private record CategoryDef(String id, String windTypePath, BlockState catalystState, ItemStack iconStack) {}

	private static final List<CategoryDef> DEFS = List.of(
		new CategoryDef("wind_processing_air", null, null, encasedFanStack()),
		new CategoryDef("wind_processing_haunting", "haunting", Blocks.SOUL_FIRE.defaultBlockState(), new ItemStack(Items.SOUL_CAMPFIRE)),
		new CategoryDef("wind_processing_splashing", "splashing", Blocks.WATER.defaultBlockState(), new ItemStack(Items.WATER_BUCKET)),
		new CategoryDef("wind_processing_blasting", "blasting", Blocks.LAVA.defaultBlockState(), new ItemStack(Items.LAVA_BUCKET)),
		new CategoryDef("wind_processing_smoking", "smoking", Blocks.FIRE.defaultBlockState(), new ItemStack(Items.CAMPFIRE))
	);

	private final List<WindProcessingCategory> categories = new ArrayList<>();

	private static RecipeType<RecipeHolder<WindProcessingRecipe>> type(String path) {
		return RecipeType.createRecipeHolderType(ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", path));
	}

	private static ItemStack windChamberStack() {
		return new ItemStack(CreateMoreCryingObsidianModBlocks.WIND_CHAMBER.get());
	}

	private static ItemStack encasedFanStack() {
		return new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("create", "encased_fan")));
	}

	private static List<RecipeHolder<WindProcessingRecipe>> recipesForWindType(String path) {
		List<RecipeHolder<WindProcessingRecipe>> list = new ArrayList<>();
		Level level = Minecraft.getInstance().level;
		if (level == null)
			return list;

		List<RecipeHolder<WindProcessingRecipe>> all = new ArrayList<>(
			level.getRecipeManager().getAllRecipesFor(WindProcessingRecipes.WIND_PROCESSING));
		all.addAll(FanRecipeDisplay.get(level));

		for (RecipeHolder<WindProcessingRecipe> holder : all) {
			Optional<ResourceLocation> wt = holder.value().getRequiredWindType();
						if (holder.value().getInputs().isEmpty() && holder.value().getFluidInputs().isEmpty())
				continue;
			if (path == null) {
				if (wt.isEmpty()) list.add(holder);
			} else {
				if (wt.isPresent() && wt.get().getPath().equals(path)) list.add(holder);
			}
		}
		return list;
	}

	@Override
	public ResourceLocation getPluginUid() {
		return ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", "jei_plugin");
	}

	@Override
	public void registerCategories(IRecipeCategoryRegistration registration) {
		categories.clear();
		for (CategoryDef def : DEFS) {
			CreateRecipeCategory.Info<WindProcessingRecipe> info = new CreateRecipeCategory.Info<>(
				type(def.id()),
				Component.translatable("create_more_crying_obsidian.recipe." + def.id()),
				new EmptyBackground(WindProcessingCategory.BG_WIDTH, WindProcessingCategory.BG_HEIGHT),
				new DoubleItemIcon(WindChamberJEIPlugin::windChamberStack, () -> def.iconStack()),
				() -> recipesForWindType(def.windTypePath()),
				List.of(WindChamberJEIPlugin::windChamberStack, WindChamberJEIPlugin::encasedFanStack)
			);
			categories.add(new WindProcessingCategory(info, def.catalystState()));
		}
		registration.addRecipeCategories(categories.toArray(mezz.jei.api.recipe.category.IRecipeCategory[]::new));
	}

	@Override
	public void registerRecipes(IRecipeRegistration registration) {
		categories.forEach(c -> c.registerRecipes(registration));
	}

	@Override
	public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
		categories.forEach(c -> c.registerCatalysts(registration));
	}
}