package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMenus;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModEntities;
import net.mcreator.createmorecryingobsidian.entity.CogguientityEntity;
import net.mcreator.createmorecryingobsidian.entity.Cogguientity3Entity;
import net.mcreator.createmorecryingobsidian.entity.Cogguientity2Entity;

public class ColorfulBarrelGuidWhileThisGUIIsOpenTickProcedure {
	public static Entity execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return null;
		double x = 0;
		double y = 0;
		double z = 0;
		x = new Object() {
			double convert(String s) {
				try {
					return Double.parseDouble(s.trim());
				} catch (Exception e) {
				}
				return 0;
			}
		}.convert((entity instanceof Player _entity0 && _entity0.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "cordx", "") : "");
		y = new Object() {
			double convert(String s) {
				try {
					return Double.parseDouble(s.trim());
				} catch (Exception e) {
				}
				return 0;
			}
		}.convert((entity instanceof Player _entity1 && _entity1.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu1) ? _menu1.getMenuState(0, "cordy", "") : "");
		z = new Object() {
			double convert(String s) {
				try {
					return Double.parseDouble(s.trim());
				} catch (Exception e) {
				}
				return 0;
			}
		}.convert((entity instanceof Player _entity2 && _entity2.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu2) ? _menu2.getMenuState(0, "cordz", "") : "");
		if (1 <= (world.getBlockEntity(net.minecraft.core.BlockPos.containing(x, y, z)) instanceof com.simibubi.create.content.kinetics.base.KineticBlockEntity kbe ? Math.abs(kbe.getSpeed()) : 0)) {
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cogspin") >= 10 && getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cogspin") < 20) {
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						_blockEntity.getPersistentData().putDouble("cogspin", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cogspin") + 1));
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
				return world instanceof Level _level ? new Cogguientity2Entity(CreateMoreCryingObsidianModEntities.COGGUIENTITY_2.get(), _level) : null;
			} else if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cogspin") >= 20 && getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cogspin") < 30) {
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						_blockEntity.getPersistentData().putDouble("cogspin", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cogspin") + 1));
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
				return world instanceof Level _level ? new Cogguientity3Entity(CreateMoreCryingObsidianModEntities.COGGUIENTITY_3.get(), _level) : null;
			}
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cogspin") == 30) {
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						_blockEntity.getPersistentData().putDouble("cogspin", 1);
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
						_blockEntity.getPersistentData().putDouble("cogspin", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cogspin") + 1));
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			}
		}
		return world instanceof Level _level ? new CogguientityEntity(CreateMoreCryingObsidianModEntities.COGGUIENTITY.get(), _level) : null;
	}

	private static double getBlockNBTNumber(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getDouble(tag);
		return -1;
	}
}