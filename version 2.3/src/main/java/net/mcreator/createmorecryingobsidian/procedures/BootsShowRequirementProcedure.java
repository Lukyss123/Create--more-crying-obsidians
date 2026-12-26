package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;

public class BootsShowRequirementProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Boots_gui == true) {
			return true;
		}
		return false;
	}
}