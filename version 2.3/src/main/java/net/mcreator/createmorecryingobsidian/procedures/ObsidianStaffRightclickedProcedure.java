package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

public class ObsidianStaffRightclickedProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		double fromZ = 0;
		double fromX = 0;
		double fromY = 0;
		double i = 0;
		double j = 0;
		double sx = 0;
		double sy = 0;
		double sz = 0;
		double yaw = 0;
		String tag = "";
		boolean found = false;
		boolean isNegative = false;
		if (entity.getYRot() < 0) {
			yaw = Math.abs(entity.getYRot());
			isNegative = true;
		} else {
			isNegative = false;
			yaw = entity.getYRot();
		}
		if (yaw % 360 >= 0 && yaw % 360 < 22.5) {
			return "south";
		} else if (yaw % 360 >= 22.5 && yaw % 360 < 67.5) {
			if (isNegative == false) {
				return "southwest";
			} else {
				return "southeast";
			}
		} else if (yaw % 360 >= 67.5 && yaw % 360 < 112.5) {
			if (isNegative == false) {
				return "west";
			} else {
				return "east";
			}
		} else if (yaw % 360 >= 112.5 && yaw % 360 <= 157.5) {
			if (isNegative == false) {
				return "northwest";
			} else {
				return "northeast";
			}
		} else if (yaw % 360 >= 157.5 && yaw % 360 < 202.5) {
			return "north";
		} else if (yaw % 360 >= 202.5 && yaw % 360 < 247.5) {
			if (isNegative == false) {
				return "northeast";
			} else {
				return "northwest";
			}
		} else if (yaw % 360 >= 247.5 && yaw % 360 < 292.5) {
			if (isNegative == false) {
				return "east";
			} else {
				return "west";
			}
		} else if (yaw % 360 >= 292.5 && yaw % 360 < 337.5) {
			if (isNegative == false) {
				return "southeast";
			} else {
				return "southwest";
			}
		} else if (yaw % 360 >= 337.5 && yaw % 360 <= 360) {
			return "south";
		}
		return "null";
	}
}