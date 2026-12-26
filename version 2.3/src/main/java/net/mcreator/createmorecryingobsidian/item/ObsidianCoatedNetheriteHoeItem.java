package net.mcreator.createmorecryingobsidian.item;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.procedures.ObsidianCoatedNetheriteHoeToolInHandTickProcedure;
import net.mcreator.createmorecryingobsidian.procedures.ObsidianCoatedNetheriteHoeRightclickedOnBlockProcedure;
import net.mcreator.createmorecryingobsidian.procedures.ObsidianCoatedNetheriteHoeBlockDestroyedWithToolProcedure;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems;

public class ObsidianCoatedNetheriteHoeItem extends HoeItem {
	private static final Tier TOOL_TIER = new Tier() {
		@Override
		public int getUses() {
			return 2532;
		}

		@Override
		public float getSpeed() {
			return 9.5f;
		}

		@Override
		public float getAttackDamageBonus() {
			return 0;
		}

		@Override
		public TagKey<Block> getIncorrectBlocksForDrops() {
			return BlockTags.INCORRECT_FOR_NETHERITE_TOOL;
		}

		@Override
		public int getEnchantmentValue() {
			return 15;
		}

		@Override
		public Ingredient getRepairIngredient() {
			return Ingredient.of(new ItemStack(CreateMoreCryingObsidianModItems.OBSIDIAN_COATED_NETHERITE.get()));
		}
	};

	public ObsidianCoatedNetheriteHoeItem() {
		super(TOOL_TIER, new Item.Properties().attributes(DiggerItem.createAttributes(TOOL_TIER, 0f, 0.5f)).rarity(Rarity.UNCOMMON).fireResistant());
	}

	@Override
	public boolean mineBlock(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
		boolean retval = super.mineBlock(itemstack, world, blockstate, pos, entity);
		ObsidianCoatedNetheriteHoeBlockDestroyedWithToolProcedure.execute(world, entity, itemstack);
		return retval;
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		super.useOn(context);
		ObsidianCoatedNetheriteHoeRightclickedOnBlockProcedure.execute(context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getPlayer(), context.getItemInHand());
		return InteractionResult.SUCCESS;
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		if (selected)
			ObsidianCoatedNetheriteHoeToolInHandTickProcedure.execute(entity, itemstack);
	}
}