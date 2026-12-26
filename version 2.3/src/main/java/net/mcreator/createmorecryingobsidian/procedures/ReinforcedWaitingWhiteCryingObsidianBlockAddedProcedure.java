package net.mcreator.createmorecryingobsidian.procedures;

import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.common.extensions.ILevelExtension;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;

public class ReinforcedWaitingWhiteCryingObsidianBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double baseRate = 0;
		double rateWithAmplifier = 0;
		insertInBlockInventory(world, BlockPos.containing(x, y, z), 0, 1, new ItemStack(Items.GOLDEN_CARROT), false);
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