package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

public class ReinforcedObsidianDischargerRightclickedOnBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:reinforced_activated_obsidians")))
				&& !((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN.get())
				&& !((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN.get())
				&& !((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN.get())
				&& !((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_CRYING_OBSIDIAN.get())) {
			if (!world.isClientSide()) {
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockEntity _blockEntity = world.getBlockEntity(_bp);
				BlockState _bs = world.getBlockState(_bp);
				if (_blockEntity != null) {
					_blockEntity.getPersistentData().putDouble("charges", 0);
				}
				if (world instanceof Level _level)
					_level.sendBlockUpdated(_bp, _bs, _bs, 3);
			}
		} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN.get()) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIME_CRYING_OBSIDIAN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Property<?> _propertyOld : _bso.getProperties()) {
					Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
					if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
						try {
							_bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN.get()) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Property<?> _propertyOld : _bso.getProperties()) {
					Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
					if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
						try {
							_bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN.get()) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_BROWN_CRYING_OBSIDIAN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Property<?> _propertyOld : _bso.getProperties()) {
					Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
					if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
						try {
							_bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_CRYING_OBSIDIAN.get()) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_CRYING_OBSIDIAN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Property<?> _propertyOld : _bso.getProperties()) {
					Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
					if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
						try {
							_bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		}
	}
}