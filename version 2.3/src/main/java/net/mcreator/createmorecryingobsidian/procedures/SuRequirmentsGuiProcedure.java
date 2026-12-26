package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMenus;

public class SuRequirmentsGuiProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String barva = "";
		String hodnota = "";
		double speed = 0;
		barva = ReinforcedCalculatorWhileThisGUIIsOpenTickProcedure.execute(entity);
		speed = (entity instanceof Player _entity0 && _entity0.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(2, "ReinforcedRPM", 0.0) : 0.0;
		if ((barva).equals("Magenta")) {
			if (speed >= 128) {
				hodnota = String.format(java.util.Locale.US, "%,d", (long) Math.round(32 * speed)) + " SU";
			} else {
				hodnota = "Need RPM";
			}
		} else if ((barva).equals("Crying")) {
			hodnota = String.format(java.util.Locale.US, "%,d", (long) Math.round(4 * speed)) + " SU";
		} else if ((barva).equals("Red") || (barva).equals("Light Blue")) {
			if (speed >= 128) {
				hodnota = String.format(java.util.Locale.US, "%,d", (long) Math.round(96 * speed)) + " SU";
			} else {
				hodnota = "Need RPM";
			}
		} else if ((barva).equals("Brown") || (barva).equals("Yellow") || (barva).equals("Light Grey")) {
			if (speed >= 128) {
				hodnota = String.format(java.util.Locale.US, "%,d", (long) Math.round(4 * speed)) + " SU";
			} else {
				hodnota = "Need RPM";
			}
		} else if ((barva).equals("Green") || (barva).equals("Pink") || (barva).equals("Lime") || (barva).equals("Obsidian")) {
			if (speed >= 128) {
				hodnota = String.format(java.util.Locale.US, "%,d", (long) Math.round(16 * speed)) + " SU";
			} else {
				hodnota = "Need RPM";
			}
		} else if ((barva).equals("White") || (barva).equals("Cyan") || (barva).equals("Orange") || (barva).equals("Blue") || (barva).equals("Grey")) {
			if (speed >= 128) {
				hodnota = String.format(java.util.Locale.US, "%,d", (long) Math.round(8 * speed)) + " SU";
			} else {
				hodnota = "Need RPM";
			}
		} else if ((barva).equals("colorful")) {
			hodnota = String.format(java.util.Locale.US, "%,d", (long) Math.round(1152 * speed)) + " SU";
		} else {
			hodnota = "Invalid Color";
		}
		return hodnota;
	}
}