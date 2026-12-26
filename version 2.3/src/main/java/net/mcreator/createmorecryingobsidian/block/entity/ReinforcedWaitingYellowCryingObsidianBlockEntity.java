package net.mcreator.createmorecryingobsidian.block.entity;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;

public class ReinforcedWaitingYellowCryingObsidianBlockEntity extends CamoKineticBlockEntity implements WorldlyContainer {

	private static final int CONTAINER_SIZE = 1;
	private static final int MAX_STACK_SIZE = 2;

	public ReinforcedWaitingYellowCryingObsidianBlockEntity(BlockPos pos, BlockState state) {
		super(CreateMoreCryingObsidianModBlockEntities.REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN.get(), pos, state);
	}

	private NonNullList<ItemStack> getItems() {
		NonNullList<ItemStack> items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);
		if (level != null)
			ContainerHelper.loadAllItems(getPersistentData(), items, level.registryAccess());
		return items;
	}

	private void setItems(NonNullList<ItemStack> items) {
		if (level != null)
			ContainerHelper.saveAllItems(getPersistentData(), items, level.registryAccess());
		setChanged();
	}

	@Override
	public int getMaxStackSize() {
		return MAX_STACK_SIZE;
	}

	// ---- Hopper: jen dovnitř ----

	@Override
	public int[] getSlotsForFace(Direction side) {
		return new int[] { 0 };
	}

	@Override
	public boolean canPlaceItemThroughFace(int index, ItemStack stack, Direction direction) {
		return true;
	}

	@Override
	public boolean canTakeItemThroughFace(int index, ItemStack itemstack, Direction direction) {
		return false;
	}

	// ---- Container ----

	@Override
	public int getContainerSize() {
		return CONTAINER_SIZE;
	}

	@Override
	public boolean isEmpty() {
		return getItems().get(0).isEmpty();
	}

	@Override
	public ItemStack getItem(int slot) {
		return getItems().get(slot);
	}

	@Override
	public ItemStack removeItem(int slot, int amount) {
		NonNullList<ItemStack> items = getItems();
		ItemStack result = ContainerHelper.removeItem(items, slot, amount);
		if (!result.isEmpty())
			setItems(items);
		return result;
	}

	@Override
	public ItemStack removeItemNoUpdate(int slot) {
		NonNullList<ItemStack> items = getItems();
		ItemStack result = ContainerHelper.takeItem(items, slot);
		setItems(items);
		return result;
	}

	@Override
	public void setItem(int slot, ItemStack stack) {
		NonNullList<ItemStack> items = getItems();
		items.set(slot, stack);
		if (stack.getCount() > getMaxStackSize())
			stack.setCount(getMaxStackSize());
		setItems(items);
	}

	@Override
	public boolean stillValid(Player player) {
		if (this.level.getBlockEntity(this.worldPosition) != this)
			return false;
		return player.distanceToSqr(this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.5, this.worldPosition.getZ() + 0.5) <= 64.0;
	}

	@Override
	public void clearContent() {
		setItems(NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY));
	}
	@Override
public boolean addToGoggleTooltip(java.util.List<net.minecraft.network.chat.Component> tooltip, boolean isPlayerSneaking) {
	super.addToGoggleTooltip(tooltip, isPlayerSneaking);

	double minSpeed = 128;
	double speed = Math.abs(getSpeed());
	double time = (Math.round((300 + ( speed - 128) * 5) / 20));

	if (speed > 0 && speed < minSpeed) {
		tooltip.add(net.minecraft.network.chat.Component.literal(""));

		tooltip.add(net.minecraft.network.chat.Component.literal("    Speed Requirement:")
			.withStyle(net.minecraft.ChatFormatting.GOLD));

		tooltip.add(net.minecraft.network.chat.Component.literal("    It appears that this Reinforced Yellow ")
			.withStyle(net.minecraft.ChatFormatting.GRAY));
		tooltip.add(net.minecraft.network.chat.Component.literal("    Crying Obsidian is ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("not ")
			.withStyle(net.minecraft.ChatFormatting.WHITE))
			.append(net.minecraft.network.chat.Component.literal("rotating")
			.withStyle(net.minecraft.ChatFormatting.GRAY)));
			
			tooltip.add(net.minecraft.network.chat.Component.literal("    with ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("enough speed")
				.withStyle(net.minecraft.ChatFormatting.WHITE))
			.append(net.minecraft.network.chat.Component.literal(".")
				.withStyle(net.minecraft.ChatFormatting.GRAY)));
	}

	tooltip.add(net.minecraft.network.chat.Component.literal(""));
	tooltip.add(net.minecraft.network.chat.Component.literal("    Status:")
		.withStyle(net.minecraft.ChatFormatting.GOLD));
			
		tooltip.add(net.minecraft.network.chat.Component.literal("    Active Duration: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("Infinite")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				
	tooltip.add(net.minecraft.network.chat.Component.literal("    Charges: ")
		.withStyle(net.minecraft.ChatFormatting.GRAY)
		.append(net.minecraft.network.chat.Component.literal("NOT CHARGED")
			.withStyle(net.minecraft.ChatFormatting.WHITE)));

		tooltip.add(net.minecraft.network.chat.Component.literal("    Effect: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("Glowing")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("Glowing for all ")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				tooltip.add(net.minecraft.network.chat.Component.literal("    nearby entities of the same type")
			.withStyle(net.minecraft.ChatFormatting.WHITE));
			if (speed >= 256) {
				tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Range: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("41x41")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
			}else if (speed >= 128) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Range: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("11x11")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				}else {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Range: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("0x0")
				.withStyle(net.minecraft.ChatFormatting.GRAY)));
				}
		if (speed >= 256) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Tertiary Effect: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("Blindness ")
			.withStyle(net.minecraft.ChatFormatting.WHITE)));
		}
		if (speed >= 128) {
		tooltip.add(net.minecraft.network.chat.Component.literal("    Effect Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("1")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("1")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
		}else{
			tooltip.add(net.minecraft.network.chat.Component.literal("    Effect Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("0")
				.withStyle(net.minecraft.ChatFormatting.GRAY)));
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("0")
				.withStyle(net.minecraft.ChatFormatting.GRAY)));
		}
		if (speed >= 256) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Tertiary Effect Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("1")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
		}
		if (speed >= 256) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Effect Duration: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("1 min.")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
			}else if (speed >= 128) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Effect Duration: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal(String.valueOf((int) time) + " sec. ")
			.withStyle(net.minecraft.ChatFormatting.WHITE)));
				} else {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Effect Duration: 0 sec.")
			.withStyle(net.minecraft.ChatFormatting.GRAY));
	}
	if (speed >= 256) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Duration: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("30 sec.")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
		} else if (speed >= 128) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Duration: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal(String.valueOf((int) (time / 2)) + " sec. ")
			.withStyle(net.minecraft.ChatFormatting.WHITE)));
		} else {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Duration: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("0 sec.")
				.withStyle(net.minecraft.ChatFormatting.GRAY)));
		}
		if (speed >= 256) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Tertiary Effect Duration: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("30 sec.")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
		}
	return true;
	}
}