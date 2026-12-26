package net.mcreator.createmorecryingobsidian;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;

import net.mcreator.createmorecryingobsidian.item.ObsidianBootsItem;
import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;

public class ObsidianDivingHandler {

    public static boolean hasObsidianBoots(Player player) {
        return player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof ObsidianBootsItem;
    }

    // Boty fungují jako diving boots, jen když Walkers_toggle == 2
    public static boolean isDivingMode(Player player) {
        return hasObsidianBoots(player)
                && player.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Walkers_toggle == 1;
    }
}