package net.mcreator.createmorecryingobsidian.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;

import com.simibubi.create.content.kinetics.simpleRelays.ICogWheel;

//-----
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;
//-----
import net.mcreator.createmorecryingobsidian.procedures.ReinforcedactivatedlightgrayaddedProcedure;
import net.mcreator.createmorecryingobsidian.procedures.ReinforcedActivatedLightGrayCryingObsidianOnTickUpdateProcedure;
import net.mcreator.createmorecryingobsidian.procedures.ReinforcedActivated_LightGray_CryingObsidianEntityWalksOnTheBlockProcedure;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;
import net.mcreator.createmorecryingobsidian.block.entity.ReinforcedActivatedLightGrayCryingObsidianBlockEntity;

public class ReinforcedActivatedLightGrayCryingObsidianBlock extends Block implements EntityBlock, ICogWheel{ 
	public ReinforcedActivatedLightGrayCryingObsidianBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.NETHERITE_BLOCK).strength(50f, 1200f).lightLevel(blockstate -> 15).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.IRON_XYLOPHONE));
	}


	@Override
	public Direction.Axis getRotationAxis(BlockState state) {
		return Direction.Axis.Y;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
		return new ItemStack(CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN.get());
	}

	@Override
	public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
	super.onPlace(blockstate, world, pos, oldState, moving);
	world.scheduleTick(pos, this, 1);
	ReinforcedactivatedlightgrayaddedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}

	@Override
	public void tick(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
		super.tick(blockstate, world, pos, random);
		ReinforcedActivatedLightGrayCryingObsidianOnTickUpdateProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
		world.scheduleTick(pos, this, 1);
	}

	@Override
	public void stepOn(Level world, BlockPos pos, BlockState blockstate, Entity entity) {
		super.stepOn(world, pos, blockstate, entity);
		ReinforcedActivated_LightGray_CryingObsidianEntityWalksOnTheBlockProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ(), entity);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new ReinforcedActivatedLightGrayCryingObsidianBlockEntity(pos, state);
	}

	@Override
	public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
		super.triggerEvent(state, world, pos, eventID, eventParam);
		BlockEntity blockEntity = world.getBlockEntity(pos);
		return blockEntity != null && blockEntity.triggerEvent(eventID, eventParam);
	}
	
	@Override
	public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
		return face == Direction.DOWN;
	}

	@Override
	public <T extends BlockEntity> net.minecraft.world.level.block.entity.BlockEntityTicker<T> getTicker(Level level, BlockState state, net.minecraft.world.level.block.entity.BlockEntityType<T> blockEntityType) {
	return blockEntityType == CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_LIGHT_GRAY_CRYING_OBSIDIAN.get()
		? (lvl, pos, st, blockEntity) -> ((com.simibubi.create.content.kinetics.base.KineticBlockEntity) blockEntity).tick()
		: null;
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