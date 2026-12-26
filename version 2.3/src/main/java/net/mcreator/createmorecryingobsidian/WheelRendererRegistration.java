package net.mcreator.createmorecryingobsidian.custom;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class WheelRendererRegistration {

	@SubscribeEvent
	public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {

		// Activated
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_WHITE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_CYAN_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_ORANGE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_BLUE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_LIGHT_GRAY_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_GREEN_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_PINK_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_GRAY_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_RED_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_LIGHT_BLUE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_MAGENTA_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_COLORFUL_CRYING_OBSIDIAN.get(), WheelRenderer::new);

		// Waiting
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_COLORFUL_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_WHITE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_LIGHT_GRAY_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_GRAY_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_BROWN_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_RED_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_ORANGE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_LIME_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_GREEN_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_CYAN_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_LIGHT_BLUE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_BLUE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_MAGENTA_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_PINK_CRYING_OBSIDIAN.get(), WheelRenderer::new);

		// plain
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_YELLOW_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_BROWN_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WHITE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LIME_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_CYAN_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ORANGE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_BLUE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_GREEN_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_PINK_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_GRAY_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_RED_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_MAGENTA_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_COLORFUL_CRYING_OBSIDIAN.get(), WheelRenderer::new);
		
		// zbytek
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LAUNCHER.get(), WheelRenderer::new);
		//event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.REINFORCED_LAUNCHER_BIG.get(), WheelRenderer::new);
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.COLORFUL_OBSIDIAN_BAREL.get(), WheelRenderer::new);
		
	}
}