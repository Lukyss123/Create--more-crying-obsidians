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

import net.mcreator.createmorecryingobsidian.procedures.*;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

@EventBusSubscriber
public record OtherGuipage2ButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<OtherGuipage2ButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "other_guipage_2_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, OtherGuipage2ButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, OtherGuipage2ButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new OtherGuipage2ButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<OtherGuipage2ButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final OtherGuipage2ButtonMessage message, final IPayloadContext context) {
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

			BackButon1PageProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			ColorfulObsidianDustsPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			ColorfulObsidianDustsPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			CrackedObsidianPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			CrackedObsidianPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 5) {

			BetterSlowFallingPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 6) {

			BetterSlowFallingPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 7) {

			HeavyShieldPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 8) {

			HeavyShieldPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 9) {

			ReinforcedCryingObsidianLauncherPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 10) {

			ReinforcedCryingObsidianLauncherPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 11) {

			ObsidianActivatorPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 12) {

			BlazeBladePage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 13) {

			ObsidianStaffPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 14) {

			BrokenSwordPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 15) {

			ObsidianBreakerPage3openProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		CreateMoreCryingObsidianMod.addNetworkMessage(OtherGuipage2ButtonMessage.TYPE, OtherGuipage2ButtonMessage.STREAM_CODEC, OtherGuipage2ButtonMessage::handleData);
	}
}