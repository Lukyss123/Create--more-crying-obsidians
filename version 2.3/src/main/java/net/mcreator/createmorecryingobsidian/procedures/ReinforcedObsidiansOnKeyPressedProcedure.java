package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;

public class ReinforcedObsidiansOnKeyPressedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Reinforced_Info == false) {
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.Reinforced_Info = true;
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7cReinforced \u00A7cinf: \u00A7coff"), false);
		} else if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Reinforced_Info == true) {
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.Reinforced_Info = false;
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7aReinforced \u00A7ainf: \u00A7aOn"), false);
		}
	}
}