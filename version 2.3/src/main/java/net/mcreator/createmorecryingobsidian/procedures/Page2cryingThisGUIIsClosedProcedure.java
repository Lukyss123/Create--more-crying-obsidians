package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

public class Page2cryingThisGUIIsClosedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.getPersistentData().putDouble("timercryingallgui", 0);
		entity.getPersistentData().putDouble("cryingallgui", 0);
	}
}