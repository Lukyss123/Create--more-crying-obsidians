package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.MenuProvider;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.world.inventory.ColorfulBarrelGuidMenu;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMenus;

import io.netty.buffer.Unpooled;

public class ColorfulObsidianBarelOnBlockRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof ServerPlayer _ent) {
			BlockPos _bpos = BlockPos.containing(x, y, z);
			_ent.openMenu(new MenuProvider() {
				@Override
				public Component getDisplayName() {
					return Component.literal("ColorfulBarrelGuid");
				}

				@Override
				public boolean shouldTriggerClientSideContainerClosingOnOpen() {
					return false;
				}

				@Override
				public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
					return new ColorfulBarrelGuidMenu(id, inventory, new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(_bpos));
				}
			}, _bpos);
		}
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.barrel.open")), SoundSource.BLOCKS, (float) 0.4, 1);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.barrel.open")), SoundSource.BLOCKS, (float) 0.4, 1, false);
			}
		}
		if (entity instanceof Player _player && _player.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu)
			_menu.sendMenuStateUpdate(_player, 0, "cordx", ("" + x), true);
		if (entity instanceof Player _player && _player.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu)
			_menu.sendMenuStateUpdate(_player, 0, "cordy", ("" + y), true);
		if (entity instanceof Player _player && _player.containerMenu instanceof CreateMoreCryingObsidianModMenus.MenuAccessor _menu)
			_menu.sendMenuStateUpdate(_player, 0, "cordz", ("" + z), true);
	}
}