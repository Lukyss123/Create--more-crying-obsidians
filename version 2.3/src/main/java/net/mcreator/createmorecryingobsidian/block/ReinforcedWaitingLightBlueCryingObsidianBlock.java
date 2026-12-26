package net.mcreator.createmorecryingobsidian.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.InteractionResult;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.procedures.ReinforcedWaitingLightBlueCryingObsidianOnTickUpdateProcedure;
import net.mcreator.createmorecryingobsidian.procedures.ReinforcedWaitingLightBlueCryingObsidianOnBlockRightclickedProcedure;
import net.mcreator.createmorecryingobsidian.procedures.ReinforcedWaitingLightBlueCryingObsidianBlockAddedProcedure;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;
import net.mcreator.createmorecryingobsidian.block.entity.ReinforcedWaitingLightBlueCryingObsidianBlockEntity;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;
import net.mcreator.createmorecryingobsidian.procedures.WaitingReinforcedobsidiansteponProcedure;

import com.simibubi.create.content.kinetics.simpleRelays.ICogWheel;


public class ReinforcedWaitingLightBlueCryingObsidianBlock extends Block implements EntityBlock, ICogWheel {
	public ReinforcedWaitingLightBlueCryingObsidianBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.NETHERITE_BLOCK).strength(50f, 1200f).lightLevel(blockstate -> 13).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.IRON_XYLOPHONE));
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
		return new ItemStack(CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get());
	}

	@Override
	public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
		super.onPlace(blockstate, world, pos, oldState, moving);
		world.scheduleTick(pos, this, 1);
		ReinforcedWaitingLightBlueCryingObsidianBlockAddedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}

	@Override
	public void tick(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
		super.tick(blockstate, world, pos, random);
		ReinforcedWaitingLightBlueCryingObsidianOnTickUpdateProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
		world.scheduleTick(pos, this, 1);
	}

	@Override
	public InteractionResult useWithoutItem(BlockState blockstate, Level world, BlockPos pos, Player entity, BlockHitResult hit) {
		super.useWithoutItem(blockstate, world, pos, entity, hit);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		double hitX = hit.getLocation().x;
		double hitY = hit.getLocation().y;
		double hitZ = hit.getLocation().z;
		Direction direction = hit.getDirection();
		ReinforcedWaitingLightBlueCryingObsidianOnBlockRightclickedProcedure.execute(world, x, y, z, entity);
		return InteractionResult.SUCCESS;
	}

	@Override
	public MenuProvider getMenuProvider(BlockState state, Level worldIn, BlockPos pos) {
		BlockEntity tileEntity = worldIn.getBlockEntity(pos);
		return tileEntity instanceof MenuProvider menuProvider ? menuProvider : null;
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new ReinforcedWaitingLightBlueCryingObsidianBlockEntity(pos, state);
	}

	@Override
	public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
		super.triggerEvent(state, world, pos, eventID, eventParam);
		BlockEntity blockEntity = world.getBlockEntity(pos);
		return blockEntity != null && blockEntity.triggerEvent(eventID, eventParam);
	}

	@Override
	public boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	public int getAnalogOutputSignal(BlockState blockState, Level world, BlockPos pos) {
		BlockEntity tileentity = world.getBlockEntity(pos);
		if (tileentity instanceof ReinforcedWaitingLightBlueCryingObsidianBlockEntity be)
			return AbstractContainerMenu.getRedstoneSignalFromContainer(be);
		else
			return 0;
	}
	
	@Override
	public Direction.Axis getRotationAxis(BlockState state) {
	return Direction.Axis.Y;
	}

	@Override
	public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
	return face == Direction.DOWN;
	}

	@Override
	public <T extends BlockEntity> net.minecraft.world.level.block.entity.BlockEntityTicker<T> getTicker(Level level, BlockState state, net.minecraft.world.level.block.entity.BlockEntityType<T> blockEntityType) {
	return blockEntityType == CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_LIGHT_BLUE_CRYING_OBSIDIAN.get()
		? (lvl, pos, st, blockEntity) -> ((com.simibubi.create.content.kinetics.base.KineticBlockEntity) blockEntity).tick()
		: null;
	}

	@Override
	public void stepOn(Level world, BlockPos pos, BlockState blockstate, Entity entity) {
		super.stepOn(world, pos, blockstate, entity);
		WaitingReinforcedobsidiansteponProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ(), entity);
	}

	@Override
    public net.minecraft.world.ItemInteractionResult useItemOn(net.minecraft.world.item.ItemStack stack, net.minecraft.world.level.block.state.BlockState state, net.minecraft.world.level.Level level, net.minecraft.core.BlockPos pos, net.minecraft.world.entity.player.Player player, net.minecraft.world.InteractionHand hand, net.minecraft.world.phys.BlockHitResult hit) {
        return net.mcreator.createmorecryingobsidian.block.entity.CamouflageHelper.use(this, stack, level, pos, player, hand, hit);
    }

    @Override
    public void onRemove(net.minecraft.world.level.block.state.BlockState state, net.minecraft.world.level.Level level, net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState newState, boolean movedByPiston) {
        net.mcreator.createmorecryingobsidian.block.entity.CamouflageHelper.dropOnRemove(state, newState, level, pos);
        super.onRemove(state, level, pos, newState, movedByPiston);
    }
}