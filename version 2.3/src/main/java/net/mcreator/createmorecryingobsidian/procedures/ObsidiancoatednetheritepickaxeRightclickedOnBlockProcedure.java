package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

public class ObsidiancoatednetheritepickaxeRightclickedOnBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() instanceof PickaxeItem
				&& (world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:crying_obsidian")))) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.grindstone.use")), SoundSource.BLOCKS, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.grindstone.use")), SoundSource.BLOCKS, 1, 1, false);
				}
			}
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = CreateMoreCryingObsidianModBlocks.CRACKOBSIDIAN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Property<?> _propertyOld : _bso.getProperties()) {
					Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
					if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
						try {
							_bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
			if ((getEntityGameType(entity) == GameType.SURVIVAL) == true) {
				if (world instanceof ServerLevel _level) {
					(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).hurtAndBreak(5, _level, null, _stkprov -> {
					});
				}
			}
		}
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() instanceof PickaxeItem
				&& (world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:reinforced_obsidians")))) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.grindstone.use")), SoundSource.BLOCKS, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.grindstone.use")), SoundSource.BLOCKS, 1, 1, false);
				}
			}
			if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_RED_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_MAGENTA_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_COLORFUL_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_RED_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIGHT_BLUE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_MAGENTA_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_COLORFUL_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_RED_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIGHT_BLUE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_MAGENTA_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_COLORFUL_CRYING_OBSIDIAN.get()) {
				if (Math.random() < 0.5) {
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, (y + 1), z, new ItemStack(Items.NETHERITE_INGOT));
						entityToSpawn.setPickUpDelay(10);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_GREEN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_GREEN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_GREEN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_PINK_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_PINK_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_PINK_CRYING_OBSIDIAN.get()) {
				if (Math.random() < 0.25) {
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, (y + 1), z, new ItemStack(Items.NETHERITE_INGOT));
						entityToSpawn.setPickUpDelay(10);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WHITE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_GRAY_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ORANGE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_LIME_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_CYAN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_BLUE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_WHITE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_GRAY_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_ORANGE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIME_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_CYAN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_BLUE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_WHITE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_GRAY_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_ORANGE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_CYAN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_BLUE_CRYING_OBSIDIAN.get()) {
				if (Math.random() < 0.125) {
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, (y + 1), z, new ItemStack(Items.NETHERITE_INGOT));
						entityToSpawn.setPickUpDelay(10);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_BROWN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIGHT_GRAY_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_BROWN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIGHT_GRAY_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_CRYING_OBSIDIAN.get()) {
				if (Math.random() < 0.0625) {
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, (y + 1), z, new ItemStack(Items.NETHERITE_INGOT));
						entityToSpawn.setPickUpDelay(10);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_YELLOW_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN.get()) {
				if (Math.random() < 0.03125) {
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, (y + 1), z, new ItemStack(Items.NETHERITE_INGOT));
						entityToSpawn.setPickUpDelay(10);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = CreateMoreCryingObsidianModBlocks.CRACKOBSIDIAN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Property<?> _propertyOld : _bso.getProperties()) {
					Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
					if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
						try {
							_bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
			if ((getEntityGameType(entity) == GameType.SURVIVAL) == true) {
				if (world instanceof ServerLevel _level) {
					(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).hurtAndBreak(15, _level, null, _stkprov -> {
					});
				}
			}
		}
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() instanceof PickaxeItem
				&& (world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(ResourceLocation.parse("create_more_crying_obsidian:decorative_reinforced_obsidians")))) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.grindstone.use")), SoundSource.BLOCKS, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.grindstone.use")), SoundSource.BLOCKS, 1, 1, false);
				}
			}
			if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_RED_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_MAGENTA_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_COLORFUL_OBSIDIAN.get()) {
				if (Math.random() < 0.125) {
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, (y + 1), z, new ItemStack(Items.NETHERITE_INGOT));
						entityToSpawn.setPickUpDelay(10);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_GREEN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_PINK_CRYING_OBSIDIAN.get()) {
				if (Math.random() < 0.0625) {
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, (y + 1), z, new ItemStack(Items.NETHERITE_INGOT));
						entityToSpawn.setPickUpDelay(10);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_WHITE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_GREY_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_ORANGE_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_LIME_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_CYAN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_BLUE_CRYING_OBSIDIAN.get()) {
				if (Math.random() < 0.03125) {
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, (y + 1), z, new ItemStack(Items.NETHERITE_INGOT));
						entityToSpawn.setPickUpDelay(10);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_LIGHT_GREY_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_BROWN_CRYING_OBSIDIAN.get()
					|| (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_CRYING_OBSIDIAN.get()) {
				if (Math.random() < 0.015625) {
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, (y + 1), z, new ItemStack(Items.NETHERITE_INGOT));
						entityToSpawn.setPickUpDelay(10);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_YELLOW_CRYING_OBSIDIAN.get()) {
				if (Math.random() < 0.0078125) {
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, (y + 1), z, new ItemStack(Items.NETHERITE_INGOT));
						entityToSpawn.setPickUpDelay(10);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = CreateMoreCryingObsidianModBlocks.CRACKOBSIDIAN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Property<?> _propertyOld : _bso.getProperties()) {
					Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
					if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
						try {
							_bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
			if ((getEntityGameType(entity) == GameType.SURVIVAL) == true) {
				if (world instanceof ServerLevel _level) {
					(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).hurtAndBreak(15, _level, null, _stkprov -> {
					});
				}
			}
		}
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