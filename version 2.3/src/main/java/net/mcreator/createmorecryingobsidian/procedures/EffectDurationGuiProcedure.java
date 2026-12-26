package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMenus;

public class EffectDurationGuiProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String barva = "";
		String konecna = "";
		double speed = 0;
		barva = ReinforcedCalculatorWhileThisGUIIsOpenTickProcedure.execute(entity);
		speed = (entity instanceof Player _entity0 && _entity0.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(2, "ReinforcedRPM", 0.0) : 0.0;
		if (("White").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 12 min.";
			} else if (speed >= 128) {
				speed = (3600 + (speed - 128) * 40) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Light Grey").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 3 min.";
			} else if (speed >= 128) {
				speed = (400 + (speed - 128) * 20) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Grey").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 5 min.";
			} else if (speed >= 128) {
				speed = (600 + (speed - 128) * 25) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Obsidian").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 1 min.";
			} else if (speed >= 128) {
				speed = (300 + (speed - 128) * 5) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Brown").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 45 sec.";
			} else if (speed >= 128) {
				speed = (300 + (speed - 128) * 2) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				return "Effect Duration: 0";
			}
		} else if (("Red").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 8 min.";
			} else if (speed >= 128) {
				speed = (4800 + (speed - 128) * 37.5) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Orange").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 10 min.";
			} else if (speed >= 128) {
				speed = (3600 + (speed - 128) * 20) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Yellow").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 1 min.";
			} else if (speed >= 128) {
				speed = (300 + (speed - 128) * 5) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Lime").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 15 sec.";
			} else if (speed >= 128) {
				speed = 70 + (speed - 128) * 1.5;
				konecna = "Effect Duration: " + Math.round(Math.floor(Math.floor(speed / 20))) + " sec. " + Math.round(Math.floor(Math.floor(speed % 20))) + " ticks";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Green").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 3 min.";
			} else if (speed >= 128) {
				speed = (2300 + (speed - 128) * 10) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Cyan").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 3 min.";
			} else if (speed >= 128) {
				speed = (600 + (speed - 128) * 20) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Light Blue").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 7 min. 30 sec.";
			} else if (speed >= 128) {
				speed = (3600 + (speed - 128) * 42) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Blue").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 10 min.";
			} else if (speed >= 128) {
				speed = (3600 + (speed - 128) * 20) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Crying").equals(barva)) {
			return " ";
		} else if (("Magenta").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 5 min.";
			} else if (speed >= 128) {
				speed = (600 + (speed - 128) * 40) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("Pink").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 5 min.";
			} else if (speed >= 128) {
				speed = (600 + (speed - 128) * 40) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else if (("colorful").equals(barva)) {
			if (speed == 256) {
				konecna = "Effect Duration: 15 min.";
			} else if (speed >= 128) {
				speed = (6000 + (speed - 128) * 94) / 20;
				konecna = "Effect Duration: " + Math.round(Math.floor(speed / 60)) + " min. " + Math.round(Math.floor(speed % 60)) + " sec.";
			} else {
				konecna = "Effect Duration: 0";
			}
		} else {
			konecna = "Effect Duration: Invalid Color";
		}
		return konecna;
	}
}