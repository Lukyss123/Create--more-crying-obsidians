package net.mcreator.createmorecryingobsidian;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber
public class WindProcessingRecipes {

	public static RecipeType<WindProcessingRecipe> WIND_PROCESSING;
	public static RecipeSerializer<WindProcessingRecipe> WIND_PROCESSING_SERIALIZER;

	@SubscribeEvent
	public static void register(RegisterEvent event) {
		event.register(Registries.RECIPE_SERIALIZER, helper -> {
			WIND_PROCESSING_SERIALIZER = WindProcessingRecipe.Serializer.INSTANCE;
			helper.register(
				ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", "wind_processing"),
				WIND_PROCESSING_SERIALIZER
			);
		});

		event.register(Registries.RECIPE_TYPE, helper -> {
			WIND_PROCESSING = new RecipeType<WindProcessingRecipe>() {
				@Override
				public String toString() {
					return "create_more_crying_obsidian:wind_processing";
				}
			};
			helper.register(
				ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", "wind_processing"),
				WIND_PROCESSING
			);
		});
	}
}