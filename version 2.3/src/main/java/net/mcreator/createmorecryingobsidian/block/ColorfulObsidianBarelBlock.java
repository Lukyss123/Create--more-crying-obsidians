package net.mcreator.createmorecryingobsidian.block;

import com.simibubi.create.content.kinetics.base.KineticBlock;
import com.simibubi.create.content.kinetics.simpleRelays.ICogWheel;
import com.simibubi.create.foundation.block.IBE;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.Containers;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.procedures.ColorfulObsidianBarelOnBlockRightclickedProcedure;
import net.mcreator.createmorecryingobsidian.procedures.ColorfulObsidianBarelBlockAddedProcedure;
import net.mcreator.createmorecryingobsidian.block.entity.ColorfulObsidianBarelBlockEntity;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;


import com.google.common.collect.ImmutableMap;


public class ColorfulObsidianBarelBlock extends KineticBlock implements IBE<ColorfulObsidianBarelBlockEntity>, ICogWheel {
public static final DirectionProperty FACING = DirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(0, 0, 0, 16, 16, 6), box(0, 0, 10, 16, 16, 16), box(0, 0, 6, 2, 2, 10), box(0, 14, 6, 2, 16, 10), box(14, 0, 6, 16, 2, 10), box(14, 14, 6, 16, 16, 10));
				case EAST -> Shapes.or(box(10, 0, 0, 16, 16, 16), box(0, 0, 0, 6, 16, 16), box(6, 0, 0, 10, 2, 2), box(6, 14, 0, 10, 16, 2), box(6, 0, 14, 10, 2, 16), box(6, 14, 14, 10, 16, 16));
				case WEST -> Shapes.or(box(0, 0, 0, 6, 16, 16), box(10, 0, 0, 16, 16, 16), box(6, 0, 14, 10, 2, 16), box(6, 14, 14, 10, 16, 16), box(6, 0, 0, 10, 2, 2), box(6, 14, 0, 10, 16, 2));
				case UP -> Shapes.or(box(0, 10, 0, 16, 16, 16), box(0, 0, 0, 16, 6, 16), box(0, 6, 0, 2, 10, 2), box(0, 6, 14, 2, 10, 16), box(14, 6, 0, 16, 10, 2), box(14, 6, 14, 16, 10, 16));
				case DOWN -> Shapes.or(box(0, 0, 0, 16, 6, 16), box(0, 10, 0, 16, 16, 16), box(0, 6, 14, 2, 10, 16), box(0, 6, 0, 2, 10, 2), box(14, 6, 14, 16, 10, 16), box(14, 6, 0, 16, 10, 2));
				default -> Shapes.or(box(0, 0, 10, 16, 16, 16), box(0, 0, 0, 16, 16, 6), box(14, 0, 6, 16, 2, 10), box(14, 14, 6, 16, 16, 10), box(0, 0, 6, 2, 2, 10), box(0, 14, 6, 2, 16, 10));
			};
		});
	}

	public ColorfulObsidianBarelBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.WOOD).strength(40f, 1200f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}
	@Override
	public boolean isLargeCog() {
		return false;
	}
	@Override
	public Direction.Axis getRotationAxis(BlockState state) {
		return state.getValue(FACING).getAxis();
	}

	@Override
	public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
		return face.getAxis() == getRotationAxis(state);
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = super.getStateForPlacement(context);
		if (state == null)
			return null;
		return state.setValue(FACING, context.getNearestLookingDirection().getOpposite());
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}

	@Override
	public Class<ColorfulObsidianBarelBlockEntity> getBlockEntityClass() {
		return ColorfulObsidianBarelBlockEntity.class;
	}

	@Override
	public BlockEntityType<? extends ColorfulObsidianBarelBlockEntity> getBlockEntityType() {
		return CreateMoreCryingObsidianModBlockEntities.COLORFUL_OBSIDIAN_BAREL.get();
	}

	@Override
public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
    return 0;
}

	@Override
	public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
		super.onPlace(blockstate, world, pos, oldState, moving);
		ColorfulObsidianBarelBlockAddedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ(), blockstate);
	}

	@Override
	public InteractionResult useWithoutItem(BlockState blockstate, Level world, BlockPos pos, Player entity, BlockHitResult hit) {
		super.useWithoutItem(blockstate, world, pos, entity, hit);
		ColorfulObsidianBarelOnBlockRightclickedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ(), entity);
		return InteractionResult.SUCCESS;
	}

	@Override
	public MenuProvider getMenuProvider(BlockState state, Level worldIn, BlockPos pos) {
		BlockEntity tileEntity = worldIn.getBlockEntity(pos);
		return tileEntity instanceof MenuProvider menuProvider ? menuProvider : null;
	}

	@Override
	public void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean isMoving) {
		if (state.getBlock() != newState.getBlock()) {
			BlockEntity blockEntity = world.getBlockEntity(pos);
			if (blockEntity instanceof ColorfulObsidianBarelBlockEntity be) {
				Containers.dropContents(world, pos, be);
				world.updateNeighbourForOutputSignal(pos, this);
			}
		}
		super.onRemove(state, world, pos, newState, isMoving);
	}

	@Override
	public boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	public int getAnalogOutputSignal(BlockState blockState, Level world, BlockPos pos) {
		BlockEntity tileentity = world.getBlockEntity(pos);
		if (tileentity instanceof ColorfulObsidianBarelBlockEntity be)
			return AbstractContainerMenu.getRedstoneSignalFromContainer(be);
		else
			return 0;
	}
	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}
	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return shapes.get(state);
	}

}