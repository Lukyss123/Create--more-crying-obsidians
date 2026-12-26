package net.mcreator.createmorecryingobsidian.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class FlyingEssenceItem extends Item {
	public FlyingEssenceItem() {
		super(new Item.Properties().stacksTo(16).fireResistant().rarity(Rarity.EPIC));
	}
}