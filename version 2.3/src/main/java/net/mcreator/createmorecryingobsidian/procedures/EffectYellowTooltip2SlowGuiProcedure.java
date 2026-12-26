package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMenus;

public class EffectYellowTooltip2SlowGuiProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		double speed = 0;
		speed = (entity instanceof Player _entity0 && _entity0.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(2, "ReinforcedRPM", 0.0) : 0.0;
		if (("Yellow").equals(ReinforcedCalculatorWhileThisGUIIsOpenTickProcedure.execute(entity)) && speed >= 128 && speed < 256) {
			return true;
		}
		return false;
	}
}