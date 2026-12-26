package net.mcreator.createmorecryingobsidian.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.createmorecryingobsidian.procedures.Soups_BuffProcedure;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems;

public class BucketOfMushroomStew12Item extends Item {
	public BucketOfMushroomStew12Item() {
		super(new Item.Properties().stacksTo(1).food((new FoodProperties.Builder()).nutrition(6).saturationModifier(7.2f).build()));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = new ItemStack(CreateMoreCryingObsidianModItems.BUCKET_OF_MUSHROOM_STEW_14.get());
		super.finishUsingItem(itemstack, world, entity);
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		Soups_BuffProcedure.execute(entity);
		if (itemstack.isEmpty()) {
			return retval;
		} else {
			if (entity instanceof Player player && !player.getAbilities().instabuild) {
				if (!player.getInventory().add(retval))
					player.drop(retval, false);
			}
			return itemstack;
		}
	}
}