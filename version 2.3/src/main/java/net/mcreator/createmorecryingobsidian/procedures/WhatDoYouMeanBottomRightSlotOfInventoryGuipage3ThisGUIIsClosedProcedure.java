package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

public class WhatDoYouMeanBottomRightSlotOfInventoryGuipage3ThisGUIIsClosedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.getPersistentData().putDouble("whatinv", 0);
	}
}