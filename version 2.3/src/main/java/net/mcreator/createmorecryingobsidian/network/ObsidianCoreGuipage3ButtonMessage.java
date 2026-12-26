package net.mcreator.createmorecryingobsidian.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.SectionPos;

import net.mcreator.createmorecryingobsidian.procedures.OtherBackPage2Procedure;
import net.mcreator.createmorecryingobsidian.procedures.ObsidianStaffPage3openProcedure;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

@EventBusSubscriber
public record ObsidianCoreGuipage3ButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<ObsidianCoreGuipage3ButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "obsidian_core_guipage_3_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, ObsidianCoreGuipage3ButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, ObsidianCoreGuipage3ButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new ObsidianCoreGuipage3ButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<ObsidianCoreGuipage3ButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final ObsidianCoreGuipage3ButtonMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z)).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
			return;
		if (buttonID == 0) {

			OtherBackPage2Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			ObsidianStaffPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			ObsidianStaffPage3openProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		CreateMoreCryingObsidianMod.addNetworkMessage(ObsidianCoreGuipage3ButtonMessage.TYPE, ObsidianCoreGuipage3ButtonMessage.STREAM_CODEC, ObsidianCoreGuipage3ButtonMessage::handleData);
	}
}