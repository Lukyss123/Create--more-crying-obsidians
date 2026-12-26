package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMenus;

public class EffektGuiProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		String barva = "";
		double speed = 0;
		barva = ReinforcedCalculatorWhileThisGUIIsOpenTickProcedure.execute(entity);
		speed = (entity instanceof Player _entity0 && _entity0.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(2, "ReinforcedRPM", 0.0) : 0.0;
		if (speed >= 128) {
			if (("White").equals(barva)) {
				return "Effect: Night Vision";
			} else if (("Light Grey").equals(barva)) {
				return "Effect: Slowness";
			} else if (("Grey").equals(barva)) {
				return "Effect: Weakness";
			} else if (("Obsidian").equals(barva)) {
				return "Effect: Bad Omen";
			} else if (("Brown").equals(barva)) {
				if (speed == 256) {
					return "Effects: Wither / \u00A7kWither \u00A7r/ \u00A7kefect";
				} else {
					return "Effects: Wither / \u00A7kWither";
				}
			} else if (("Red").equals(barva)) {
				return "Effect: Strength";
			} else if (("Orange").equals(barva)) {
				return "Effect: Fire Resistance";
			} else if (("Yellow").equals(barva)) {
				return "Effects: Glowing / \u00A7kefecktefec";
			} else if (("Lime").equals(barva)) {
				return "Effect: Hero of the Village";
			} else if (("Green").equals(barva)) {
				return "Effect: Speed";
			} else if (("Cyan").equals(barva)) {
				return "Effect: Jump Boost";
			} else if (("Light Blue").equals(barva)) {
				return "Effect: Resistance";
			} else if (("Blue").equals(barva)) {
				return "Effect: Water Breathing";
			} else if (("Magenta").equals(barva)) {
				return "Effect: Health Boost";
			} else if (("Pink").equals(barva)) {
				if (speed == 256) {
					return "Effects: Regeneration / \u00A7keffec";
				} else {
					return "Effect: Regeneration";
				}
			} else if (("colorful").equals(barva)) {
				return "Effect: Light Weighted";
			}
		} else if (speed < 128) {
			if (("White").equals(barva) || ("Light Grey").equals(barva) || ("Grey").equals(barva) || ("Obsidian").equals(barva) || ("Brown").equals(barva) || ("Red").equals(barva) || ("Orange").equals(barva) || ("Yellow").equals(barva)
					|| ("Lime").equals(barva) || ("Green").equals(barva) || ("Cyan").equals(barva) || ("Light Blue").equals(barva) || ("Blue").equals(barva) || ("Magenta").equals(barva) || ("Pink").equals(barva) || ("colorful").equals(barva)) {
				return "Effect: Need RPM";
			}
		}
		if (("Crying").equals(barva)) {
			return "Ability: Launches entity upwards";
		}
		return "Effect: Invalid Color";
	}
}