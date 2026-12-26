/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.createmorecryingobsidian.client.model.Modelcreate_cogwheel_entity3;
import net.mcreator.createmorecryingobsidian.client.model.Modelcreate_cogwheel_entity2;
import net.mcreator.createmorecryingobsidian.client.model.Modelcreate_cogwheel_entity;
import net.mcreator.createmorecryingobsidian.client.model.ModelAxe_entit;

@EventBusSubscriber(Dist.CLIENT)
public class CreateMoreCryingObsidianModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ModelAxe_entit.LAYER_LOCATION, ModelAxe_entit::createBodyLayer);
		event.registerLayerDefinition(Modelcreate_cogwheel_entity.LAYER_LOCATION, Modelcreate_cogwheel_entity::createBodyLayer);
		event.registerLayerDefinition(Modelcreate_cogwheel_entity2.LAYER_LOCATION, Modelcreate_cogwheel_entity2::createBodyLayer);
		event.registerLayerDefinition(Modelcreate_cogwheel_entity3.LAYER_LOCATION, Modelcreate_cogwheel_entity3::createBodyLayer);
	}
}