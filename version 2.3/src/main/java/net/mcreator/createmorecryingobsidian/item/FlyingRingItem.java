package net.mcreator.createmorecryingobsidian.item;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.createmorecryingobsidian.procedures.FlyingRingToolInHandTickProcedure;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems;
import net.mcreator.createmorecryingobsidian.configuration.CreateMoreCryingObsidiansFlyingConfiguration;


import java.util.List;

public class FlyingRingItem extends Item {
	public FlyingRingItem() {
		super(new Item.Properties().durability(1440).fireResistant());
	}

	@Override
	public boolean isValidRepairItem(ItemStack itemstack, ItemStack repairitem) {
		return Ingredient.of(new ItemStack(CreateMoreCryingObsidianModItems.FLYING_ESSENCE.get())).test(repairitem);
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, list, flag);
		list.add(Component.translatable("item.create_more_crying_obsidian.flying_ring.description_0"));
		if (!(CreateMoreCryingObsidiansFlyingConfiguration.ALLOW_FLYING_RING.get())) {
		list.add(Component.translatable("item.create_more_crying_obsidian.flying_ring.description_1"));
		}
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		FlyingRingToolInHandTickProcedure.execute(world, entity, itemstack);
	}
}
