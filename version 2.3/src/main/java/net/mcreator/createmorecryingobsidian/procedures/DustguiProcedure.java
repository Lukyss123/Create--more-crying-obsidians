package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

public class DustguiProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getPersistentData().getDouble("dustgui") == 0) {
			return true;
		}
		return false;
	}
}