package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;

public class SwordtimerOnKeyPressedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 2) {
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.timer_uses = 0;
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7aShow \u00A7aUses: \u00A7aOn"), false);
		} else if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 0) {
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.timer_uses = 1;
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal(" "), true);
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A76Show \u00A76Uses: \u00A76On use"), false);
		} else if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 1) {
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.timer_uses = 2;
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal(" "), true);
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7cShow \u00A7cUses: \u00A7cOff"), false);
		} else if (!(entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 0 || entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 1
				|| entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 2)) {
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.timer_uses = 0;
				_vars.markSyncDirty();
			}
		}
	}
}