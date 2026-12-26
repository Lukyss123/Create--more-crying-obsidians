package net.mcreator.createmorecryingobsidian.block.entity;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;

public class ReinforcedActivatedBrownCryingObsidianBlockEntity extends CamoKineticBlockEntity implements WorldlyContainer {

	public ReinforcedActivatedBrownCryingObsidianBlockEntity(BlockPos pos, BlockState state) {
		super(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN.get(), pos, state);
	}

	
	@Override
	public int[] getSlotsForFace(Direction side) {
		return new int[0];
	}

	@Override
	public boolean canPlaceItemThroughFace(int index, ItemStack itemStack, Direction direction) {
		return false;
	}

	@Override
	public boolean canTakeItemThroughFace(int index, ItemStack itemStack, Direction direction) {
		return false;
	}

	@Override
	public int getContainerSize() {
		return 0;
	}

	@Override
	public boolean isEmpty() {
		return true;
	}

	@Override
	public ItemStack getItem(int slot) {
		return ItemStack.EMPTY;
	}

	@Override
	public ItemStack removeItem(int slot, int amount) {
		return ItemStack.EMPTY;
	}

	@Override
	public ItemStack removeItemNoUpdate(int slot) {
		return ItemStack.EMPTY;
	}

	@Override
	public void setItem(int slot, ItemStack stack) {
	}

	@Override
	public boolean stillValid(Player player) {
		return false;
	}

	@Override
	public void clearContent() {
	}
	@Override
public boolean addToGoggleTooltip(java.util.List<net.minecraft.network.chat.Component> tooltip, boolean isPlayerSneaking) {
	super.addToGoggleTooltip(tooltip, isPlayerSneaking);

	double minSpeed = 128;
	double speed = Math.abs(getSpeed());
	double time = (Math.round((300 + ( speed - 128) * 2) / 20));

	if (speed > 0 && speed < minSpeed) {
		tooltip.add(net.minecraft.network.chat.Component.literal(""));

		tooltip.add(net.minecraft.network.chat.Component.literal("    Speed Requirement:")
			.withStyle(net.minecraft.ChatFormatting.GOLD));

		tooltip.add(net.minecraft.network.chat.Component.literal("    It appears that this Reinforced Brown ")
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
	tooltip.add(net.minecraft.network.chat.Component.literal("    Cooldown: ")
		.withStyle(net.minecraft.ChatFormatting.GRAY)
		.append(net.minecraft.network.chat.Component.literal("100% [Ready]")
			.withStyle(net.minecraft.ChatFormatting.WHITE)));
			
		tooltip.add(net.minecraft.network.chat.Component.literal("    Active Duration: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("Infinite")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				
	tooltip.add(net.minecraft.network.chat.Component.literal("    Charges: ")
		.withStyle(net.minecraft.ChatFormatting.GRAY)
		.append(net.minecraft.network.chat.Component.literal("Infinite")
			.withStyle(net.minecraft.ChatFormatting.WHITE)));

		tooltip.add(net.minecraft.network.chat.Component.literal("    Effect: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("Wither")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("Wither")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				if (speed >= 128) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Range: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("3x3")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				}else {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Range: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("0x0")
				.withStyle(net.minecraft.ChatFormatting.GRAY)));
				}
		if (speed >= 256) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Tertiary ability: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("Deals 5 damage to ")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
			tooltip.add(net.minecraft.network.chat.Component.literal("    the entity that activated it and 3 damage ")
			.withStyle(net.minecraft.ChatFormatting.WHITE));
			tooltip.add(net.minecraft.network.chat.Component.literal("    to all entities in a 3x3 area. ")
			.withStyle(net.minecraft.ChatFormatting.WHITE));
			tooltip.add(net.minecraft.network.chat.Component.literal("    (Every 30 activations) ")
			.withStyle(net.minecraft.ChatFormatting.WHITE));
		}
		if (speed >= 256) {
		tooltip.add(net.minecraft.network.chat.Component.literal("    Effect Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("3")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
		}else if (speed >= 128) {
		tooltip.add(net.minecraft.network.chat.Component.literal("    Effect Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("2")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				} else {
		tooltip.add(net.minecraft.network.chat.Component.literal("    Effect Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("0")
				.withStyle(net.minecraft.ChatFormatting.GRAY)));
				}
		if (speed >= 128) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("1")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
		} else {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Secondary Effect Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("0")
				.withStyle(net.minecraft.ChatFormatting.GRAY)));
		}
		if (speed >= 256) {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Effect Duration: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("45 sec.")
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
			.append(net.minecraft.network.chat.Component.literal("22.5 sec.")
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
	return true;
	}
}