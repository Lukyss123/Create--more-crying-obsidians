package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems;

public class BlazeBladeToolInHandTickProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		ItemStack mec = ItemStack.EMPTY;
		double mec_demage = 0;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.BLAZE_BLADE.get()) {
			if (getEntityGameType(entity) == GameType.SURVIVAL && !(entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(MobEffects.FIRE_RESISTANCE)) && !entity.isInWaterRainOrBubble() && !entity.fireImmune()
					&& !((entity instanceof net.minecraft.world.entity.LivingEntity _liv
							? net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(_liv.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).getItem()).toString().equals("create:netherite_diving_helmet")
							: false)
							&& (entity instanceof net.minecraft.world.entity.LivingEntity _liv
									? net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(_liv.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).getItem()).toString().equals("create:netherite_backtank")
									: false)
							&& (entity instanceof net.minecraft.world.entity.LivingEntity _liv ? _liv.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS).has(net.minecraft.core.component.DataComponents.FIRE_RESISTANT) : false)
							&& (entity instanceof net.minecraft.world.entity.LivingEntity _liv ? _liv.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).has(net.minecraft.core.component.DataComponents.FIRE_RESISTANT) : false))) {
				entity.igniteForSeconds(1);
			}
			if (entity.isInWaterOrBubble()) {
				ItemStack sourceItem = (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY);
				ItemStack targetItem = new ItemStack(net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems.ALMOST_BROKEN_IRON_SWORD.get());
				targetItem.setDamageValue((int) mec_demage);
				net.minecraft.world.item.enchantment.ItemEnchantments sourceEnchants = sourceItem.getOrDefault(net.minecraft.core.component.DataComponents.ENCHANTMENTS, net.minecraft.world.item.enchantment.ItemEnchantments.EMPTY);
				net.minecraft.world.item.enchantment.ItemEnchantments.Mutable targetEnchants = new net.minecraft.world.item.enchantment.ItemEnchantments.Mutable(sourceEnchants);
				for (net.minecraft.core.Holder<net.minecraft.world.item.enchantment.Enchantment> enchantmentHolder : sourceEnchants.keySet()) {
					int oldLevel = sourceEnchants.getLevel(enchantmentHolder);
					int newLevel = (oldLevel <= 3) ? 1 : (oldLevel / 2);
					targetEnchants.set(enchantmentHolder, newLevel);
				}
				targetItem.set(net.minecraft.core.component.DataComponents.ENCHANTMENTS, targetEnchants.toImmutable());
				if (entity instanceof LivingEntity _entity) {
					_entity.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, targetItem);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.fire.extinguish")), SoundSource.NEUTRAL, (float) 0.5, 1);
					} else {
						_level.playLocalSound((entity.getX()), (entity.getY()), (entity.getZ()), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.fire.extinguish")), SoundSource.NEUTRAL, (float) 0.5, 1, false);
					}
				}
				if (entity instanceof ServerPlayer _player) {
					AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("create_more_crying_obsidian:my_sword"));
					if (_adv != null) {
						AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
						if (!_ap.isDone()) {
							for (String criteria : _ap.getRemainingCriteria())
								_player.getAdvancements().award(_adv, criteria);
						}
					}
				}
			}
		} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.BLAZE_BLADE.get()) {
			if (getEntityGameType(entity) == GameType.SURVIVAL && !(entity instanceof LivingEntity _livEnt16 && _livEnt16.hasEffect(MobEffects.FIRE_RESISTANCE)) && !entity.isInWaterRainOrBubble() && !entity.fireImmune()
					&& !((entity instanceof net.minecraft.world.entity.LivingEntity _liv
							? net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(_liv.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).getItem()).toString().equals("create:netherite_diving_helmet")
							: false)
							&& (entity instanceof net.minecraft.world.entity.LivingEntity _liv
									? net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(_liv.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).getItem()).toString().equals("create:netherite_backtank")
									: false)
							&& (entity instanceof net.minecraft.world.entity.LivingEntity _liv ? _liv.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS).has(net.minecraft.core.component.DataComponents.FIRE_RESISTANT) : false)
							&& (entity instanceof net.minecraft.world.entity.LivingEntity _liv ? _liv.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).has(net.minecraft.core.component.DataComponents.FIRE_RESISTANT) : false))) {
				entity.igniteForSeconds(1);
			}
			if (entity.isInWaterOrBubble()) {
				mec_demage = Math.floor(((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getDamageValue() / 250d) * 32.0001);
				ItemStack sourceItem = (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY);
				ItemStack targetItem = new ItemStack(net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems.ALMOST_BROKEN_IRON_SWORD.get());
				targetItem.setDamageValue((int) mec_demage);
				net.minecraft.world.item.enchantment.ItemEnchantments sourceEnchants = sourceItem.getOrDefault(net.minecraft.core.component.DataComponents.ENCHANTMENTS, net.minecraft.world.item.enchantment.ItemEnchantments.EMPTY);
				net.minecraft.world.item.enchantment.ItemEnchantments.Mutable targetEnchants = new net.minecraft.world.item.enchantment.ItemEnchantments.Mutable(sourceEnchants);
				for (net.minecraft.core.Holder<net.minecraft.world.item.enchantment.Enchantment> enchantmentHolder : sourceEnchants.keySet()) {
					int oldLevel = sourceEnchants.getLevel(enchantmentHolder);
					int newLevel = (oldLevel <= 3) ? 1 : (oldLevel / 2);
					targetEnchants.set(enchantmentHolder, newLevel);
				}
				targetItem.set(net.minecraft.core.component.DataComponents.ENCHANTMENTS, targetEnchants.toImmutable());
				if (entity instanceof LivingEntity _entity) {
					_entity.setItemInHand(net.minecraft.world.InteractionHand.OFF_HAND, targetItem);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.fire.extinguish")), SoundSource.NEUTRAL, (float) 0.5, 1);
					} else {
						_level.playLocalSound((entity.getX()), (entity.getY()), (entity.getZ()), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.fire.extinguish")), SoundSource.NEUTRAL, (float) 0.5, 1, false);
					}
				}
				if (entity instanceof ServerPlayer _player) {
					AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("create_more_crying_obsidian:my_sword"));
					if (_adv != null) {
						AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
						if (!_ap.isDone()) {
							for (String criteria : _ap.getRemainingCriteria())
								_player.getAdvancements().award(_adv, criteria);
						}
					}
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