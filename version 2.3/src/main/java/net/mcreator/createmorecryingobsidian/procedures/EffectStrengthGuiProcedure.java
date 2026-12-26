package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMenus;

public class EffectStrengthGuiProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String barva = "";
		double speed = 0;
		barva = ReinforcedCalculatorWhileThisGUIIsOpenTickProcedure.execute(entity);
		speed = (entity instanceof Player _entity0 && _entity0.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(2, "ReinforcedRPM", 0.0) : 0.0;
		if (("White").equals(barva)) {
			if (speed >= 128) {
				return "Effect Strength: 1";
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Light Grey").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 4";
			} else if (speed >= 128) {
				return "Effect Strength: " + Math.round(1 + Math.floor((speed - 64) / 64));
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Grey").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 3";
			} else if (speed >= 128) {
				return "Effect Strength: " + Math.round(Math.floor((speed - 64) / 64));
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Obsidian").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 4";
			} else if (speed >= 128) {
				return "Effect Strength: " + Math.round(Math.floor((speed - 64) / 64));
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Brown").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 3";
			} else if (speed >= 128) {
				return "Effect Strength: 2";
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Red").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 4";
			} else if (speed >= 128) {
				return "Effect Strength: " + Math.round(Math.floor((speed - 64) / 64) + 1);
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Orange").equals(barva)) {
			if (speed >= 128) {
				return "Effect Strength: 1";
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Yellow").equals(barva)) {
			if (speed >= 128) {
				return "Effects Strength: 1 / 1";
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Lime").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 4";
			} else if (speed >= 128) {
				return "Effect Strength: 3";
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Green").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 5";
			} else if (speed >= 128) {
				return "Effect Strength: " + Math.round(Math.floor((speed - 81) / 42.4) + 1);
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Cyan").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 5";
			} else if (speed == 128) {
				return "Effect Strength: 1";
			} else if (speed >= 129) {
				return "Effect Strength: " + Math.round(Math.floor((speed - 129) / 32) + 1);
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Light Blue").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 3";
			} else if (speed >= 128) {
				return "Effect Strength: " + Math.round(Math.floor((speed - 64) / 64));
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Blue").equals(barva)) {
			if (speed >= 128) {
				return "Effect Strength: 1";
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Crying").equals(barva)) {
			if (speed == 256) {
				return "Ability Strength: 100 b.";
			} else {
				return "Ability Strength: " + speed / 4 + " b.";
			}
		} else if (("Magenta").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 3";
			} else if (speed >= 128) {
				return "Effect Strength: " + Math.round(Math.floor((speed - 64) / 64));
			} else {
				return "Effect Strength: 0";
			}
		} else if (("Pink").equals(barva)) {
			if (speed == 256) {
				return "Effect Strength: 3";
			} else if (speed >= 128) {
				return "Effect Strength: " + Math.round(Math.floor((speed - 64) / 64));
			} else {
				return "Effect Strength: 0";
			}
		} else if (("colorful").equals(barva)) {
			if (speed >= 128) {
				return "Effect Strength: 1";
			} else {
				return "Effect Strength: 0";
			}
		}
		return "Effect Strength: Invalid Color";
	}
}