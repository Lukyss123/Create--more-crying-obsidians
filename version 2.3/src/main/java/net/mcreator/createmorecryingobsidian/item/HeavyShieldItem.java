package net.mcreator.createmorecryingobsidian.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;

import net.mcreator.createmorecryingobsidian.procedures.HeavyShieldRightclickedProcedure;
import net.mcreator.createmorecryingobsidian.procedures.HeavyShieldItemInHandTickProcedure;

public class HeavyShieldItem extends ShieldItem {
	public HeavyShieldItem() {
		super(new Item.Properties().durability(512));
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
		InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);
		HeavyShieldRightclickedProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, ar.getObject());
		return ar;
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		HeavyShieldItemInHandTickProcedure.execute(entity);
	}
}