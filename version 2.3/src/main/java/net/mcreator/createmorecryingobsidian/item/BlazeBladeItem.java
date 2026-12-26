package net.mcreator.createmorecryingobsidian.item;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.core.Holder;


import net.mcreator.createmorecryingobsidian.procedures.BlazeBladeToolInHandTickProcedure;

public class BlazeBladeItem extends SwordItem {
	private static final Tier TOOL_TIER = new Tier() {
		@Override
		public int getUses() {
			return 250;
		}

		@Override
		public float getSpeed() {
			return 6f;
		}

		@Override
		public float getAttackDamageBonus() {
			return 0;
		}

		@Override
		public TagKey<Block> getIncorrectBlocksForDrops() {
			return BlockTags.INCORRECT_FOR_IRON_TOOL;
		}

		@Override
		public int getEnchantmentValue() {
			return 18;
		}

		@Override
		public Ingredient getRepairIngredient() {
			return Ingredient.of(new ItemStack(Items.BLAZE_POWDER));
		}
	};

	public BlazeBladeItem() {
		super(TOOL_TIER, new Item.Properties().attributes(SwordItem.createAttributes(TOOL_TIER, 6.5f, -2.2f)).fireResistant());
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		BlazeBladeToolInHandTickProcedure.execute(world, entity);
	}

	@Override
	public boolean onLeftClickEntity(ItemStack stack, net.minecraft.world.entity.player.Player player, Entity entity) {
		var level = player.level();
		var fireAspectHolder = level.registryAccess()
				.lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT)
				.getOrThrow(net.minecraft.world.item.enchantment.Enchantments.FIRE_ASPECT);
		int enchLevel = stack.getEnchantmentLevel(fireAspectHolder);
		
		long seconds = 4L + 8L * enchLevel;
		int safeSeconds = (int) Math.min(seconds, 1020L);
		
		entity.igniteForSeconds(safeSeconds);
		return super.onLeftClickEntity(stack, player, entity);
	}
}