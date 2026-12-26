package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

public class ObsidianStaffRightclicked1Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		boolean found = false;
		double sx = 0;
		double sy = 0;
		double sz = 0;
		if (entity.onGround()) {
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack.getItem(), 30);
			if (entity instanceof LivingEntity _entity)
				_entity.swing(InteractionHand.MAIN_HAND, true);
			found = false;
			if ((ObsidianStaffRightclickedProcedure.execute(entity)).equals("north")) {
				sz = z;
				for (int index216 = 0; index216 < 36; index216++) {
					if ((world.getBlockState(BlockPos.containing(x + -1, y + -1, sz))).getBlock() == Blocks.LAVA && (getPropertyByName((world.getBlockState(BlockPos.containing(x + -1, y + -1, sz))), "level") instanceof IntegerProperty _getip7
							? (world.getBlockState(BlockPos.containing(x + -1, y + -1, sz))).getValue(_getip7)
							: -1) == 0) {
						world.setBlock(BlockPos.containing(x + -1, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					if ((world.getBlockState(BlockPos.containing(x, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(x, y + -1, sz))), "level") instanceof IntegerProperty _getip12 ? (world.getBlockState(BlockPos.containing(x, y + -1, sz))).getValue(_getip12) : -1) == 0) {
						world.setBlock(BlockPos.containing(x, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					if ((world.getBlockState(BlockPos.containing(x + 1, y + -1, sz))).getBlock() == Blocks.LAVA && (getPropertyByName((world.getBlockState(BlockPos.containing(x + 1, y + -1, sz))), "level") instanceof IntegerProperty _getip17
							? (world.getBlockState(BlockPos.containing(x + 1, y + -1, sz))).getValue(_getip17)
							: -1) == 0) {
						world.setBlock(BlockPos.containing(x + 1, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sz = sz - 1;
				}
			} else if ((ObsidianStaffRightclickedProcedure.execute(entity)).equals("northeast")) {
				sx = x + 1;
				sz = z;
				for (int index217 = 0; index217 < 26; index217++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip22 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip22) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx - (-1);
					sz = sz + -1;
				}
				sx = x + 2;
				sz = z;
				for (int index218 = 0; index218 < 26; index218++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip27 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip27) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx - (-1);
					sz = sz + -1;
				}
				sx = x;
				sz = z;
				for (int index219 = 0; index219 < 27; index219++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip32 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip32) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx - (-1);
					sz = sz + -1;
				}
				sx = x;
				sz = z - 1;
				for (int index220 = 0; index220 < 26; index220++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip37 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip37) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx - (-1);
					sz = sz + -1;
				}
				sx = x;
				sz = z - 2;
				for (int index221 = 0; index221 < 26; index221++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip42 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip42) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx - (-1);
					sz = sz + -1;
				}
			} else if ((ObsidianStaffRightclickedProcedure.execute(entity)).equals("east")) {
				sx = x;
				for (int index222 = 0; index222 < 36; index222++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, z + -1))).getBlock() == Blocks.LAVA && (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, z + -1))), "level") instanceof IntegerProperty _getip47
							? (world.getBlockState(BlockPos.containing(sx, y + -1, z + -1))).getValue(_getip47)
							: -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, z + -1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, z))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, z))), "level") instanceof IntegerProperty _getip52 ? (world.getBlockState(BlockPos.containing(sx, y + -1, z))).getValue(_getip52) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, z), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, z + 1))).getBlock() == Blocks.LAVA && (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, z + 1))), "level") instanceof IntegerProperty _getip57
							? (world.getBlockState(BlockPos.containing(sx, y + -1, z + 1))).getValue(_getip57)
							: -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, z + 1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + 1;
				}
			} else if ((ObsidianStaffRightclickedProcedure.execute(entity)).equals("southeast")) {
				sx = x + 1;
				sz = z;
				for (int index223 = 0; index223 < 26; index223++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip62 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip62) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + 1;
					sz = sz + 1;
				}
				sx = x + 2;
				sz = z;
				for (int index224 = 0; index224 < 26; index224++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip67 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip67) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + 1;
					sz = sz + 1;
				}
				sx = x;
				sz = z;
				for (int index225 = 0; index225 < 27; index225++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip72 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip72) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + 1;
					sz = sz + 1;
				}
				sx = x;
				sz = z + 1;
				for (int index226 = 0; index226 < 26; index226++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip77 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip77) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + 1;
					sz = sz + 1;
				}
				sx = x;
				sz = z + 2;
				for (int index227 = 0; index227 < 26; index227++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip82 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip82) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + 1;
					sz = sz + 1;
				}
			} else if ((ObsidianStaffRightclickedProcedure.execute(entity)).equals("south")) {
				sz = z;
				for (int index228 = 0; index228 < 36; index228++) {
					if ((world.getBlockState(BlockPos.containing(x + -1, y + -1, sz))).getBlock() == Blocks.LAVA && (getPropertyByName((world.getBlockState(BlockPos.containing(x + -1, y + -1, sz))), "level") instanceof IntegerProperty _getip87
							? (world.getBlockState(BlockPos.containing(x + -1, y + -1, sz))).getValue(_getip87)
							: -1) == 0) {
						world.setBlock(BlockPos.containing(x + -1, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					if ((world.getBlockState(BlockPos.containing(x, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(x, y + -1, sz))), "level") instanceof IntegerProperty _getip92 ? (world.getBlockState(BlockPos.containing(x, y + -1, sz))).getValue(_getip92) : -1) == 0) {
						world.setBlock(BlockPos.containing(x, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					if ((world.getBlockState(BlockPos.containing(x + 1, y + -1, sz))).getBlock() == Blocks.LAVA && (getPropertyByName((world.getBlockState(BlockPos.containing(x + 1, y + -1, sz))), "level") instanceof IntegerProperty _getip97
							? (world.getBlockState(BlockPos.containing(x + 1, y + -1, sz))).getValue(_getip97)
							: -1) == 0) {
						world.setBlock(BlockPos.containing(x + 1, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sz = sz + 1;
				}
			} else if ((ObsidianStaffRightclickedProcedure.execute(entity)).equals("southwest")) {
				sx = x - 1;
				sz = z;
				for (int index229 = 0; index229 < 26; index229++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip102 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip102) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
					sz = sz - (-1);
				}
				sx = x - 2;
				sz = z;
				for (int index230 = 0; index230 < 26; index230++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip107 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip107) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
					sz = sz - (-1);
				}
				sx = x;
				sz = z;
				for (int index231 = 0; index231 < 27; index231++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip112 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip112) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
					sz = sz - (-1);
				}
				sx = x;
				sz = z + 1;
				for (int index232 = 0; index232 < 26; index232++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip117 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip117) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
					sz = sz - (-1);
				}
				sx = x;
				sz = z + 2;
				for (int index233 = 0; index233 < 26; index233++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip122 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip122) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
					sz = sz - (-1);
				}
			} else if ((ObsidianStaffRightclickedProcedure.execute(entity)).equals("west")) {
				sx = x;
				for (int index234 = 0; index234 < 36; index234++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, z + -1))).getBlock() == Blocks.LAVA && (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, z + -1))), "level") instanceof IntegerProperty _getip127
							? (world.getBlockState(BlockPos.containing(sx, y + -1, z + -1))).getValue(_getip127)
							: -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, z + -1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, z))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, z))), "level") instanceof IntegerProperty _getip132 ? (world.getBlockState(BlockPos.containing(sx, y + -1, z))).getValue(_getip132) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, z), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, z + 1))).getBlock() == Blocks.LAVA && (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, z + 1))), "level") instanceof IntegerProperty _getip137
							? (world.getBlockState(BlockPos.containing(sx, y + -1, z + 1))).getValue(_getip137)
							: -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, z + 1), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
				}
			} else if ((ObsidianStaffRightclickedProcedure.execute(entity)).equals("northwest")) {
				sx = x - 1;
				sz = z;
				for (int index235 = 0; index235 < 26; index235++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip142 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip142) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
					sz = sz + -1;
				}
				sx = x - 2;
				sz = z;
				for (int index236 = 0; index236 < 26; index236++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip147 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip147) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
					sz = sz + -1;
				}
				sx = x;
				sz = z;
				for (int index237 = 0; index237 < 27; index237++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip152 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip152) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
					sz = sz + -1;
				}
				sx = x;
				sz = z - 1;
				for (int index238 = 0; index238 < 26; index238++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip157 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip157) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
					sz = sz + -1;
				}
				sx = x;
				sz = z - 2;
				for (int index239 = 0; index239 < 26; index239++) {
					if ((world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getBlock() == Blocks.LAVA
							&& (getPropertyByName((world.getBlockState(BlockPos.containing(sx, y + -1, sz))), "level") instanceof IntegerProperty _getip162 ? (world.getBlockState(BlockPos.containing(sx, y + -1, sz))).getValue(_getip162) : -1) == 0) {
						world.setBlock(BlockPos.containing(sx, y + -1, sz), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
						found = true;
					}
					sx = sx + -1;
					sz = sz + -1;
				}
			}
			if (found == true) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.lava.extinguish")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.lava.extinguish")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
				if (getEntityGameType(entity) == GameType.SURVIVAL) {
					if (world instanceof ServerLevel _level) {
						itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
						});
					}
				}
			}
		}
		if (entity.isInLava()) {
			if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.LAVA
					&& (getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "level") instanceof IntegerProperty _getip172 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getip172) : -1) == 0) {
				entity.setDeltaMovement(new Vec3(0, 1, 0));
				world.setBlock(BlockPos.containing(x, y, z), CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1.get().defaultBlockState(), 3);
				if (world instanceof ServerLevel _level) {
					itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
					});
				}
			}
		}
	}

	private static Property<?> getPropertyByName(BlockState state, String name) {
		for (Property<?> property : state.getProperties()) {
			if (property.getName().equals(name)) {
				return property;
			}
		}
		return null;
	}

	private static GameType getEntityGameType(Entity entity) {
		if (entity instanceof ServerPlayer serverPlayer) {
			return serverPlayer.gameMode.getGameModeForPlayer();
		} else if (entity instanceof Player player && player.level().isClientSide()) {
			PlayerInfo playerInfo = Minecraft.getInstance().getConnection().getPlayerInfo(player.getGameProfile().getId());
			if (playerInfo != null)
				return playerInfo.getGameMode();
		}
		return null;
	}
}