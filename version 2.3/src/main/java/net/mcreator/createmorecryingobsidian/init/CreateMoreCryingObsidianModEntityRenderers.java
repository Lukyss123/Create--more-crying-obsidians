/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.createmorecryingobsidian.client.renderer.CogguientityRenderer;
import net.mcreator.createmorecryingobsidian.client.renderer.Cogguientity3Renderer;
import net.mcreator.createmorecryingobsidian.client.renderer.Cogguientity2Renderer;
import net.mcreator.createmorecryingobsidian.client.renderer.CoatedAxeEntityRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class CreateMoreCryingObsidianModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(CreateMoreCryingObsidianModEntities.COGGUIENTITY.get(), CogguientityRenderer::new);
		event.registerEntityRenderer(CreateMoreCryingObsidianModEntities.COGGUIENTITY_2.get(), Cogguientity2Renderer::new);
		event.registerEntityRenderer(CreateMoreCryingObsidianModEntities.COGGUIENTITY_3.get(), Cogguientity3Renderer::new);
		event.registerEntityRenderer(CreateMoreCryingObsidianModEntities.COATED_AXE_ENTITY.get(), CoatedAxeEntityRenderer::new);
	}
}