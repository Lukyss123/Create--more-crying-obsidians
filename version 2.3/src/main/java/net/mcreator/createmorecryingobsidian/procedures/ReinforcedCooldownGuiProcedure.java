package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.Entity;

public class ReinforcedCooldownGuiProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String barva = "";
		barva = ReinforcedCalculatorWhileThisGUIIsOpenTickProcedure.execute(entity);
		if (("Light Blue").equals(barva)) {
			return "1 min.";
		} else if (("colorful").equals(barva)) {
			return "20 min.";
		} else if (("Crying").equals(barva)) {
			return "3 sec.";
		} else if (("Obsidian").equals(barva)) {
			return "2 min.";
		} else if (("Red").equals(barva)) {
			return "45 sec.";
		} else if (("Pink").equals(barva)) {
			return "15 sec.";
		} else if (("Magenta").equals(barva) || ("Green").equals(barva)) {
			return "30 sec.";
		} else if (("Brown").equals(barva) || ("Yellow").equals(barva) || ("Lime").equals(barva)) {
			return "no cooldown";
		} else if (("White").equals(barva) || ("Light Grey").equals(barva) || ("Grey").equals(barva) || ("Orange").equals(barva) || ("Blue").equals(barva) || ("Cyan").equals(barva)) {
			return "5 sec.";
		}
		return "Invalid Color";
	}
}