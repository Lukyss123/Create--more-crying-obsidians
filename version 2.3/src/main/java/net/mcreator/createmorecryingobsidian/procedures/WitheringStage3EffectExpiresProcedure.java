package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.GameType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;

public class WitheringStage3EffectExpiresProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3).getDuration() : 0) <= 5
				&& entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(CreateMoreCryingObsidianModMobEffects.REVIVING)
				|| (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3).getDuration() : 0) >= 11995
						&& entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(CreateMoreCryingObsidianModMobEffects.REVIVING))) {
			if (getEntityGameType(entity) == GameType.SURVIVAL || getEntityGameType(entity) == GameType.ADVENTURE) {
				if (!(entity instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(CreateMoreCryingObsidianModMobEffects.REVIVING))) {
					if (entity instanceof LivingEntity _entity)
						_entity.setHealth(-1);
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = EntityType.WITHER_SKELETON.spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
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