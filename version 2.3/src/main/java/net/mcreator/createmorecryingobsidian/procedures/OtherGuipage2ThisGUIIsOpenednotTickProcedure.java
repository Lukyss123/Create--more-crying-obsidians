package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

public class OtherGuipage2ThisGUIIsOpenednotTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.getPersistentData().putDouble("dustgui", 0);
		entity.getPersistentData().putDouble("potiongui", 0);
		entity.getPersistentData().putDouble("timergui1", 0);
	}
}