package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

public class WhatDoYouMeanBottomRightSlotOfInventoryGuipage3WhileThisGUIIsOpenTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getPersistentData().getDouble("whatinv") != 19) {
			entity.getPersistentData().putDouble("whatinv", (entity.getPersistentData().getDouble("whatinv") + 1));
		} else {
			entity.getPersistentData().putDouble("whatinv", 0);
		}
	}
}