package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

public class ObsidianBootsBootsTickEventProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double fireHeight = 0;
		double sx = 0;
		double sy = 0;
		double sz = 0;
		boolean found = false;
		if (!entity.isShiftKeyDown()) {
			if (entity.onGround()) {
				if ((world.getBlockState(BlockPos.containing(x, y + -1, z))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x, y + -1, z), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y + -1, z + 0))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 1, y + -1, z), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 0, y + -1, z + 1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x, y + -1, z + 1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -1, y + -1, z + 0))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -1, y + -1, z), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 0, y + -1, z + -1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x, y + -1, z + -1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y + -1, z + 1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 1, y + -1, z + 1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -1, y + -1, z + 1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -1, y + -1, z + 1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -1, y + -1, z + -1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -1, y + -1, z + -1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y + -1, z + -1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 1, y + -1, z + -1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				assert Boolean.TRUE; //#dbg:ObsidianBootsBootsTickEvent:marker1
				if ((world.getBlockState(BlockPos.containing(x + 2, y + -1, z + 2))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 2, y + -1, z + 2), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y + -1, z + 2))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 1, y + -1, z + 2), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 0, y + -1, z + 2))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 0, y + -1, z + 2), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -1, y + -1, z + 2))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -1, y + -1, z + 2), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -2, y + -1, z + 2))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -2, y + -1, z + 2), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -2, y + -1, z + 1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -2, y + -1, z + 1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -2, y + -1, z + 0))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -2, y + -1, z + 0), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -2, y + -1, z + -1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -2, y + -1, z + -1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -2, y + -1, z + -2))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -2, y + -1, z + -2), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -1, y + -1, z + -2))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -1, y + -1, z + -2), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 0, y + -1, z + -2))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 0, y + -1, z + -2), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y + -1, z + -2))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 1, y + -1, z + -2), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y + -1, z + -2))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 2, y + -1, z + -2), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y + -1, z + -1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 2, y + -1, z + -1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y + -1, z + 0))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 2, y + -1, z + 0), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 2, y + -1, z + 1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 2, y + -1, z + 1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				assert Boolean.TRUE; //#dbg:ObsidianBootsBootsTickEvent:marker2
				if ((world.getBlockState(BlockPos.containing(x + 3, y + -1, z + -1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 3, y + -1, z + -1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 3, y + -1, z + 0))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 3, y + -1, z + 0), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 3, y + -1, z + 1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 3, y + -1, z + 1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				assert Boolean.TRUE; //#dbg:ObsidianBootsBootsTickEvent:marker3
				if ((world.getBlockState(BlockPos.containing(x + 1, y + -1, z + 3))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 1, y + -1, z + 3), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 0, y + -1, z + 3))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 0, y + -1, z + 3), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -1, y + -1, z + 3))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -1, y + -1, z + 3), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				assert Boolean.TRUE; //#dbg:ObsidianBootsBootsTickEvent:marker4
				if ((world.getBlockState(BlockPos.containing(x + -3, y + -1, z + 1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -3, y + -1, z + 1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -3, y + -1, z + 0))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -3, y + -1, z + 0), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + -3, y + -1, z + -1))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -3, y + -1, z + -1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				assert Boolean.TRUE; //#dbg:ObsidianBootsBootsTickEvent:marker5
				if ((world.getBlockState(BlockPos.containing(x + -1, y + -1, z + -3))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + -1, y + -1, z + -3), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 0, y + -1, z + -3))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 0, y + -1, z + -3), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x + 1, y + -1, z + -3))).getBlock() == Blocks.LAVA) {
					world.setBlock(BlockPos.containing(x + 1, y + -1, z + -3), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				}
				assert Boolean.TRUE; //#dbg:ObsidianBootsBootsTickEvent:marker6
			}
		}
	}
}