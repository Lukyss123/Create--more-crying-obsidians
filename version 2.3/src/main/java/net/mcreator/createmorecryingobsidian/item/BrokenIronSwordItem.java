package net.mcreator.createmorecryingobsidian.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.createmorecryingobsidian.procedures.BrokenIronSwordLivingEntityIsHitWithItemProcedure;

public class BrokenIronSwordItem extends Item {
	public BrokenIronSwordItem() {
		super(new Item.Properties().stacksTo(16));
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		BrokenIronSwordLivingEntityIsHitWithItemProcedure.execute(entity.level(), entity, sourceentity, itemstack);
		return retval;
	}
}