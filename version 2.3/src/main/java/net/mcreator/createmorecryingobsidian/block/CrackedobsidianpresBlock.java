package net.mcreator.createmorecryingobsidian.block;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.procedures.CrackedobsidianpresBlockAddedProcedure;

public class CrackedobsidianpresBlock extends Block {
	public CrackedobsidianpresBlock() {
		super(BlockBehaviour.Properties.of().instabreak());
	}

	@Override
	public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
		super.onPlace(blockstate, world, pos, oldState, moving);
		CrackedobsidianpresBlockAddedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}
}