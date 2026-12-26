package net.mcreator.createmorecryingobsidian.item;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.network.chat.Component;

import net.mcreator.createmorecryingobsidian.procedures.BrokenIronSwordLivingEntityIsHitWithItemProcedure;

import java.util.List;

public class BrokenIronSwordItem extends Item {
	public BrokenIronSwordItem() {
		super(new Item.Properties().stacksTo(16));
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, list, flag);
		list.add(Component.translatable("item.create_more_crying_obsidian.broken_iron_sword.description_0"));
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		BrokenIronSwordLivingEntityIsHitWithItemProcedure.execute(entity.level(), entity, sourceentity, itemstack);
		return retval;
	}
}