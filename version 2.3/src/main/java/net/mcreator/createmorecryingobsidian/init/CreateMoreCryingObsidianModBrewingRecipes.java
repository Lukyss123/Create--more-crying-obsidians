package net.mcreator.createmorecryingobsidian.init;

import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.component.DataComponents;

import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.recipe.vanilla.IVanillaRecipeFactory;
import mezz.jei.api.recipe.vanilla.IJeiBrewingRecipe;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.IModPlugin;

import java.util.List;
import java.util.ArrayList;

@JeiPlugin
public class CreateMoreCryingObsidianModBrewingRecipes implements IModPlugin {
	@Override
	public ResourceLocation getPluginUid() {
		return ResourceLocation.parse("create_more_crying_obsidian:brewing_recipes");
	}

	@Override
	public void registerRecipes(IRecipeRegistration registration) {
		IVanillaRecipeFactory factory = registration.getVanillaRecipeFactory();
		List<IJeiBrewingRecipe> brewingRecipes = new ArrayList<>();
		ItemStack potion = new ItemStack(Items.POTION);
		ItemStack potion2 = new ItemStack(Items.POTION);
		List<ItemStack> ingredientStack = new ArrayList<>();
		List<ItemStack> inputStack = new ArrayList<>();
		ingredientStack.add(new ItemStack(CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()));
		potion.set(DataComponents.POTION_CONTENTS, new PotionContents(Potions.SLOW_FALLING));
		potion2.set(DataComponents.POTION_CONTENTS, new PotionContents(CreateMoreCryingObsidianModPotions.BETTER_SLOW_FALLING));
		brewingRecipes.add(factory.createBrewingRecipe(List.copyOf(ingredientStack), potion.copy(), potion2.copy()));
		ingredientStack.clear();
		ingredientStack.add(new ItemStack(CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()));
		potion.set(DataComponents.POTION_CONTENTS, new PotionContents(Potions.LONG_SLOW_FALLING));
		potion2.set(DataComponents.POTION_CONTENTS, new PotionContents(CreateMoreCryingObsidianModPotions.BETTER_SLOW_FALLING_LONG));
		brewingRecipes.add(factory.createBrewingRecipe(List.copyOf(ingredientStack), potion.copy(), potion2.copy()));
		ingredientStack.clear();
		ingredientStack.add(new ItemStack(Items.REDSTONE));
		potion.set(DataComponents.POTION_CONTENTS, new PotionContents(CreateMoreCryingObsidianModPotions.BETTER_SLOW_FALLING));
		potion2.set(DataComponents.POTION_CONTENTS, new PotionContents(CreateMoreCryingObsidianModPotions.BETTER_SLOW_FALLING_LONG));
		brewingRecipes.add(factory.createBrewingRecipe(List.copyOf(ingredientStack), potion.copy(), potion2.copy()));
		ingredientStack.clear();
		registration.addRecipes(RecipeTypes.BREWING, brewingRecipes);
	}
}