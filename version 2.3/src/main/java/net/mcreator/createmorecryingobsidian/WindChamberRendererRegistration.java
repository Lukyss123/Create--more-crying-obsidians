package net.mcreator.createmorecryingobsidian;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;

import net.mcreator.createmorecryingobsidian.block.entity.WindChamberBlockEntityRenderer;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;

@EventBusSubscriber(modid = "create_more_crying_obsidian", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class WindChamberRendererRegistration {

	@SubscribeEvent
	public static void register(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(CreateMoreCryingObsidianModBlockEntities.WIND_CHAMBER.get(), WindChamberBlockEntityRenderer::new);
	}

	@SubscribeEvent
	public static void registerModels(ModelEvent.RegisterAdditional event) {
		event.register(WindChamberBlockEntityRenderer.SHAFT_MODEL);
		event.register(WindChamberBlockEntityRenderer.NOZZLE_MODEL);
	}
}