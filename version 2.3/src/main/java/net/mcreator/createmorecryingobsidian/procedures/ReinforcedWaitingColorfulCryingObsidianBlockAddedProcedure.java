package net.mcreator.createmorecryingobsidian.procedures;

import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.common.extensions.ILevelExtension;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems;

public class ReinforcedWaitingColorfulCryingObsidianBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		insertInBlockInventory(world, BlockPos.containing(x, y, z), 0, 1, new ItemStack(CreateMoreCryingObsidianModItems.FLYING_ESSENCE.get()), false);
	}

	private static int insertInBlockInventory(LevelAccessor world, BlockPos pos, int slotId, int amount, ItemStack itemstack, boolean simulate) {
		if (world instanceof ILevelExtension ext) {
			IItemHandler itemHandler = ext.getCapability(Capabilities.ItemHandler.BLOCK, pos, null);
			if (itemHandler != null && slotId >= 0 && slotId < itemHandler.getSlots()) {
				ItemStack inserted = itemstack.copy();
				inserted.setCount(amount);
				return itemHandler.insertItem(slotId, inserted, simulate).getCount();
			}
		}
		return itemstack.getCount();
	}
}