package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

public class OtherGuipage2ThisGUIIsOpenedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getPersistentData().getDouble("timergui1") != 20) {
			entity.getPersistentData().putDouble("timergui1", (entity.getPersistentData().getDouble("timergui1") + 1));
		} else if (entity.getPersistentData().getDouble("timergui1") == 20) {
			if (entity.getPersistentData().getDouble("dustgui") == 0) {
				entity.getPersistentData().putDouble("dustgui", 1);
			} else if (entity.getPersistentData().getDouble("dustgui") == 1) {
				entity.getPersistentData().putDouble("dustgui", 0);
			}
			if (entity.getPersistentData().getDouble("potiongui") != 0 && entity.getPersistentData().getDouble("potiongui") != 1) {
				entity.getPersistentData().putDouble("potiongui", 0);
			} else if (entity.getPersistentData().getDouble("potiongui") != 1 && entity.getPersistentData().getDouble("potiongui") != 2) {
				entity.getPersistentData().putDouble("potiongui", 1);
			} else if (entity.getPersistentData().getDouble("potiongui") != 0 && entity.getPersistentData().getDouble("potiongui") != 2) {
				entity.getPersistentData().putDouble("potiongui", 2);
			}
			entity.getPersistentData().putDouble("timergui1", 1);
		}
	}
}