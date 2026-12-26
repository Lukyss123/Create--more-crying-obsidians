package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

public class PotionGui1Procedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getPersistentData().getDouble("potiongui") == 0) {
			return true;
		}
		return false;
	}
}