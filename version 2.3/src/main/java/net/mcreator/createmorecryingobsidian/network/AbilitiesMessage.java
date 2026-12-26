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

import net.mcreator.createmorecryingobsidian.procedures.AbilitiesOnKeyPressedProcedure;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

@EventBusSubscriber
public record AbilitiesMessage(int eventType, int pressedms) implements CustomPacketPayload {
	public static final Type<AbilitiesMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(CreateMoreCryingObsidianMod.MODID, "key_abilities"));
	public static final StreamCodec<RegistryFriendlyByteBuf, AbilitiesMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, AbilitiesMessage message) -> {
		buffer.writeInt(message.eventType);
		buffer.writeInt(message.pressedms);
	}, (RegistryFriendlyByteBuf buffer) -> new AbilitiesMessage(buffer.readInt(), buffer.readInt()));

	@Override
	public Type<AbilitiesMessage> type() {
		return TYPE;
	}

	public static void handleData(final AbilitiesMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> {
				pressAction(context.player(), message.eventType, message.pressedms);
			}).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void pressAction(Player entity, int type, int pressedms) {
		Level world = entity.level();
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		// security measure to prevent arbitrary chunk generation
		if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
			return;
		if (type == 0) {

			AbilitiesOnKeyPressedProcedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		CreateMoreCryingObsidianMod.addNetworkMessage(AbilitiesMessage.TYPE, AbilitiesMessage.STREAM_CODEC, AbilitiesMessage::handleData);
	}
}