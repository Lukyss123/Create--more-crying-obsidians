package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;

public class WalkerstogleOnKeyPressedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Walkers_toggle == 2) {
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.Walkers_toggle = 0;
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7aObsidian walkers: \u00A7aLava Walking"), false);
		} else if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Walkers_toggle == 1) {
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.Walkers_toggle = 2;
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7cObsidian walkers: \u00A7cOff"), false);
		} else if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Walkers_toggle == 0) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7aObsidian walkers: \u00A7aDiving Mode"), false);
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.Walkers_toggle = 1;
				_vars.markSyncDirty();
			}
		}
	}
}