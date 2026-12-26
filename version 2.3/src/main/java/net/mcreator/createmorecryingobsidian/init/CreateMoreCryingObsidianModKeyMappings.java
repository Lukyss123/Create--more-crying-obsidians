/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import org.lwjgl.glfw.GLFW;

import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.mcreator.createmorecryingobsidian.network.WalkerstogleMessage;
import net.mcreator.createmorecryingobsidian.network.SwordtimerMessage;
import net.mcreator.createmorecryingobsidian.network.ReinforcedObsidiansMessage;
import net.mcreator.createmorecryingobsidian.network.AbilitiesMessage;

@EventBusSubscriber(Dist.CLIENT)
public class CreateMoreCryingObsidianModKeyMappings {
	public static final KeyMapping SWORDTIMER = new KeyMapping("key.create_more_crying_obsidian.swordtimer", GLFW.GLFW_KEY_UNKNOWN, "key.category.create_more_crying_obsidian.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new SwordtimerMessage(0, 0));
				SwordtimerMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping ABILITIES = new KeyMapping("key.create_more_crying_obsidian.abilities", GLFW.GLFW_KEY_UNKNOWN, "key.category.create_more_crying_obsidian.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new AbilitiesMessage(0, 0));
				AbilitiesMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping WALKERSTOGLE = new KeyMapping("key.create_more_crying_obsidian.walkerstogle", GLFW.GLFW_KEY_UNKNOWN, "key.category.create_more_crying_obsidian.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new WalkerstogleMessage(0, 0));
				WalkerstogleMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping REINFORCED_OBSIDIANS = new KeyMapping("key.create_more_crying_obsidian.reinforced_obsidians", GLFW.GLFW_KEY_UNKNOWN, "key.category.create_more_crying_obsidian.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new ReinforcedObsidiansMessage(0, 0));
				ReinforcedObsidiansMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(SWORDTIMER);
		event.register(ABILITIES);
		event.register(WALKERSTOGLE);
		event.register(REINFORCED_OBSIDIANS);
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(ClientTickEvent.Post event) {
			if (Minecraft.getInstance().screen == null) {
				SWORDTIMER.consumeClick();
				ABILITIES.consumeClick();
				WALKERSTOGLE.consumeClick();
				REINFORCED_OBSIDIANS.consumeClick();
			}
		}
	}
}