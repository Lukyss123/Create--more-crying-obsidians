package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;

public class ReinforcedActivatedPinkCryingObsidianEntityWalksOnTheBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double speed = 0;
		speed = world.getBlockEntity(net.minecraft.core.BlockPos.containing(x, y, z)) instanceof com.simibubi.create.content.kinetics.base.KineticBlockEntity kbe ? Math.abs(kbe.getSpeed()) : 0;
		if (speed < 256 && speed >= 128) {
			if (!(entity instanceof ItemEntity)) {
				if (!(world instanceof Level _level1 && _level1.hasNeighborSignal(BlockPos.containing(x, y, z)))) {
					if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cooldown") >= 300) {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, (int) (600 + (speed - 128) * 40), (int) Math.floor((speed - 128) / 64)));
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
								_blockEntity.getPersistentData().putDouble("charges", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "charges") - 1));
								_blockEntity.getPersistentData().putDouble("cooldown", 0);
							}
							if (world instanceof Level _level)
								_level.sendBlockUpdated(_bp, _bs, _bs, 3);
						}
						if (entity instanceof LivingEntity _livEnt8 && _livEnt8.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1)
								|| entity instanceof LivingEntity _livEnt9 && _livEnt9.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2)
								|| entity instanceof LivingEntity _livEnt10 && _livEnt10.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3)) {
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.REVIVING, (int) (600 + (speed - 128) * 40), 0));
						}
					}
					if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Reinforced_Info == false) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("charges: " + Math.round(getBlockNBTNumber(world, BlockPos.containing(x, y, z), "charges")))), true);
					}
				}
			}
		} else if (speed >= 256) {
			if (!(entity instanceof ItemEntity)) {
				if (!(world instanceof Level _level15 && _level15.hasNeighborSignal(BlockPos.containing(x, y, z)))) {
					if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cooldown") >= 300) {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 6000, 2));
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
								_blockEntity.getPersistentData().putDouble("charges", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "charges") - 1));
								_blockEntity.getPersistentData().putDouble("cooldown", (-31));
							}
							if (world instanceof Level _level)
								_level.sendBlockUpdated(_bp, _bs, _bs, 3);
						}
						if (entity instanceof LivingEntity _livEnt22 && _livEnt22.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1)
								|| entity instanceof LivingEntity _livEnt23 && _livEnt23.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2)
								|| entity instanceof LivingEntity _livEnt24 && _livEnt24.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3)) {
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.REVIVING, 6000, 0));
						}
					} else if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cooldown") <= -1) {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 6000, 2));
						if (entity instanceof LivingEntity _livEnt28 && _livEnt28.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1)
								|| entity instanceof LivingEntity _livEnt29 && _livEnt29.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2)
								|| entity instanceof LivingEntity _livEnt30 && _livEnt30.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3)) {
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.REVIVING, 6000, 0));
						}
					}
					if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Reinforced_Info == false) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("charges: " + Math.round(getBlockNBTNumber(world, BlockPos.containing(x, y, z), "charges")))), true);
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