package net.mcreator.createmorecryingobsidian;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

import net.minecraft.client.Minecraft;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import net.mcreator.createmorecryingobsidian.configuration.CreateMoreCryingObsidiansDustConfiguration;
import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;

import io.netty.buffer.ByteBuf;

@EventBusSubscriber(modid = "create_more_crying_obsidian", bus = EventBusSubscriber.Bus.MOD)
public class MagicalSlot {
	public record SlotPayload(int slot) implements CustomPacketPayload {
		public static final Type<SlotPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", "magical_slot"));
		public static final StreamCodec<ByteBuf, SlotPayload> CODEC = StreamCodec.composite(ByteBufCodecs.VAR_INT, SlotPayload::slot, SlotPayload::new);

		@Override
		public Type<SlotPayload> type() {
			return TYPE;
		}
	}

	@SubscribeEvent
	public static void registerNetwork(RegisterPayloadHandlersEvent event) {
		event.registrar("1").playToServer(SlotPayload.TYPE, SlotPayload.CODEC, (payload, context) -> context.enqueueWork(() -> {
			Player player = context.player();
			int slot = Math.max(0, Math.min(35, payload.slot()));
			player.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot = slot;
		}));
	}

	@EventBusSubscriber(modid = "create_more_crying_obsidian", value = Dist.CLIENT)
	public static class ClientSync {
		private static Player lastPlayer = null;
		private static int lastSlot = -1;

		@SubscribeEvent
		public static void onClientTick(ClientTickEvent.Post event) {
			Player player = Minecraft.getInstance().player;
			if (player == null) {
				lastPlayer = null;
				return;
			}
			int slot = CreateMoreCryingObsidiansDustConfiguration.MAGICAL_INVENTORY_SLOT.get();
			if (player != lastPlayer || slot != lastSlot) {
				PacketDistributor.sendToServer(new SlotPayload(slot));
				lastPlayer = player;
				lastSlot = slot;
			}
		}
	}
}