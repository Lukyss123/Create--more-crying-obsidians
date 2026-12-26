package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class ReinforcedActivatedCryingObsidianEntityWalksOnTheBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double speed = 0;
		speed = world.getBlockEntity(net.minecraft.core.BlockPos.containing(x, y, z)) instanceof com.simibubi.create.content.kinetics.base.KineticBlockEntity kbe ? Math.abs(kbe.getSpeed()) : 0;
		if (speed >= 256) {
			if (!((world.getBlockState(BlockPos.containing(getBlockNBTNumber(world, BlockPos.containing(x, y, z), "launch_cord_x"), y, getBlockNBTNumber(world, BlockPos.containing(x, y, z), "launch_cord_z"))))
					.is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))
					|| (world.getBlockState(BlockPos.containing(getBlockNBTNumber(world, BlockPos.containing(x, y, z), "launch_cord_x"), y - 1, getBlockNBTNumber(world, BlockPos.containing(x, y, z), "launch_cord_z"))))
							.is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher"))))) {
				if ((world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x - 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z - 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 0);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", x);
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z - 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 1);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x + 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z - 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 2);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x + 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", z);
							_blockEntity.getPersistentData().putDouble("launch_direction", 3);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x + 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z + 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 4);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", x);
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z + 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 5);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x - 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z + 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 6);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x - 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", z);
							_blockEntity.getPersistentData().putDouble("launch_direction", 7);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x - 1, y - 1, z - 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x - 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z - 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 0);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x, y - 1, z - 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", x);
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z - 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 1);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x + 1, y - 1, z - 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x + 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z - 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 2);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x + 1, y - 1, z))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x + 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", z);
							_blockEntity.getPersistentData().putDouble("launch_direction", 3);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x + 1, y - 1, z + 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x + 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z + 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 4);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x, y - 1, z + 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", x);
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z + 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 5);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x - 1, y - 1, z + 1))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x - 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", (z + 1));
							_blockEntity.getPersistentData().putDouble("launch_direction", 6);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else if ((world.getBlockState(BlockPos.containing(x - 1, y - 1, z))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:launcher")))) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", (x - 1));
							_blockEntity.getPersistentData().putDouble("launch_cord_z", z);
							_blockEntity.getPersistentData().putDouble("launch_direction", 7);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putDouble("launch_cord_x", x);
							_blockEntity.getPersistentData().putDouble("launch_cord_z", z);
							_blockEntity.getPersistentData().putDouble("launch_direction", 8);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				}
			}
		}
		if (entity instanceof ItemEntity) {
			if (speed >= 1) {
				if (!(world instanceof Level _level92 && _level92.hasNeighborSignal(BlockPos.containing(x, y, z)))) {
					entity.setDeltaMovement(new Vec3(0, (0.12967 * Math.pow(speed + 3, 0.61665) + 0.2066), 0));
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.respawn_anchor.deplete")), SoundSource.BLOCKS, (float) 0.1, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.respawn_anchor.deplete")), SoundSource.BLOCKS, (float) 0.1, 1, false);
						}
					}
				}
			}
		} else {
			if (speed >= 1 && speed < 256) {
				if (!(world instanceof Level _level95 && _level95.hasNeighborSignal(BlockPos.containing(x, y, z)))) {
					if (!(world instanceof Level _level96 && _level96.hasNeighborSignal(BlockPos.containing(x, y, z)))) {
						if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cooldown") >= 60) {
							entity.setDeltaMovement(new Vec3(0, (0.12967 * Math.pow(speed, 0.61665) + 0.2066), 0));
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.respawn_anchor.deplete")), SoundSource.BLOCKS, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.respawn_anchor.deplete")), SoundSource.BLOCKS, 1, 1, false);
								}
							}
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putDouble("cooldown", 0);
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
						}
						if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Reinforced_Info == false) {
							if (entity instanceof Player _player && !_player.level().isClientSide())
								_player.displayClientMessage(Component.literal(("charges: " + ("infinite" + (" Strenght: " + (speed / 4 + " blocks"))))), true);
						}
					}
				}
			} else if (speed >= 256) {
				if (!(world instanceof Level _level102 && _level102.hasNeighborSignal(BlockPos.containing(x, y, z)))) {
					if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cooldown") >= 60) {
						if (!(world instanceof Level _level104 && _level104.hasNeighborSignal(BlockPos.containing(x, y, z)))) {
							entity.setDeltaMovement(new Vec3(0, 5.54, 0));
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.respawn_anchor.deplete")), SoundSource.BLOCKS, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.respawn_anchor.deplete")), SoundSource.BLOCKS, 1, 1, false);
								}
							}
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putDouble("cooldown", (-21));
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
							if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Reinforced_Info == false) {
								if (entity instanceof Player _player && !_player.level().isClientSide())
									_player.displayClientMessage(Component.literal(("charges: " + ("infinite" + (" Strenght: " + ("100" + " blocks"))))), true);
							}
							CreateMoreCryingObsidianMod.queueServerWork(14, () -> {
								if (entity instanceof Player _player && !_player.level().isClientSide())
									_player.displayClientMessage(Component.literal("\u00A7c3"), true);
								CreateMoreCryingObsidianMod.queueServerWork(10, () -> {
									if (entity instanceof Player _player && !_player.level().isClientSide())
										_player.displayClientMessage(Component.literal("\u00A762"), true);
									CreateMoreCryingObsidianMod.queueServerWork(10, () -> {
										if (entity instanceof Player _player && !_player.level().isClientSide())
											_player.displayClientMessage(Component.literal("\u00A7e1"), true);
										CreateMoreCryingObsidianMod.queueServerWork(10, () -> {
											if (!entity.onGround()) {
												if (entity instanceof Player _player && !_player.level().isClientSide())
													_player.displayClientMessage(Component.literal("\u00A7aLaunch"), true);
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH, 1, (int) getBlockNBTNumber(world, BlockPos.containing(x, y, z), "launch_direction"), false, false));
												if (world instanceof Level _level) {
													if (!_level.isClientSide()) {
														_level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wind_charge.wind_burst")),
																SoundSource.NEUTRAL, 1, 1);
													} else {
														_level.playLocalSound((entity.getX()), (entity.getY()), (entity.getZ()), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wind_charge.wind_burst")), SoundSource.NEUTRAL, 1, 1,
																false);
													}
												}
												world.addParticle(ParticleTypes.EXPLOSION, x, y, z, 0, 0, 0);
											}
										});
									});
								});
							});
						}
					} else if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cooldown") < -1) {
						if (!(world instanceof Level _level126 && _level126.hasNeighborSignal(BlockPos.containing(x, y, z)))) {
							entity.setDeltaMovement(new Vec3(0, 5.54, 0));
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.respawn_anchor.deplete")), SoundSource.BLOCKS, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.respawn_anchor.deplete")), SoundSource.BLOCKS, 1, 1, false);
								}
							}
							if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Reinforced_Info == false) {
								if (entity instanceof Player _player && !_player.level().isClientSide())
									_player.displayClientMessage(Component.literal(("charges: " + ("infinite" + (" Strenght: " + ("100" + " blocks"))))), true);
							}
							CreateMoreCryingObsidianMod.queueServerWork(14, () -> {
								if (entity instanceof Player _player && !_player.level().isClientSide())
									_player.displayClientMessage(Component.literal("\u00A7c3"), true);
								CreateMoreCryingObsidianMod.queueServerWork(10, () -> {
									if (entity instanceof Player _player && !_player.level().isClientSide())
										_player.displayClientMessage(Component.literal("\u00A762"), true);
									CreateMoreCryingObsidianMod.queueServerWork(10, () -> {
										if (entity instanceof Player _player && !_player.level().isClientSide())
											_player.displayClientMessage(Component.literal("\u00A7e1"), true);
										CreateMoreCryingObsidianMod.queueServerWork(10, () -> {
											if (!entity.onGround()) {
												if (entity instanceof Player _player && !_player.level().isClientSide())
													_player.displayClientMessage(Component.literal("\u00A7aLaunch"), true);
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH, 1, (int) getBlockNBTNumber(world, BlockPos.containing(x, y, z), "launch_direction"), false, false));
												if (world instanceof Level _level) {
													if (!_level.isClientSide()) {
														_level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wind_charge.wind_burst")),
																SoundSource.NEUTRAL, 1, 1);
													} else {
														_level.playLocalSound((entity.getX()), (entity.getY()), (entity.getZ()), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wind_charge.wind_burst")), SoundSource.NEUTRAL, 1, 1,
																false);
													}
												}
												world.addParticle(ParticleTypes.EXPLOSION, x, y, z, 0, 0, 0);
											}
										});
									});
								});
							});
						}
					} else if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cooldown") == -1) {
						if (!(world instanceof Level _level147 && _level147.hasNeighborSignal(BlockPos.containing(x, y, z)))) {
							if (!world.isClientSide()) {
								BlockPos _bp = BlockPos.containing(x, y, z);
								BlockEntity _blockEntity = world.getBlockEntity(_bp);
								BlockState _bs = world.getBlockState(_bp);
								if (_blockEntity != null) {
									_blockEntity.getPersistentData().putDouble("cooldown", 20);
								}
								if (world instanceof Level _level)
									_level.sendBlockUpdated(_bp, _bs, _bs, 3);
							}
							entity.setDeltaMovement(new Vec3(0, 5.54, 0));
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.respawn_anchor.deplete")), SoundSource.BLOCKS, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.respawn_anchor.deplete")), SoundSource.BLOCKS, 1, 1, false);
								}
							}
							if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Reinforced_Info == false) {
								if (entity instanceof Player _player && !_player.level().isClientSide())
									_player.displayClientMessage(Component.literal(("charges: " + ("infinite" + (" Strenght: " + ("100" + " blocks"))))), true);
							}
							CreateMoreCryingObsidianMod.queueServerWork(14, () -> {
								if (entity instanceof Player _player && !_player.level().isClientSide())
									_player.displayClientMessage(Component.literal("\u00A7c3"), true);
								CreateMoreCryingObsidianMod.queueServerWork(10, () -> {
									if (entity instanceof Player _player && !_player.level().isClientSide())
										_player.displayClientMessage(Component.literal("\u00A762"), true);
									CreateMoreCryingObsidianMod.queueServerWork(10, () -> {
										if (entity instanceof Player _player && !_player.level().isClientSide())
											_player.displayClientMessage(Component.literal("\u00A7e1"), true);
										CreateMoreCryingObsidianMod.queueServerWork(10, () -> {
											if (!entity.onGround()) {
												if (entity instanceof Player _player && !_player.level().isClientSide())
													_player.displayClientMessage(Component.literal("\u00A7aLaunch"), true);
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH, 1, (int) getBlockNBTNumber(world, BlockPos.containing(x, y, z), "launch_direction"), false, false));
												if (world instanceof Level _level) {
													if (!_level.isClientSide()) {
														_level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wind_charge.wind_burst")),
																SoundSource.NEUTRAL, 1, 1);
													} else {
														_level.playLocalSound((entity.getX()), (entity.getY()), (entity.getZ()), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wind_charge.wind_burst")), SoundSource.NEUTRAL, 1, 1,
																false);
													}
												}
												world.addParticle(ParticleTypes.EXPLOSION, x, y, z, 0, 0, 0);
											}
										});
									});
								});
							});
						}
					}
				}
			}
		}
	}

	private static double getBlockNBTNumber(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getDouble(tag);
		return -1;
	}
}