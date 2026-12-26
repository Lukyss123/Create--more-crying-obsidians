package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;

public class BootsShowRequirementNotProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Boots_gui == false) {
			return true;
		}
		return false;
	}
}