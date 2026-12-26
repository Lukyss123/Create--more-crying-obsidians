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

import net.mcreator.createmorecryingobsidian.procedures.ObsidianCoatedNetheriteToolsPage3openProcedure;
import net.mcreator.createmorecryingobsidian.procedures.ObsidianBreakerPage3openProcedure;
import net.mcreator.createmorecryingobsidian.procedures.ColorfulObsidianDustsPage3openProcedure;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

@EventBusSubscriber
public record ObsidianCoatedNetheritePickaxeGuipage3ButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<ObsidianCoatedNetheritePickaxeGuipage3ButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "obsidian_coated_netherite_pickaxe_guipage_3_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, ObsidianCoatedNetheritePickaxeGuipage3ButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, ObsidianCoatedNetheritePickaxeGuipage3ButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new ObsidianCoatedNetheritePickaxeGuipage3ButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<ObsidianCoatedNetheritePickaxeGuipage3ButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final ObsidianCoatedNetheritePickaxeGuipage3ButtonMessage message, final IPayloadContext context) {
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

			ObsidianBreakerPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			ObsidianBreakerPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			ColorfulObsidianDustsPage3openProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			ColorfulObsidianDustsPage3openProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		CreateMoreCryingObsidianMod.addNetworkMessage(ObsidianCoatedNetheritePickaxeGuipage3ButtonMessage.TYPE, ObsidianCoatedNetheritePickaxeGuipage3ButtonMessage.STREAM_CODEC, ObsidianCoatedNetheritePickaxeGuipage3ButtonMessage::handleData);
	}
}