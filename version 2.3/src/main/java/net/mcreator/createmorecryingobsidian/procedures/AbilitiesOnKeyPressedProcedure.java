package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;

public class AbilitiesOnKeyPressedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Obsidian_coated_abilities == false) {
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.Obsidian_coated_abilities = true;
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7cAbilities: \u00A7cOff"), false);
		} else if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Obsidian_coated_abilities == true) {
			{
				CreateMoreCryingObsidianModVariables.PlayerVariables _vars = entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES);
				_vars.Obsidian_coated_abilities = false;
				_vars.markSyncDirty();
			}
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7aAbilities: \u00A7aOn"), false);
		}
	}
}