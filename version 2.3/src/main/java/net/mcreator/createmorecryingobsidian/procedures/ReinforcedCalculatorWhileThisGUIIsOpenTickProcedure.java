package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMenus;

public class ReinforcedCalculatorWhileThisGUIIsOpenTickProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (("").equals(((entity instanceof Player _entity0 && _entity0.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
			return "Invalid Color";
		} else {
			if ("white".contains(((entity instanceof Player _entity1 && _entity1.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu1) ? _menu1.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "White";
			} else if ("magenta".contains(((entity instanceof Player _entity2 && _entity2.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu2) ? _menu2.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Magenta";
			} else if ("grey".contains(((entity instanceof Player _entity3 && _entity3.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu3) ? _menu3.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Grey";
			} else if ("pink".contains(((entity instanceof Player _entity4 && _entity4.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu4) ? _menu4.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Pink";
			} else if ("brown".contains(((entity instanceof Player _entity5 && _entity5.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu5) ? _menu5.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Brown";
			} else if ("red".contains(((entity instanceof Player _entity6 && _entity6.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu6) ? _menu6.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Red";
			} else if ("orange".contains(((entity instanceof Player _entity7 && _entity7.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu7) ? _menu7.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Orange";
			} else if ("yellow".contains(((entity instanceof Player _entity8 && _entity8.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu8) ? _menu8.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Yellow";
			} else if ("lime".contains(((entity instanceof Player _entity9 && _entity9.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu9) ? _menu9.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Lime";
			} else if ("green".contains(((entity instanceof Player _entity10 && _entity10.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu10) ? _menu10.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Green";
			} else if ("cyan".contains(((entity instanceof Player _entity11 && _entity11.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu11) ? _menu11.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Cyan";
			} else if ("blue".contains(((entity instanceof Player _entity12 && _entity12.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu12) ? _menu12.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Blue";
			} else if ("light blue".contains(((entity instanceof Player _entity13 && _entity13.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu13) ? _menu13.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())
					|| "lightblue".contains(((entity instanceof Player _entity14 && _entity14.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu14) ? _menu14.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Light Blue";
			} else if ("crying".contains(((entity instanceof Player _entity15 && _entity15.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu15) ? _menu15.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())
					|| "purple".contains(((entity instanceof Player _entity16 && _entity16.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu16) ? _menu16.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Crying";
			} else if ("light grey".contains(((entity instanceof Player _entity17 && _entity17.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu17) ? _menu17.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())
					|| "lightgrey".contains(((entity instanceof Player _entity18 && _entity18.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu18) ? _menu18.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Light Grey";
			} else if ("obsidian".contains(((entity instanceof Player _entity19 && _entity19.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu19) ? _menu19.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())
					|| "black".contains(((entity instanceof Player _entity20 && _entity20.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu20) ? _menu20.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "Obsidian";
			} else if ("colorful".contains(((entity instanceof Player _entity21 && _entity21.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu21) ? _menu21.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())
					|| "rainbow".contains(((entity instanceof Player _entity22 && _entity22.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu22) ? _menu22.getMenuState(0, "ReinforcedChoose", "") : "").toLowerCase())) {
				return "colorful";
			}
		}
		return "Invalid Color";
	}
}