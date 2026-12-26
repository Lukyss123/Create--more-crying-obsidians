/*
*	MCreator note: This file will be REGENERATED on each build.
*/
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.npc.VillagerProfession;

@EventBusSubscriber
public class CreateMoreCryingObsidianModTrades {
	@SubscribeEvent
	public static void registerTrades(VillagerTradesEvent event) {
		if (event.getType() == VillagerProfession.CLERIC) {
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 6), new ItemStack(CreateMoreCryingObsidianModItems.OBSIDIAN_ACTIVATOR.get()), 10, 20, 0.1f));
		}
	}
}