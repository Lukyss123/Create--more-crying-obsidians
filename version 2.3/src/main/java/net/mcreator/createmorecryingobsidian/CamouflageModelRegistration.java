package net.mcreator.createmorecryingobsidian.custom;

import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

import java.util.Map;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class CamouflageModelRegistration {

	@SubscribeEvent
	public static void onModifyBaking(ModelEvent.ModifyBakingResult event) {

		// Plain
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WHITE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_GRAY_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_BROWN_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_RED_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ORANGE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_YELLOW_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_LIME_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_GREEN_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_CYAN_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_BLUE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_MAGENTA_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_PINK_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_COLORFUL_CRYING_OBSIDIAN.get());

		// Waiting
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_WHITE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIGHT_GRAY_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_GRAY_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_BROWN_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_RED_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_ORANGE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIME_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_GREEN_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_CYAN_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIGHT_BLUE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_BLUE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_MAGENTA_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_PINK_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_COLORFUL_CRYING_OBSIDIAN.get());

		// Activated
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_WHITE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIGHT_GRAY_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_GRAY_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_RED_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_ORANGE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_GREEN_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_CYAN_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIGHT_BLUE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_BLUE_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_MAGENTA_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_PINK_CRYING_OBSIDIAN.get());
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_COLORFUL_CRYING_OBSIDIAN.get());

		// Misc
		wrap(event, CreateMoreCryingObsidianModBlocks.REINFORCED_LAUNCHER.get());
	}

	private static void wrap(ModelEvent.ModifyBakingResult event, Block block) {
		Map<ModelResourceLocation, BakedModel> models = event.getModels();
		for (BlockState state : block.getStateDefinition().getPossibleStates()) {
			ModelResourceLocation location = BlockModelShaper.stateToModelLocation(state);
			BakedModel model = models.get(location);
			if (model != null)
				models.put(location, new CamouflageTopModel(model));
		}
	}
}