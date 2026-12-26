package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;
import net.mcreator.createmorecryingobsidian.configuration.CreateMoreCryingObsidiansFlyingConfiguration;

public class FlyingRingToolInHandTickProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (CreateMoreCryingObsidiansFlyingConfiguration.ALLOW_FLYING_RING.get()) {
			if (100 > (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.LIGHT_WEIGHTED) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.LIGHT_WEIGHTED).getDuration() : 0)) {
				if (1440 > itemstack.getDamageValue()) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.LIGHT_WEIGHTED, 200, 0));
					if (getEntityGameType(entity) == GameType.SURVIVAL || getEntityGameType(entity) == GameType.ADVENTURE) {
						if (entity instanceof net.minecraft.world.entity.player.Player _p && _p.getAbilities().flying) {
							if (world instanceof ServerLevel _level) {
								itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
								});
							}
						}
					}
				}
			}
		}
	}

	private static GameType getEntityGameType(Entity entity) {
		if (entity instanceof ServerPlayer serverPlayer) {
			return serverPlayer.gameMode.getGameModeForPlayer();
		} else if (entity instanceof Player player && player.level().isClientSide()) {
			PlayerInfo playerInfo = Minecraft.getInstance().getConnection().getPlayerInfo(player.getGameProfile().getId());
			if (playerInfo != null)
				return playerInfo.getGameMode();
		}
		return null;
	}
}