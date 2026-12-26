package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMenus;

public class TargetLimitDurationGuiProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String barva = "";
		double speed = 0;
		barva = ReinforcedCalculatorWhileThisGUIIsOpenTickProcedure.execute(entity);
		speed = (entity instanceof Player _entity0 && _entity0.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(2, "ReinforcedRPM", 0.0) : 0.0;
		if (speed == 256) {
			if (("Pink").equals(barva)) {
				return "Active Duration: 1,5 sec.";
			} else if (("Obsidian").equals(barva) || ("Lime").equals(barva)) {
				return "Target Limit: 1";
			} else if (("Yellow").equals(barva) || ("Brown").equals(barva)) {
				return "Active Duration: Infinite";
			} else if (("Red").equals(barva) || ("Light Blue").equals(barva) || ("Magenta").equals(barva)) {
				return "Active Duration: 1 sec.";
			} else if (("White").equals(barva) || ("Grey").equals(barva) || ("Crying").equals(barva) || ("Green").equals(barva)) {
				return "Active Duration: 2 sec.";
			} else if (("Light Grey").equals(barva) || ("Orange").equals(barva) || ("Blue").equals(barva) || ("Cyan").equals(barva)) {
				return "Active Duration: 2,5 sec.";
			} else if (("colorful").equals(barva)) {
				return "Active Duration: 0,5 sec.";
			}
		} else if (speed >= 128) {
			if (("White").equals(barva) || ("Light Grey").equals(barva) || ("Grey").equals(barva) || ("Obsidian").equals(barva) || ("Red").equals(barva) || ("Orange").equals(barva) || ("Lime").equals(barva) || ("Green").equals(barva)
					|| ("Cyan").equals(barva) || ("Light Blue").equals(barva) || ("Blue").equals(barva) || ("Crying").equals(barva) || ("Magenta").equals(barva) || ("Pink").equals(barva) || ("colorful").equals(barva)) {
				return "Target Limit: 1";
			}
			if (("Brown").equals(barva) || ("Yellow").equals(barva)) {
				return "Active Duration: Infinite";
			}
		} else if (("White").equals(barva) || ("Light Grey").equals(barva) || ("Grey").equals(barva) || ("Obsidian").equals(barva) || ("Brown").equals(barva) || ("Red").equals(barva) || ("Orange").equals(barva) || ("Yellow").equals(barva)
				|| ("Lime").equals(barva) || ("Green").equals(barva) || ("Cyan").equals(barva) || ("Light Blue").equals(barva) || ("Blue").equals(barva) || ("Magenta").equals(barva) || ("Pink").equals(barva) || ("colorful").equals(barva)) {
			return "Target Limit: 0";
		} else if (("Crying").equals(barva)) {
			return "Target Limit: 1";
		}
		return "Target Limit: Invalid Color";
	}
}