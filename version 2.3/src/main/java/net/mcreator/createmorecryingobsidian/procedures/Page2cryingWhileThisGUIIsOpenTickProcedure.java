package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

public class Page2cryingWhileThisGUIIsOpenTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getPersistentData().getDouble("timercryingallgui") != 20) {
			entity.getPersistentData().putDouble("timercryingallgui", (entity.getPersistentData().getDouble("timercryingallgui") + 1));
		} else if (entity.getPersistentData().getDouble("timercryingallgui") == 20) {
			entity.getPersistentData().putDouble("timercryingallgui", 1);
			if (entity.getPersistentData().getDouble("cryingallgui") != 14) {
				entity.getPersistentData().putDouble("cryingallgui", (entity.getPersistentData().getDouble("cryingallgui") + 1));
			} else if (entity.getPersistentData().getDouble("cryingallgui") == 14) {
				entity.getPersistentData().putDouble("cryingallgui", 0);
			}
		}
	}
}