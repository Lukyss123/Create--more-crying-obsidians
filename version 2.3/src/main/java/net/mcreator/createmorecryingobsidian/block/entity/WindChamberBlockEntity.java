package net.mcreator.createmorecryingobsidian.block.entity;

import com.simibubi.create.content.fluids.transfer.GenericItemEmptying;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.fan.IAirCurrentSource;
import com.simibubi.create.content.kinetics.fan.processing.FanProcessingType;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringBehaviour;
import com.simibubi.create.AllParticleTypes;
import com.simibubi.create.content.fluids.particle.FluidParticleData;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.minecraft.util.Mth;
import net.minecraft.core.particles.DustParticleOptions;
import org.joml.Vector3f;

import com.mojang.logging.LogUtils;

import net.createmod.catnip.math.VecHelper;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

import net.mcreator.createmorecryingobsidian.FanProcessingBridge;
import net.mcreator.createmorecryingobsidian.FanRecipeLookup;
import net.mcreator.createmorecryingobsidian.WindProcessingRecipe;
import net.mcreator.createmorecryingobsidian.WindProcessingRecipes;
import net.mcreator.createmorecryingobsidian.block.WindChamberBlock;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;

import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class WindChamberBlockEntity extends KineticBlockEntity implements WorldlyContainer {

	private static final Logger LOGGER = LogUtils.getLogger();

	private static final double MIN_SPEED = 64;
	private static final double BOOST_PER_RPM = 0.010417;
	private static final int MAX_WIND_SCAN = 32;
	public static final int INPUT_SLOTS_COUNT = 10;
	public static final int OUTPUT_SLOTS_COUNT = 10;
	public static final int TOTAL_SLOTS = INPUT_SLOTS_COUNT + OUTPUT_SLOTS_COUNT;

	public static final int FLUID_INPUT_TANKS_COUNT = 3;
	public static final int FLUID_OUTPUT_TANKS_COUNT = 3;
	public static final int TANK_CAPACITY_MB = 1000;

	public static final int WIND_NONE = 0;
	public static final int WIND_AIR = 1;
	public static final int WIND_HAUNTING = 2;
	public static final int WIND_SPLASHING = 3;
	public static final int WIND_BLASTING = 4;
	public static final int WIND_SMOKING = 5;
	public static final int WIND_OTHER = 6;

	private static final SoundEvent SND_LAVA = sound("block.lava.ambient");
	private static final SoundEvent SND_WATER = sound("block.water.ambient");
	private static final SoundEvent SND_SMOKING = sound("block.campfire.crackle");
	private static final SoundEvent SND_HAUNTING = sound("particle.soul_escape");
	private static final SoundEvent SND_WIND = sound("entity.phantom.flap");

	private static SoundEvent sound(String id) {
		return SoundEvent.createVariableRangeEvent(ResourceLocation.withDefaultNamespace(id));
	}

	private static final int[] ALL_SLOTS;
	static {
		ALL_SLOTS = new int[TOTAL_SLOTS];
		for (int i = 0; i < TOTAL_SLOTS; i++) ALL_SLOTS[i] = i;
	}

	private NonNullList<ItemStack> items = NonNullList.withSize(TOTAL_SLOTS, ItemStack.EMPTY);

	private final FluidTank[] inputTanks = new FluidTank[FLUID_INPUT_TANKS_COUNT];
	private final FluidTank[] outputTanks = new FluidTank[FLUID_OUTPUT_TANKS_COUNT];

		{
		for (int i = 0; i < FLUID_INPUT_TANKS_COUNT; i++) {
			inputTanks[i] = new FluidTank(TANK_CAPACITY_MB) {
				@Override
				protected void onContentsChanged() {
					tankChanged();
				}
			};
		}
		for (int i = 0; i < FLUID_OUTPUT_TANKS_COUNT; i++) {
			outputTanks[i] = new FluidTank(TANK_CAPACITY_MB) {
				@Override
				protected void onContentsChanged() {
					tankChanged();
				}
			};
		}
	}

	private void tankChanged() {
		setChanged();
		if (level != null && !level.isClientSide)
			sendData();
	}

	// prostor pro tekutiny uvnitř (v šestnáctinách bloku), používá renderer i částice
	public static final float FLUID_MIN_XZ = 2 / 16f;
	public static final float FLUID_MAX_XZ = 15 / 16f;
	public static final float FLUID_MIN_Y = 3 / 16f;
	public static final float FLUID_MAX_Y = 13 / 16f;


	public List<FluidStack> getRenderedFluids() {
		List<FluidStack> out = new ArrayList<>();
		List<FluidTank> all = new ArrayList<>();
		for (FluidTank t : inputTanks) all.add(t);
		for (FluidTank t : outputTanks) all.add(t);
		for (FluidTank t : all) {
			FluidStack f = t.getFluid();
			if (f.isEmpty())
				continue;
			boolean merged = false;
			for (FluidStack ex : out) {
				if (FluidStack.isSameFluidSameComponents(ex, f)) {
					ex.grow(f.getAmount());
					merged = true;
					break;
				}
			}
			if (!merged)
				out.add(f.copy());
		}
		return out;
	}


	public static final float FLUID_FULL_AMOUNT = 1000f;


	public float getFluidSurface() {
		int total = 0;
		for (FluidStack f : getRenderedFluids())
			total += f.getAmount();
		if (total < 1)
			return 0f;
		float level = Mth.clamp(total / FLUID_FULL_AMOUNT, 0f, 1f);
		level = 1 - ((1 - level) * (1 - level));
		return FLUID_MIN_Y + (FLUID_MAX_Y - FLUID_MIN_Y) * level;
	}

	@Override
	public void setChanged() {
		super.setChanged();
		if (level != null && !level.isClientSide)
			sendData();
	}


	private final IFluidHandler fluidHandler = new IFluidHandler() {
		@Override
		public int getTanks() {
			return FLUID_INPUT_TANKS_COUNT + FLUID_OUTPUT_TANKS_COUNT;
		}

		@Override
		public FluidStack getFluidInTank(int tank) {
			return tank < FLUID_INPUT_TANKS_COUNT
				? inputTanks[tank].getFluid()
				: outputTanks[tank - FLUID_INPUT_TANKS_COUNT].getFluid();
		}

		@Override
		public int getTankCapacity(int tank) {
			return TANK_CAPACITY_MB;
		}

		@Override
		public boolean isFluidValid(int tank, FluidStack stack) {
			return true;
		}

		@Override
		public int fill(FluidStack resource, FluidAction action) {
			if (resource.isEmpty()) return 0;
			int alreadyStored = 0;
			for (FluidTank tank : inputTanks) {
				if (!tank.getFluid().isEmpty() && tank.getFluid().getFluid().isSame(resource.getFluid()))
					alreadyStored += tank.getFluid().getAmount();
			}
			int room = TANK_CAPACITY_MB - alreadyStored;
			if (room <= 0) return 0;

			FluidStack capped = resource.copy();
			capped.setAmount(Math.min(resource.getAmount(), room));
			int originalAmount = capped.getAmount();

			for (FluidTank tank : inputTanks) {
				if (capped.isEmpty()) break;
				if (tank.getFluid().isEmpty() || tank.getFluid().getFluid().isSame(capped.getFluid())) {
					int filled = tank.fill(capped.copy(), action);
					capped.shrink(filled);
				}
			}
			return originalAmount - capped.getAmount();
		}

		@Override
		public FluidStack drain(FluidStack resource, FluidAction action) {
			for (FluidTank tank : outputTanks) {
				if (!tank.getFluid().isEmpty() && tank.getFluid().getFluid().isSame(resource.getFluid()))
					return tank.drain(resource.copy(), action);
			}
			return FluidStack.EMPTY;
		}

		@Override
		public FluidStack drain(int maxDrain, FluidAction action) {
			for (FluidTank tank : outputTanks) {
				if (!tank.getFluid().isEmpty())
					return tank.drain(maxDrain, action);
			}
			return FluidStack.EMPTY;
		}
	};

	public IFluidHandler getFluidHandler() {
		return fluidHandler;
	}


	public List<FluidTank> tanksForHandExtraction() {
		List<FluidTank> out = new ArrayList<>();
		for (FluidTank t : outputTanks)
			if (!t.getFluid().isEmpty()) out.add(t);
		if (!out.isEmpty()) return out;
		for (FluidTank t : inputTanks)
			if (!t.getFluid().isEmpty()) out.add(t);
		return out;
	}


	public List<FluidStack> drainAllForLeakyBucket() {
		List<FluidStack> result = new ArrayList<>();
		for (FluidTank t : tanksForHandExtraction()) {
			result.add(t.getFluid().copy());
			t.drain(Integer.MAX_VALUE, IFluidHandler.FluidAction.EXECUTE);
		}
		if (!result.isEmpty()) setChanged();
		return result;
	}

	private FilteringBehaviour filtering;

	// zpracování vlastního wind_processing receptu
	private int processingTicksRemaining = -1;
	private WindProcessingRecipe activeRecipe;
	private List<Integer> activeItemSlots;
	private List<Integer> activeFluidTanks;
	private int activeBatchCount = 1;

	// zpracování originálního fan receptu
	private int activeFanSlot = -1;
	private FanProcessingType activeFanType;
	private ItemStack activeFanItem = ItemStack.EMPTY;
	/** Výstupy nalezeného receptu (losují se při dokončení). null = vítr z jiného modu, výsledky jsou pevně v activeFanResults. */
	private List<FanRecipeLookup.Output> activeFanOutputs = null;
	/** Co se musí vejít do výstupu (nejhorší případ), nebo pevné výsledky u cizího větru. */
	private List<ItemStack> activeFanCheck = List.of();
	private List<ItemStack> activeFanResults = List.of();

	private int selectCooldown = 0;
	private int debugCounter = 0;

	// vítr
	private boolean windPresent = false;
	private ResourceLocation windTypeId = null;
	private FanProcessingType windFanType = null;
	private int windCheckCooldown = 0;

	public WindChamberBlockEntity(BlockPos pos, BlockState state) {
		super(CreateMoreCryingObsidianModBlockEntities.WIND_CHAMBER.get(), pos, state);
	}

	@Override
	public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
		super.addBehaviours(behaviours);
		filtering = new FilteringBehaviour(this, new WindChamberValueBox()).forRecipes();
		behaviours.add(filtering);
	}

	static class WindChamberValueBox extends ValueBoxTransform.Sided {
		@Override
		protected Vec3 getSouthLocation() {
			return VecHelper.voxelSpace(8, 8, 16.05);
		}

		@Override
		protected boolean isSideActive(BlockState state, Direction direction) {
			if (!direction.getAxis().isHorizontal())
				return false;
			Direction fluidSide = state.getValue(WindChamberBlock.FACING);
			Direction windSide = fluidSide.getOpposite();
			return direction != fluidSide && direction != windSide;
		}
	}

	private boolean isInputSlot(int slot) {
		return slot >= 0 && slot < INPUT_SLOTS_COUNT;
	}

	private boolean isOutputSlot(int slot) {
		return slot >= INPUT_SLOTS_COUNT && slot < TOTAL_SLOTS;
	}

	private Direction getWindSide() {
		return getBlockState().getValue(WindChamberBlock.FACING).getOpposite();
	}

	// ---- WorldlyContainer ----

	@Override
	public int[] getSlotsForFace(Direction side) {
		return ALL_SLOTS;
	}

	@Override
	public boolean canPlaceItemThroughFace(int index, ItemStack itemStack, Direction direction) {
		return isInputSlot(index) && canPlaceItem(index, itemStack);
	}

	@Override
	public boolean canTakeItemThroughFace(int index, ItemStack itemStack, Direction direction) {
		return isOutputSlot(index);
	}

	@Override
	public int getContainerSize() {
		return TOTAL_SLOTS;
	}

	@Override
	public boolean isEmpty() {
		for (ItemStack stack : items)
			if (!stack.isEmpty())
				return false;
		return true;
	}

	@Override
	public ItemStack getItem(int slot) {
		return items.get(slot);
	}

	@Override
	public ItemStack removeItem(int slot, int amount) {
		ItemStack result = ContainerHelper.removeItem(items, slot, amount);
		if (!result.isEmpty())
			setChanged();
		return result;
	}

	@Override
	public ItemStack removeItemNoUpdate(int slot) {
		return ContainerHelper.takeItem(items, slot);
	}

	@Override
	public void setItem(int slot, ItemStack stack) {
		items.set(slot, stack);
		if (stack.getCount() > getMaxStackSize())
			stack.setCount(getMaxStackSize());
		setChanged();
	}

	@Override
	public boolean canPlaceItem(int index, ItemStack stack) {
		if (!isInputSlot(index))
			return false;
		ItemStack existing = items.get(index);
		if (!existing.isEmpty())
			return ItemStack.isSameItemSameComponents(existing, stack);
		for (int i = 0; i < INPUT_SLOTS_COUNT; i++) {
			if (i == index) continue;
			ItemStack other = items.get(i);
			if (!other.isEmpty() && ItemStack.isSameItemSameComponents(other, stack))
				return false;
		}
		return true;
	}

	@Override
	public boolean stillValid(Player player) {
		return level != null && level.getBlockEntity(worldPosition) == this
			&& player.distanceToSqr(worldPosition.getX() + 0.5, worldPosition.getY() + 0.5, worldPosition.getZ() + 0.5) <= 64.0;
	}

	@Override
	public void clearContent() {
		items.clear();
		resetProcessing();
	}

	// ---- Vkládání a vybírání rukou ----

	public ItemStack insertFromInteraction(ItemStack toInsert) {
		if (toInsert.isEmpty()) return toInsert;
		for (int i = 0; i < INPUT_SLOTS_COUNT; i++) {
			ItemStack existing = items.get(i);
			if (!existing.isEmpty() && ItemStack.isSameItemSameComponents(existing, toInsert)) {
				int room = existing.getMaxStackSize() - existing.getCount();
				if (room <= 0) continue;
				int move = Math.min(room, toInsert.getCount());
				existing.grow(move);
				toInsert.shrink(move);
				setChanged();
				if (toInsert.isEmpty()) return ItemStack.EMPTY;
			}
		}
		for (int i = 0; i < INPUT_SLOTS_COUNT; i++) {
			if (items.get(i).isEmpty() && canPlaceItem(i, toInsert)) {
				items.set(i, toInsert.copy());
				toInsert.setCount(0);
				setChanged();
				return ItemStack.EMPTY;
			}
		}
		return toInsert;
	}

	public List<ItemStack> extractForInteraction() {
		List<ItemStack> result = new ArrayList<>();
		boolean outputHasAnything = false;
		for (int i = INPUT_SLOTS_COUNT; i < TOTAL_SLOTS; i++) {
			if (!items.get(i).isEmpty()) {
				outputHasAnything = true;
				break;
			}
		}
		if (outputHasAnything) {
			for (int i = INPUT_SLOTS_COUNT; i < TOTAL_SLOTS; i++) {
				if (!items.get(i).isEmpty()) {
					result.add(items.get(i).copy());
					items.set(i, ItemStack.EMPTY);
				}
			}
		} else {
			for (int i = 0; i < TOTAL_SLOTS; i++) {
				if (!items.get(i).isEmpty()) {
					result.add(items.get(i).copy());
					items.set(i, ItemStack.EMPTY);
				}
			}
			resetProcessing();
		}
		if (!result.isEmpty()) setChanged();
		return result;
	}

	// ---- Ukládání do NBT ----

	@Override
	protected void write(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
		super.write(tag, registries, clientPacket);
		ContainerHelper.saveAllItems(tag, items, registries);
		for (int i = 0; i < FLUID_INPUT_TANKS_COUNT; i++)
			tag.put("InputTank" + i, inputTanks[i].writeToNBT(registries, new CompoundTag()));
		for (int i = 0; i < FLUID_OUTPUT_TANKS_COUNT; i++)
			tag.put("OutputTank" + i, outputTanks[i].writeToNBT(registries, new CompoundTag()));
	}

	@Override
	protected void read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
		super.read(tag, registries, clientPacket);
		items = NonNullList.withSize(TOTAL_SLOTS, ItemStack.EMPTY);
		ContainerHelper.loadAllItems(tag, items, registries);
		for (int i = 0; i < FLUID_INPUT_TANKS_COUNT; i++)
			inputTanks[i].readFromNBT(registries, tag.getCompound("InputTank" + i));
		for (int i = 0; i < FLUID_OUTPUT_TANKS_COUNT; i++)
			outputTanks[i].readFromNBT(registries, tag.getCompound("OutputTank" + i));
	}

	// ---- Goggles tooltip ----

	private static double speedMultiplier(double speed) {
		return 1.0 + Math.max(0, speed - MIN_SPEED) * BOOST_PER_RPM;
	}

	@Override
	public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
		super.addToGoggleTooltip(tooltip, isPlayerSneaking);

		double speed = Math.abs(getSpeed());

		if (speed > 0 && speed < MIN_SPEED) {
			tooltip.add(Component.literal(""));
			tooltip.add(Component.literal("    Speed Requirement:").withStyle(ChatFormatting.GOLD));
			tooltip.add(Component.literal("    It appears that this Wind Centrifuge ").withStyle(ChatFormatting.GRAY));
			tooltip.add(Component.literal("    is ").withStyle(ChatFormatting.GRAY)
				.append(Component.literal("not ").withStyle(ChatFormatting.WHITE))
				.append(Component.literal("rotating with ").withStyle(ChatFormatting.GRAY))
				.append(Component.literal("enough speed").withStyle(ChatFormatting.WHITE))
				.append(Component.literal(".").withStyle(ChatFormatting.GRAY)));
		}

		
		int wind = getBlockState().getValue(WindChamberBlock.WIND_VARIATION);

		if (wind == WIND_NONE) {
			tooltip.add(Component.literal("    Wind: ").withStyle(ChatFormatting.GOLD)
			.append(Component.literal("Missing").withStyle(ChatFormatting.RED)));
			tooltip.add(Component.literal("    A fan has to blow into the ").withStyle(ChatFormatting.GRAY)
				.append(Component.literal(getWindSide().getName()).withStyle(ChatFormatting.WHITE))
				.append(Component.literal(" side.").withStyle(ChatFormatting.GRAY)));
		} else {
			String name;
			switch (wind) {
				case WIND_AIR -> name = "Air";
				case WIND_HAUNTING -> name = "Haunting";
				case WIND_SPLASHING -> name = "Splashing";
				case WIND_BLASTING -> name = "Blasting";
				case WIND_SMOKING -> name = "Smoking";
				default -> name = "Other";
			}
			tooltip.add(Component.literal("    Wind: " + name).withStyle(ChatFormatting.WHITE));
		}
		return true;
	}


	// ---- Ladící výpisy (jednou za 5 s, jen když je v komoře nějaký item) ----

	private void dbg(String message) {
		if (debugCounter % 100 == 0 && !isEmpty()) {
			LOGGER.info("[WindChamber] {} (pos={})", message, worldPosition);
		}
	}

	// ---- Detekce větru ----

	private static int windCode(boolean present, ResourceLocation id) {
		if (!present) return WIND_NONE;
		if (id == null) return WIND_AIR;
		if (id.getNamespace().equals("create")) {
			switch (id.getPath()) {
				case "haunting": return WIND_HAUNTING;
				case "splashing": return WIND_SPLASHING;
				case "blasting": return WIND_BLASTING;
				case "smoking": return WIND_SMOKING;
				default: break;
			}
		}
		return WIND_OTHER;
	}

	private void refreshWind() {
		boolean present = false;
		ResourceLocation id = null;
		Direction dir = getWindSide();
		FanProcessingType catalyst = null;
		for (int k = 1; k <= MAX_WIND_SCAN; k++) {
			BlockPos p = worldPosition.relative(dir, k);
			BlockEntity be = level.getBlockEntity(p);
			if (be instanceof IAirCurrentSource src) {
				if (src.getAirCurrent() != null
					&& src.getSpeed() != 0
					&& src.getAirflowOriginSide() == dir.getOpposite()
					&& k <= src.getMaxDistance()) {
					present = true;
					id = catalyst == null ? null
						: com.simibubi.create.api.registry.CreateBuiltInRegistries.FAN_PROCESSING_TYPE.getKey(catalyst);
				}
				break;
			}
			FanProcessingType here = FanProcessingType.getAt(level, p);
			if (catalyst == null && here != null)
				catalyst = here;
			if (here == null && !level.getBlockState(p).getCollisionShape(level, p).isEmpty())
				break;
		}
		windPresent = present;
		windTypeId = id;
		windFanType = present ? catalyst : null;

		int code = windCode(present, id);
		BlockState st = getBlockState();
		if (st.getValue(WindChamberBlock.WIND_VARIATION) != code) {
			level.setBlock(worldPosition, st.setValue(WindChamberBlock.WIND_VARIATION, code), 2);
		}
	}

	// ---- Zvuky při craftění ----

	private void playCraftingSound(double speed) {
		if (level.getGameTime() % 20 != 0) return;
		SoundEvent s;
		float volume;
		switch (windCode(windPresent, windTypeId)) {
			case WIND_BLASTING -> { s = SND_LAVA; volume = 0.6f; }
			case WIND_SPLASHING -> { s = SND_WATER; volume = 0.6f; }
			case WIND_SMOKING -> { s = SND_SMOKING; volume = 0.6f; }
			case WIND_HAUNTING -> { s = SND_HAUNTING; volume = 2.0f; }
			default -> { s = SND_WIND; volume = 0.8f; }
		}
		float pitch = 0.8f + (float) Math.min(1.0, speed / 256.0) * 0.4f;
		level.playSound(null, worldPosition, s, SoundSource.BLOCKS, volume, pitch);
	}

	// ---- Výstupní sloty (Millstone styl: každý druh itemu má jeden slot, když je plný, zpracování stojí) ----

	private int findSlotIn(List<ItemStack> outputs, ItemStack toPlace) {
		boolean existingFound = false;
		for (int i = 0; i < outputs.size(); i++) {
			ItemStack ex = outputs.get(i);
			if (!ex.isEmpty() && ItemStack.isSameItemSameComponents(ex, toPlace)) {
				existingFound = true;
				if (ex.getCount() + toPlace.getCount() <= ex.getMaxStackSize())
					return i;
			}
		}
		if (existingFound)
			return -1;
		for (int i = 0; i < outputs.size(); i++) {
			if (outputs.get(i).isEmpty() && toPlace.getCount() <= toPlace.getMaxStackSize())
				return i;
		}
		return -1;
	}

	/** Vloží všechny výsledky najednou, nebo nic (při simulate jen ověří, že se vejdou). */
	private boolean insertResults(List<ItemStack> results, boolean simulate) {
		List<ItemStack> out = new ArrayList<>();
		for (int i = INPUT_SLOTS_COUNT; i < TOTAL_SLOTS; i++)
			out.add(items.get(i).copy());

		for (ItemStack res : results) {
			if (res.isEmpty()) continue;
			int slot = findSlotIn(out, res);
			if (slot == -1) return false;
			ItemStack ex = out.get(slot);
			if (ex.isEmpty())
				out.set(slot, res.copy());
			else
				ex.grow(res.getCount());
		}
		if (!simulate) {
			for (int i = 0; i < out.size(); i++)
				items.set(INPUT_SLOTS_COUNT + i, out.get(i));
		}
		return true;
	}

	private int findOutputTankFor(FluidStack toPlace) {
		boolean existingTankFound = false;
		for (int i = 0; i < FLUID_OUTPUT_TANKS_COUNT; i++) {
			FluidStack existing = outputTanks[i].getFluid();
			if (!existing.isEmpty() && existing.getFluid().isSame(toPlace.getFluid())) {
				existingTankFound = true;
				if (existing.getAmount() + toPlace.getAmount() <= outputTanks[i].getCapacity())
					return i;
			}
		}
		if (existingTankFound)
			return -1;
		for (int i = 0; i < FLUID_OUTPUT_TANKS_COUNT; i++) {
			if (outputTanks[i].getFluid().isEmpty())
				return i;
		}
		return -1;
	}

	// ---- Filtr (itemy i tekutiny) ----


	private FluidStack filterFluid(ItemStack filterItem) {
		try {
			IFluidHandlerItem handler = filterItem.copyWithCount(1).getCapability(Capabilities.FluidHandler.ITEM);
			if (handler != null) {
				for (int i = 0; i < handler.getTanks(); i++) {
					FluidStack fs = handler.getFluidInTank(i);
					if (!fs.isEmpty())
						return fs.copy();
				}
			}
			if (GenericItemEmptying.canItemBeEmptied(level, filterItem)) {
				var emptied = GenericItemEmptying.emptyItem(level, filterItem.copyWithCount(1), true);
				if (!emptied.getFirst().isEmpty())
					return emptied.getFirst().copy();
			}
		} catch (Exception e) {

		}
		return FluidStack.EMPTY;
	}


	private boolean matchesFilterFor(List<ItemStack> itemResults, List<FluidStack> fluidResults) {
		if (filtering == null) return true;
		ItemStack filterItem = filtering.getFilter();
		if (filterItem.isEmpty()) return true;

		for (ItemStack r : itemResults)
			if (ItemStack.isSameItem(filterItem, r)) return true;

		FluidStack wanted = filterFluid(filterItem);
		if (!wanted.isEmpty()) {
			for (FluidStack fr : fluidResults)
				if (fr.getFluid().isSame(wanted.getFluid())) return true;
		}
		return false;
	}

	private boolean matchesFilter(WindProcessingRecipe recipe) {
		List<ItemStack> itemResults = new ArrayList<>();
		for (WindProcessingRecipe.Result r : recipe.getResults())
			itemResults.add(r.item());
		List<FluidStack> fluidResults = new ArrayList<>();
		for (WindProcessingRecipe.FluidResult fr : recipe.getFluidResults())
			fluidResults.add(fr.fluid());
		if (itemResults.isEmpty() && fluidResults.isEmpty()) return true;
		return matchesFilterFor(itemResults, fluidResults);
	}

	// ---- Vlastní recepty (wind_processing) ----

	private boolean matchesWindType(WindProcessingRecipe recipe, ResourceLocation currentTypeId) {
		Optional<ResourceLocation> required = recipe.getRequiredWindType();
		if (required.isEmpty())
			return currentTypeId == null;
		return required.get().equals(currentTypeId);
	}

	private boolean isBatchable(WindProcessingRecipe recipe) {
		if (!recipe.getFluidResults().isEmpty()) return false;
		if (!recipe.getFluidInputs().isEmpty()) return false;
		for (WindProcessingRecipe.Input input : recipe.getInputs())
			if (input.consumeChance() < 1.0f) return false;
		for (WindProcessingRecipe.Result result : recipe.getResults())
			if (result.chance() < 1.0f) return false;
		return true;
	}

	private boolean hasOutputRoom(WindProcessingRecipe recipe, int batch) {
		List<ItemStack> all = new ArrayList<>();
		for (WindProcessingRecipe.Result r : recipe.getResults()) {
			ItemStack s = r.item().copy();
			s.setCount(s.getCount() * batch);
			all.add(s);
		}
		if (!insertResults(all, true))
			return false;
		for (WindProcessingRecipe.FluidResult fr : recipe.getFluidResults())
			if (findOutputTankFor(fr.fluid()) == -1)
				return false;
		return true;
	}

	private int computeBatchCount(WindProcessingRecipe recipe, WindProcessingRecipe.Assignment assignment) {
		if (!isBatchable(recipe))
			return 1;
		int maxBatch = Integer.MAX_VALUE;
		List<WindProcessingRecipe.Input> inputsList = recipe.getInputs();
		for (int i = 0; i < inputsList.size(); i++) {
			int available = items.get(assignment.itemSlots().get(i)).getCount();
			maxBatch = Math.min(maxBatch, available / inputsList.get(i).count());
		}
		if (maxBatch == Integer.MAX_VALUE)
			return 1;
		maxBatch = Math.max(1, Math.min(maxBatch, 64));
		while (maxBatch > 1 && !hasOutputRoom(recipe, maxBatch))
			maxBatch--;
		return maxBatch;
	}

	private WindProcessingRecipe.WindProcessingInput buildInput() {
		List<ItemStack> itemsCopy = new ArrayList<>(items.subList(0, INPUT_SLOTS_COUNT));
		List<FluidStack> fluidsCopy = new ArrayList<>();
		for (FluidTank t : inputTanks) fluidsCopy.add(t.getFluid());
		return new WindProcessingRecipe.WindProcessingInput(itemsCopy, fluidsCopy);
	}

	private int calculateProcessingTime(WindProcessingRecipe recipe, double speed, int batchCount) {
		double base = recipe.getProcessingTime() / speedMultiplier(speed);
		double batchMultiplier = 1.0 + 0.05 * Math.max(0, batchCount - 1);
		return (int) Math.max(1, base * batchMultiplier);
	}

	private boolean selectCustomRecipe(double speed) {
		WindProcessingRecipe.WindProcessingInput currentInput = buildInput();
		for (RecipeHolder<WindProcessingRecipe> holder : level.getRecipeManager().getAllRecipesFor(WindProcessingRecipes.WIND_PROCESSING)) {
			WindProcessingRecipe recipe = holder.value();
			if (!matchesWindType(recipe, windTypeId))
				continue;
			Optional<WindProcessingRecipe.Assignment> assignment = recipe.resolveAssignment(currentInput);
			if (assignment.isEmpty())
				continue;
			if (!matchesFilter(recipe))
				continue;
			if (!hasOutputRoom(recipe, 1))
				continue;
			activeRecipe = recipe;
			activeItemSlots = assignment.get().itemSlots();
			activeFluidTanks = assignment.get().fluidTanks();
			activeBatchCount = computeBatchCount(recipe, assignment.get());
			processingTicksRemaining = calculateProcessingTime(recipe, speed, activeBatchCount);
			return true;
		}
		return false;
	}

	private void applyRecipe(WindProcessingRecipe recipe, List<Integer> itemSlots, List<Integer> fluidTanks, int batchCount) {
		List<WindProcessingRecipe.Input> inputsList = recipe.getInputs();
		for (int i = 0; i < inputsList.size(); i++) {
			WindProcessingRecipe.Input req = inputsList.get(i);
			int slot = itemSlots.get(i);
			if (level.random.nextFloat() < req.consumeChance()) {
				items.get(slot).shrink(req.count() * batchCount);
				if (items.get(slot).isEmpty())
					items.set(slot, ItemStack.EMPTY);
			}
		}

		List<WindProcessingRecipe.FluidInput> fluidInputsList = recipe.getFluidInputs();
		for (int i = 0; i < fluidInputsList.size(); i++) {
			WindProcessingRecipe.FluidInput req = fluidInputsList.get(i);
			int tank = fluidTanks.get(i);
			if (level.random.nextFloat() < req.consumeChance())
				inputTanks[tank].drain(req.amount() * batchCount, IFluidHandler.FluidAction.EXECUTE);
		}

		List<ItemStack> rolled = new ArrayList<>();
		for (WindProcessingRecipe.Result result : recipe.getResults()) {
			if (level.random.nextFloat() >= result.chance())
				continue;
			ItemStack output = result.item().copy();
			output.setCount(output.getCount() * batchCount);
			rolled.add(output);
		}
		insertResults(rolled, false);

		for (WindProcessingRecipe.FluidResult fluidResult : recipe.getFluidResults()) {
			if (level.random.nextFloat() >= fluidResult.chance())
				continue;
			int tank = findOutputTankFor(fluidResult.fluid());
			if (tank == -1) continue;
			outputTanks[tank].fill(fluidResult.fluid().copy(), IFluidHandler.FluidAction.EXECUTE);
		}
		setChanged();
	}

	// ---- Originální fan recepty ----

	private List<ItemStack> safeProcess(FanProcessingType type, ItemStack stack) {
		try {
			return type.process(stack, level);
		} catch (Exception e) {
			return null;
		}
	}

	private int calculateFanTime(FanProcessingBridge.Settings cfg, double speed, int batchCount) {
		double base = cfg.baseFanTicks / cfg.speedFactor / speedMultiplier(speed);
		double batchMultiplier = 1.0 + 0.05 * Math.max(0, batchCount - 1);
		return (int) Math.max(1, base * batchMultiplier);
	}

	private boolean selectFanProcessing(double speed) {
		FanProcessingBridge.Settings cfg = FanProcessingBridge.get();
		if (!cfg.enabled || windFanType == null || windTypeId == null)
			return false;
		if (FanProcessingBridge.isWindTypeDisabled(windTypeId))
			return false;

		boolean known = FanRecipeLookup.isKnownWindType(windTypeId);

		for (int i = 0; i < INPUT_SLOTS_COUNT; i++) {
			ItemStack stack = items.get(i);
			if (stack.isEmpty()) continue;
			if (FanProcessingBridge.isInputBlocked(stack)) continue;

			if (known) {

				Optional<FanRecipeLookup.Match> match = FanRecipeLookup.find(level, windTypeId, stack);
				if (match.isEmpty()) continue;
				List<FanRecipeLookup.Output> outputs = match.get().outputs();

				List<ItemStack> possible = new ArrayList<>();
				for (FanRecipeLookup.Output o : outputs) possible.add(o.stack());
				if (!matchesFilterFor(possible, List.of())) continue;

				int n = Math.max(1, Math.min(stack.getCount(), cfg.maxBatch));
				while (true) {
					List<ItemStack> worst = FanRecipeLookup.maxResults(outputs, n);
					if (insertResults(worst, true)) {
						activeFanSlot = i;
						activeFanType = windFanType;
						activeFanItem = stack.copyWithCount(1);
						activeFanOutputs = outputs;
						activeFanCheck = worst;
						activeFanResults = List.of();
						activeBatchCount = n;
						processingTicksRemaining = calculateFanTime(cfg, speed, n);
						return true;
					}
					if (n == 1) break;
					n = Math.max(1, n / 2);
				}
			} else {

				List<ItemStack> preview = safeProcess(windFanType, stack.copyWithCount(1));
				if (preview == null || preview.isEmpty()) continue;
				if (!matchesFilterFor(preview, List.of())) continue;
				if (!insertResults(preview, true)) continue;

				int n = Math.max(1, Math.min(stack.getCount(), cfg.maxBatch));
				while (true) {
					List<ItemStack> results = (n == 1) ? preview : safeProcess(windFanType, stack.copyWithCount(n));
					if (results != null && !results.isEmpty() && insertResults(results, true)) {
						activeFanSlot = i;
						activeFanType = windFanType;
						activeFanItem = stack.copyWithCount(1);
						activeFanOutputs = null;
						activeFanCheck = results;
						activeFanResults = results;
						activeBatchCount = n;
						processingTicksRemaining = calculateFanTime(cfg, speed, n);
						return true;
					}
					if (n == 1) break;
					n = Math.max(1, n / 2);
				}
			}
		}
		return false;
	}

	private void applyFanProcessing() {
		ItemStack stack = items.get(activeFanSlot);
		stack.shrink(activeBatchCount);
		if (stack.isEmpty())
			items.set(activeFanSlot, ItemStack.EMPTY);

		List<ItemStack> produced = activeFanOutputs != null
			? FanRecipeLookup.roll(activeFanOutputs, activeBatchCount, level.random)
			: activeFanResults;
		insertResults(produced, false);
		setChanged();
	}
	// ---- partikly -------

	/** Jak často se částice spawnují (v ticích, 1 = každý tick). */
	private static final int PARTICLE_INTERVAL = 2;
	/** Kolik částic najednou. */
	private static final int PARTICLE_COUNT = 4;
	/** Velikost částice. */
	private static final float PARTICLE_SIZE = 0.65f;
	/** Odstup od okraje bloku v blocích. 1 / 16 = 1 pixel. Pokud nějaká částice přesto vykoukne ven, dej 2 / 16. */
	private static final double PARTICLE_MARGIN = 2 / 16.0;



	private void spawnWindParticles() {
		if (level == null || !level.isClientSide)
			return;
		int wind = getBlockState().getValue(WindChamberBlock.WIND_VARIATION);
		if (wind == WIND_NONE)
			return;
		if (level.getGameTime() % PARTICLE_INTERVAL != 0)
			return;

		Vector3f color;
		switch (wind) {
			case WIND_HAUNTING -> color = new Vector3f(0.35f, 0.85f, 1.0f);
			case WIND_SPLASHING -> color = new Vector3f(0.35f, 0.55f, 1.0f);
			case WIND_BLASTING -> color = new Vector3f(1.0f, 0.55f, 0.15f);
			case WIND_SMOKING -> color = new Vector3f(0.6f, 0.55f, 0.5f);
			default -> color = new Vector3f(0.92f, 0.92f, 0.96f);
		}
		ParticleOptions particle = new DustParticleOptions(color, PARTICLE_SIZE);

		double range = 1.0 - 2 * PARTICLE_MARGIN;
		for (int i = 0; i < PARTICLE_COUNT; i++) {
			double x = worldPosition.getX() + PARTICLE_MARGIN + level.random.nextDouble() * range;
			double y = worldPosition.getY() + PARTICLE_MARGIN + level.random.nextDouble() * range;
			double z = worldPosition.getZ() + PARTICLE_MARGIN + level.random.nextDouble() * range;
			level.addParticle(particle, x, y, z, 0.0, 0.0, 0.0);
		}
	}
	// ---- Hlavní tick ----

	private boolean activeStillValid() {
		if (activeRecipe != null) {
			if (!matchesWindType(activeRecipe, windTypeId)) return false;
			List<WindProcessingRecipe.Input> inputsList = activeRecipe.getInputs();
			for (int i = 0; i < activeItemSlots.size(); i++) {
				ItemStack s = items.get(activeItemSlots.get(i));
				WindProcessingRecipe.Input req = inputsList.get(i);
				if (s.isEmpty() || !req.ingredient().test(s) || s.getCount() < req.count() * activeBatchCount)
					return false;
			}
			for (int tank : activeFluidTanks)
				if (inputTanks[tank].getFluid().isEmpty()) return false;
			return true;
		}
		if (activeFanSlot != -1) {
			if (windFanType != activeFanType) return false;
			ItemStack s = items.get(activeFanSlot);
			return !s.isEmpty() && ItemStack.isSameItemSameComponents(s, activeFanItem) && s.getCount() >= activeBatchCount;
		}
		return true;
	}

		@Override
	public void tick() {
		super.tick();
		spawnWindParticles();
		spawnWindParticles();
		if (level == null || level.isClientSide)
			return;

		debugCounter++;

		if (windCheckCooldown-- <= 0) {
			windCheckCooldown = 5;
			refreshWind();
		}

		double speed = Math.abs(getSpeed());
		if (speed < MIN_SPEED) {
			dbg("malé RPM: " + speed + " (minimum " + MIN_SPEED + ")");
			resetProcessing();
			return;
		}

		if (!windPresent) {
			dbg("nefouká větrák ze strany " + getWindSide() + " (RPM " + speed + " je OK)");
			resetProcessing();
			return;
		}

		if ((activeRecipe != null || activeFanSlot != -1) && !activeStillValid())
			resetProcessing();

		if (activeRecipe == null && activeFanSlot == -1) {
			if (selectCooldown-- > 0)
				return;
			selectCooldown = 5;
			if (!selectCustomRecipe(speed) && !selectFanProcessing(speed)) {
				dbg("žádný recept nesedí (vítr: " + (windTypeId == null ? "bez katalyzátoru" : windTypeId) + ") nebo je plný výstup");
				return;
			}
		}

		if (activeRecipe != null) {
			if (!hasOutputRoom(activeRecipe, activeBatchCount)) {
				dbg("plný výstup, čekám");
				return;
			}
		} else if (!insertResults(activeFanCheck, true)) {
			dbg("plný výstup, čekám");
			return;
		}

		processingTicksRemaining--;
		playCraftingSound(speed);
		if (processingTicksRemaining <= 0) {
			if (activeRecipe != null)
				applyRecipe(activeRecipe, activeItemSlots, activeFluidTanks, activeBatchCount);
			else
				applyFanProcessing();
			resetProcessing();
		}
	}

	private void resetProcessing() {
		activeRecipe = null;
		activeItemSlots = null;
		activeFluidTanks = null;
		activeBatchCount = 1;
		activeFanSlot = -1;
		activeFanType = null;
		activeFanItem = ItemStack.EMPTY;
		activeFanOutputs = null;
		activeFanCheck = List.of();
		activeFanResults = List.of();
		processingTicksRemaining = -1;
	}

	public List<ItemStack> getAllStacksSnapshot() {
		List<ItemStack> copy = new ArrayList<>();
		for (ItemStack s : items) copy.add(s.copy());
		return copy;
	}
}