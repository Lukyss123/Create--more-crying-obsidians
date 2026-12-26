package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.fml.event.lifecycle.FMLConstructModEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.ModList;
import net.neoforged.fml.ModContainer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.createmorecryingobsidian.configuration.CreateMoreCryingObsidiansFlyingConfiguration;
import net.mcreator.createmorecryingobsidian.configuration.CreateMoreCryingObsidiansDustConfiguration;

public class CreateMoreCryingObsidianModConfigs {
	@EventBusSubscriber
	public static class CommonRegistry {
		@SubscribeEvent
		public static void register(FMLConstructModEvent event) {
			event.enqueueWork(() -> {
				ModContainer container = ModList.get().getModContainerById("create_more_crying_obsidian").get();
				container.registerConfig(ModConfig.Type.SERVER, CreateMoreCryingObsidiansFlyingConfiguration.SPEC, "create more crying obsidians - flying.toml");
			});
		}
	}

	@EventBusSubscriber(value = Dist.CLIENT)
	public static class ClientRegistry {
		@SubscribeEvent
		public static void register(FMLConstructModEvent event) {
			event.enqueueWork(() -> {
				ModContainer container = ModList.get().getModContainerById("create_more_crying_obsidian").get();
				container.registerConfig(ModConfig.Type.CLIENT, CreateMoreCryingObsidiansDustConfiguration.SPEC, "Inventory Slot.toml");
				container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
			});
		}
	}
}