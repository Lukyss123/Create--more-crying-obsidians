package net.mcreator.createmorecryingobsidian.block;

import com.simibubi.create.content.fluids.transfer.GenericItemEmptying;
import com.simibubi.create.content.fluids.transfer.GenericItemFilling;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import com.simibubi.create.content.processing.recipe.StandardProcessingRecipe;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

import net.mcreator.createmorecryingobsidian.block.entity.WindChamberBlockEntity;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;

import java.util.ArrayList;
import java.util.List;

public class WindChamberBlock extends Block implements EntityBlock, IRotate {
	/** 0 = žádný vítr, 1 = vzduch, 2 = haunting, 3 = splashing, 4 = blasting, 5 = smoking, 6 = jiný */
	public static final IntegerProperty WIND_VARIATION = IntegerProperty.create("wind_variation", 0, 255);

	public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

	public WindChamberBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.GLASS).strength(1f, 10f).requiresCorrectToolForDrops().noOcclusion().pushReaction(PushReaction.BLOCK).isRedstoneConductor((bs, br, bp) -> false));
		this.registerDefaultState(this.stateDefinition.any().setValue(WIND_VARIATION, 0).setValue(FACING, Direction.NORTH));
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
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
		return blockEntityType == CreateMoreCryingObsidianModBlockEntities.WIND_CHAMBER.get()
			? (lvl, pos, st, blockEntity) -> {
				if (blockEntity instanceof KineticBlockEntity kineticBe) {
					kineticBe.tick();
				}
			}
			: null;
	}

	// ---- Základ bloku ----

	@Override
	public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
		return true;
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(WIND_VARIATION, FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = super.getStateForPlacement(context);
		if (state == null)
			return null;
		return state.setValue(WIND_VARIATION, 0).setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	@Override
	public BlockState rotate(BlockState state, Rotation rotation) {
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	@Override
	public BlockState mirror(BlockState state, Mirror mirror) {
		return state.rotate(mirror.getRotation(state.getValue(FACING)));
	}

	@Override
	public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
		super.onPlace(blockstate, world, pos, oldState, moving);
		world.scheduleTick(pos, this, 1);
	}

	@Override
	public void tick(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
		super.tick(blockstate, world, pos, random);
		world.scheduleTick(pos, this, 1);
	}

	@Override
	public MenuProvider getMenuProvider(BlockState state, Level worldIn, BlockPos pos) {
		return null;
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new WindChamberBlockEntity(pos, state);
	}

	// ---- Pomocné metody pro interakci ----

	private static boolean isWrench(ItemStack stack) {
		ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
		return id.getNamespace().equals("create") && id.getPath().equals("wrench");
	}

	private static boolean isLeakyBucket(ItemStack stack) {
		ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
		return id.getNamespace().equals("create_more_crying_obsidian") && id.getPath().equals("leaky_bucket");
	}

	private static IFluidHandler handHandler(WindChamberBlockEntity chamber) {
		IFluidHandler strict = chamber.getFluidHandler();
		return new IFluidHandler() {
			@Override
			public int getTanks() {
				return strict.getTanks();
			}

			@Override
			public FluidStack getFluidInTank(int tank) {
				return strict.getFluidInTank(tank);
			}

			@Override
			public int getTankCapacity(int tank) {
				return strict.getTankCapacity(tank);
			}

			@Override
			public boolean isFluidValid(int tank, FluidStack stack) {
				return true;
			}

			@Override
			public int fill(FluidStack resource, FluidAction action) {
				return strict.fill(resource, action);
			}

			@Override
			public FluidStack drain(FluidStack resource, FluidAction action) {
				for (FluidTank t : chamber.tanksForHandExtraction()) {
					if (t.getFluid().getFluid().isSame(resource.getFluid()))
						return t.drain(resource.copy(), action);
				}
				return FluidStack.EMPTY;
			}

			@Override
			public FluidStack drain(int maxDrain, FluidAction action) {
				List<FluidTank> tanks = chamber.tanksForHandExtraction();
				if (tanks.isEmpty())
					return FluidStack.EMPTY;
				return tanks.get(0).drain(maxDrain, action);
			}
		};
	}

	private static void swapOne(Player player, InteractionHand hand, ItemStack held, ItemStack result) {
		if (held.getCount() == 1) {
			player.setItemInHand(hand, result.isEmpty() ? ItemStack.EMPTY : result);
		} else {
			held.shrink(1);
			if (!result.isEmpty() && !player.getInventory().add(result))
				player.drop(result, false);
		}
	}

	private static boolean tryCreateEmptying(Level world, Player player, InteractionHand hand, ItemStack held, WindChamberBlockEntity chamber) {
		if (!GenericItemEmptying.canItemBeEmptied(world, held))
			return false;
		var simulated = GenericItemEmptying.emptyItem(world, held.copyWithCount(1), true);
		FluidStack fluid = simulated.getFirst();
		if (fluid.isEmpty())
			return false;
		if (chamber.getFluidHandler().fill(fluid.copy(), IFluidHandler.FluidAction.SIMULATE) < fluid.getAmount())
			return false;

		var real = GenericItemEmptying.emptyItem(world, held.copyWithCount(1), false);
		chamber.getFluidHandler().fill(real.getFirst().copy(), IFluidHandler.FluidAction.EXECUTE);
		swapOne(player, hand, held, real.getSecond());
		return true;
	}

	private record ReverseMatch(ItemStack filled, int amount) {}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static ReverseMatch findReverseEmptying(Level world, ItemStack held, FluidStack available) {
		RecipeType<?> type = BuiltInRegistries.RECIPE_TYPE.get(ResourceLocation.fromNamespaceAndPath("create", "emptying"));
		if (type == null)
			return null;
		List<RecipeHolder<?>> holders = new ArrayList<>((List) world.getRecipeManager().getAllRecipesFor((RecipeType) type));
		for (RecipeHolder<?> holder : holders) {
			if (!(holder.value() instanceof StandardProcessingRecipe<?> r))
				continue;
			List<FluidStack> fluids = r.getFluidResults();
			if (fluids.isEmpty())
				continue;
			FluidStack recipeFluid = fluids.get(0);
			if (!FluidStack.isSameFluidSameComponents(recipeFluid, available))
				continue;
			if (recipeFluid.getAmount() > available.getAmount())
				continue;

			List<ProcessingOutput> outputs = r.getRollableResults();
			if (outputs.isEmpty())
				continue;
			ItemStack container = outputs.get(0).getStack();
			if (!ItemStack.isSameItemSameComponents(container, held))
				continue;

			if (r.getIngredients().isEmpty())
				continue;
			ItemStack[] options = r.getIngredients().get(0).getItems();
			if (options.length == 0)
				continue;
			return new ReverseMatch(options[0].copy(), recipeFluid.getAmount());
		}
		return null;
	}

	private static boolean tryReverseEmptying(Level world, Player player, InteractionHand hand, ItemStack held, WindChamberBlockEntity chamber) {
		for (FluidTank tank : chamber.tanksForHandExtraction()) {
			FluidStack available = tank.getFluid();
			if (available.isEmpty())
				continue;
			ReverseMatch match = findReverseEmptying(world, held, available);
			if (match == null)
				continue;
			tank.drain(match.amount(), IFluidHandler.FluidAction.EXECUTE);
			swapOne(player, hand, held, match.filled());
			return true;
		}
		return false;
	}

	private static boolean tryCreateFilling(Level world, Player player, InteractionHand hand, ItemStack held, WindChamberBlockEntity chamber) {
		if (!GenericItemFilling.canItemBeFilled(world, held))
			return false;
		for (FluidTank tank : chamber.tanksForHandExtraction()) {
			FluidStack available = tank.getFluid();
			if (available.isEmpty())
				continue;
			int required = GenericItemFilling.getRequiredAmountForItem(world, held.copyWithCount(1), available.copy());
			if (required <= 0 || required > available.getAmount())
				continue;
			ItemStack filled = GenericItemFilling.fillItem(world, required, held.copyWithCount(1), available.copy());
			if (filled.isEmpty())
				continue;

			var back = GenericItemEmptying.emptyItem(world, filled.copy(), true);
			FluidStack backFluid = back.getFirst();
			if (backFluid.isEmpty()
				|| !FluidStack.isSameFluidSameComponents(backFluid, available)
				|| backFluid.getAmount() != required
				|| !ItemStack.isSameItemSameComponents(back.getSecond(), held))
				continue;

			tank.drain(required, IFluidHandler.FluidAction.EXECUTE);
			swapOne(player, hand, held, filled);
			return true;
		}
		return false;
	}

	// ---- Interakce hráče ----

	@Override
	public InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
		if (world.isClientSide) return InteractionResult.SUCCESS;
		BlockEntity be = world.getBlockEntity(pos);
		if (!(be instanceof WindChamberBlockEntity chamber))
			return InteractionResult.PASS;

		List<ItemStack> extracted = chamber.extractForInteraction();
		if (extracted.isEmpty())
			return InteractionResult.PASS;

		for (ItemStack stack : extracted) {
			if (!player.getInventory().add(stack)) {
				player.drop(stack, false);
			}
		}
		return InteractionResult.CONSUME;
	}

	@Override
	protected ItemInteractionResult useItemOn(ItemStack heldStack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
		if (heldStack.isEmpty())
			return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

		if (isWrench(heldStack)) {
			if (!world.isClientSide) {
				world.setBlock(pos, state.setValue(FACING, state.getValue(FACING).getClockWise()), 3);
			}
			return ItemInteractionResult.sidedSuccess(world.isClientSide);
		}

		BlockEntity be = world.getBlockEntity(pos);
		if (!(be instanceof WindChamberBlockEntity chamber))
			return ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION;

		if (world.isClientSide)
			return ItemInteractionResult.SUCCESS;

		if (isLeakyBucket(heldStack)) {
			List<FluidStack> drained = chamber.drainAllForLeakyBucket();
			if (drained.isEmpty())
				return ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION;
			for (FluidStack fs : drained) {
				String path = BuiltInRegistries.FLUID.getKey(fs.getFluid()).getPath();
				if (path.contains("milk")) {
					player.removeAllEffects();
				} else if (path.contains("lava")) {
					player.igniteForSeconds(7.5f);
				} else if (path.contains("water")) {
					player.clearFire();
				} else if (path.contains("powder_snow")) {
					player.setTicksFrozen(200);
				}
			}
			return ItemInteractionResult.CONSUME;
		}

		boolean isContainer = heldStack.getCapability(Capabilities.FluidHandler.ITEM) != null;
		if (isContainer && FluidUtil.interactWithFluidHandler(player, hand, handHandler(chamber)))
			return ItemInteractionResult.CONSUME;

		if (tryCreateEmptying(world, player, hand, heldStack, chamber))
			return ItemInteractionResult.CONSUME;
		if (tryReverseEmptying(world, player, hand, heldStack, chamber))
			return ItemInteractionResult.CONSUME;
		if (tryCreateFilling(world, player, hand, heldStack, chamber))
			return ItemInteractionResult.CONSUME;

		if (isContainer || GenericItemEmptying.canItemBeEmptied(world, heldStack) || GenericItemFilling.canItemBeFilled(world, heldStack))
			return ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION;

		ItemStack toInsert = heldStack.copy();
		ItemStack remainder = chamber.insertFromInteraction(toInsert);
		if (remainder.getCount() == heldStack.getCount())
			return ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION;

		heldStack.setCount(remainder.getCount());
		return ItemInteractionResult.CONSUME;
	}

	// ---- Události bloku ----

	@Override
	public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
		super.triggerEvent(state, world, pos, eventID, eventParam);
		BlockEntity blockEntity = world.getBlockEntity(pos);
		return blockEntity != null && blockEntity.triggerEvent(eventID, eventParam);
	}

	@Override
	public void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean isMoving) {
		if (state.getBlock() != newState.getBlock()) {
			BlockEntity blockEntity = world.getBlockEntity(pos);
			if (blockEntity instanceof WindChamberBlockEntity be) {
				for (ItemStack stack : be.getAllStacksSnapshot()) {
					if (!stack.isEmpty()) {
						Containers.dropItemStack(world, pos.getX(), pos.getY(), pos.getZ(), stack);
					}
				}
				world.updateNeighbourForOutputSignal(pos, this);
			}
			super.onRemove(state, world, pos, newState, isMoving);
		}
	}

	@Override
	public boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	public int getAnalogOutputSignal(BlockState blockState, Level world, BlockPos pos) {
		BlockEntity tileentity = world.getBlockEntity(pos);
		if (tileentity instanceof WindChamberBlockEntity be)
			return AbstractContainerMenu.getRedstoneSignalFromContainer(be);
		return 0;
	}
}