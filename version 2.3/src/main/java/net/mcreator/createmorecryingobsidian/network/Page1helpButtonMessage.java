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

import net.mcreator.createmorecryingobsidian.procedures.ReinforcedCalculatorPage2openProcedure;
import net.mcreator.createmorecryingobsidian.procedures.OtherBackPage2Procedure;
import net.mcreator.createmorecryingobsidian.procedures.ObsidianCoatedNetheriteToolsPage3openProcedure;
import net.mcreator.createmorecryingobsidian.procedures.CloseguideProcedure;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

@EventBusSubscriber
public record Page1helpButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<Page1helpButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "page_1help_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, Page1helpButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, Page1helpButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new Page1helpButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<Page1helpButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final Page1helpButtonMessage message, final IPayloadContext context) {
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

			ObsidianCoatedNetheriteToolsPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			ObsidianCoatedNetheriteToolsPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			OtherBackPage2Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			OtherBackPage2Procedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			CloseguideProcedure.execute(entity);
		}
		if (buttonID == 5) {

			ReinforcedCalculatorPage2openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 6) {

			ReinforcedCalculatorPage2openProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		CreateMoreCryingObsidianMod.addNetworkMessage(Page1helpButtonMessage.TYPE, Page1helpButtonMessage.STREAM_CODEC, Page1helpButtonMessage::handleData);
	}
}