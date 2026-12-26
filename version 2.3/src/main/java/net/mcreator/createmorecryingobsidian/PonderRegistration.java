package net.mcreator.createmorecryingobsidian;

import net.createmod.ponder.foundation.PonderIndex;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = "create_more_crying_obsidian", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class PonderRegistration {

	@SubscribeEvent
	public static void clientSetup(FMLClientSetupEvent event) {
		event.enqueueWork(() -> PonderIndex.addPlugin(new PonderPlugin()));
	}
}