package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

public class ObsidianBootsBootsTickEvent2Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double raytrace_y = 0;
		double raytrace_x = 0;
		double raytrace_z = 0;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Walkers_toggle == 0) {
			if (entity.isInLava()) {
				if (getEntityGameType(entity) == GameType.SURVIVAL || getEntityGameType(entity) == GameType.ADVENTURE) {
					if (!(entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(MobEffects.FIRE_RESISTANCE)) || entity.isShiftKeyDown()) {
						if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.LAVA
								&& (getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "level") instanceof IntegerProperty _getip8 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getip8) : -1) == 0) {
							entity.fallDistance = 0;
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.lava.extinguish")), SoundSource.NEUTRAL, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.lava.extinguish")), SoundSource.NEUTRAL, 1, 1, false);
								}
							}
							if (world instanceof ServerLevel _level) {
								itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
								});
							}
							entity.setDeltaMovement(new Vec3(0, 0.5, 0));
							entity.clearFire();
						}
					}
				}
			}
			if (!entity.isInLava()) {
				if ((world.getBlockState(BlockPos.containing(x, y + -1, z))).getBlock() == Blocks.LAVA
						&& (getPropertyByName((world.getBlockState(BlockPos.containing(x, y + -1, z))), "level") instanceof IntegerProperty _getip19 ? (world.getBlockState(BlockPos.containing(x, y + -1, z))).getValue(_getip19) : -1) == 0
						|| (world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:boots_obsidian")))) {
					world.setBlock(BlockPos.containing(x, y - 1, z), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
					entity.fallDistance = 0;
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.lava.extinguish")), SoundSource.NEUTRAL, (float) 0.05, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.lava.extinguish")), SoundSource.NEUTRAL, (float) 0.05, 1, false);
						}
					}
					entity.clearFire();
					if (Math.random() < 0.2 && getEntityGameType(entity) == GameType.SURVIVAL) {
						if (Math.random() < 0.2) {
							if (world instanceof ServerLevel _level) {
								itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
								});
							}
						}
					}
				} else if ((world.getBlockState(BlockPos.containing(x, y + -1, z))).getBlock() == Blocks.LAVA
						&& (getPropertyByName((world.getBlockState(BlockPos.containing(x, y + -1, z))), "level") instanceof IntegerProperty _getip32 ? (world.getBlockState(BlockPos.containing(x, y + -1, z))).getValue(_getip32) : -1) != 0) {
					world.setBlock(BlockPos.containing(x, y + -1, z), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1NOLAVA.get().defaultBlockState(), 3);
					entity.fallDistance = 0;
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.lava.extinguish")), SoundSource.NEUTRAL, (float) 0.1, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.lava.extinguish")), SoundSource.NEUTRAL, (float) 0.1, 1, false);
						}
					}
					entity.clearFire();
					if (Math.random() < 0.2 && getEntityGameType(entity) == GameType.SURVIVAL) {
						if (Math.random() < 0.2) {
							if (world instanceof ServerLevel _level) {
								itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
								});
							}
						}
					}
				}
			}
			if ((entity.level().dimension()) == Level.END) {
				if ((world.getBlockState(BlockPos.containing(x, y + 5, z))).getBlock() == Blocks.VOID_AIR) {
					{
						Entity _ent = entity;
						double _tx = 0;
						double _ty = 120;
						double _tz = 0;
						_ent.teleportTo(_tx, _ty, _tz);
						if (_ent instanceof ServerPlayer _serverPlayer)
							_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
					}
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.BOOTSEND, 1200, 0, false, false));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 1, false, false));
					itemstack.setDamageValue(519);
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.warden.death")), SoundSource.NEUTRAL, (float) 0.1, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.warden.death")), SoundSource.NEUTRAL, (float) 0.1, 1, false);
						}
					}
					if (entity instanceof ServerPlayer _player) {
						AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("create_more_crying_obsidian:denied_by_the_depths"));
						if (_adv != null) {
							AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
							if (!_ap.isDone()) {
								for (String criteria : _ap.getRemainingCriteria())
									_player.getAdvancements().award(_adv, criteria);
							}
						}
					}
					if (1 <= (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)) {
						if (entity instanceof LivingEntity _entity)
							_entity.setHealth(1);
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

	private static Property<?> getPropertyByName(BlockState state, String name) {
		for (Property<?> property : state.getProperties()) {
			if (property.getName().equals(name)) {
				return property;
			}
		}
		return null;
	}
}