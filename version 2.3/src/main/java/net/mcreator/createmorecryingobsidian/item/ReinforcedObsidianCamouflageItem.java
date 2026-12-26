package net.mcreator.createmorecryingobsidian.item;

import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.InteractionResult;

import net.mcreator.createmorecryingobsidian.procedures.ReinforcedObsidianCamouflageRightclickedOnBlockProcedure;

public class ReinforcedObsidianCamouflageItem extends Item {
	public ReinforcedObsidianCamouflageItem() {
		super(new Item.Properties());
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		super.useOn(context);
		ReinforcedObsidianCamouflageRightclickedOnBlockProcedure.execute(context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getPlayer());
		return InteractionResult.SUCCESS;
	}
}