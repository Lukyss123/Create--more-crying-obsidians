package net.mcreator.createmorecryingobsidian.block.entity;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;

public class ReinforcedActivatedCryingObsidianBlockEntity extends CamoKineticBlockEntity implements WorldlyContainer {

	public ReinforcedActivatedCryingObsidianBlockEntity(BlockPos pos, BlockState state) {
		super(CreateMoreCryingObsidianModBlockEntities.REINFORCED_ACTIVATED_CRYING_OBSIDIAN.get(), pos, state);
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

	double speed = Math.abs(getSpeed());
	double cooldown = getPersistentData().getDouble("cooldown");
	double time = (Math.round((3600 + ( speed - 128) * 40) / 20));

	tooltip.add(net.minecraft.network.chat.Component.literal(""));
	tooltip.add(net.minecraft.network.chat.Component.literal("    Status:")
		.withStyle(net.minecraft.ChatFormatting.GOLD));
		if (cooldown >= 60){
			tooltip.add(net.minecraft.network.chat.Component.literal("    Cooldown: ")
		.withStyle(net.minecraft.ChatFormatting.GRAY)
		.append(net.minecraft.network.chat.Component.literal("100% [Ready]")
			.withStyle(net.minecraft.ChatFormatting.WHITE)));
		} else if (cooldown < 0){
			tooltip.add(net.minecraft.network.chat.Component.literal("    Cooldown: ")
		.withStyle(net.minecraft.ChatFormatting.GRAY)
		.append(net.minecraft.network.chat.Component.literal("100% [ACTIVE]")
			.withStyle(net.minecraft.ChatFormatting.WHITE)));
		} else {
			tooltip.add(net.minecraft.network.chat.Component.literal("    Cooldown: ")
		.withStyle(net.minecraft.ChatFormatting.GRAY)
		.append(net.minecraft.network.chat.Component.literal(String.valueOf((int) ((cooldown * 100) / 60 ) + "% [Charging]"))
			.withStyle(net.minecraft.ChatFormatting.WHITE)));
		}
	tooltip.add(net.minecraft.network.chat.Component.literal("    Charges: ")
		.withStyle(net.minecraft.ChatFormatting.GRAY)
		.append(net.minecraft.network.chat.Component.literal("Infinite")
			.withStyle(net.minecraft.ChatFormatting.WHITE)));

		tooltip.add(net.minecraft.network.chat.Component.literal("    Ability: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("Launches entity upwards")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
		if (speed >= 256) {
		tooltip.add(net.minecraft.network.chat.Component.literal("    Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal("100 blocks")
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				} else {
		tooltip.add(net.minecraft.network.chat.Component.literal("    Strength: ")
			.withStyle(net.minecraft.ChatFormatting.GRAY)
			.append(net.minecraft.network.chat.Component.literal(String.valueOf((double) (speed / 4 ) + " Blocks"))
				.withStyle(net.minecraft.ChatFormatting.WHITE)));
				}
	return true;
	}
}