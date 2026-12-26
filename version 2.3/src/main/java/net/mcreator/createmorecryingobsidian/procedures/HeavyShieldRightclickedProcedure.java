package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;

import java.util.Comparator;

public class HeavyShieldRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double heal = 0;
		double uhel = 0;
		if (entity.isShiftKeyDown()) {
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack.getItem(), 150);
			if (itemstack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING)) != 0) {
				if (world instanceof ServerLevel _level) {
					itemstack.hurtAndBreak((int) (32 / (1.5 * itemstack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING)))), _level, null, _stkprov -> {
					});
				}
			} else {
				if (world instanceof ServerLevel _level) {
					itemstack.hurtAndBreak(32, _level, null, _stkprov -> {
					});
				}
			}
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.HUNGER, 150, 9));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 1));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0));
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.anvil.land")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.anvil.land")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			{
				final Vec3 _center = new Vec3(x, y, z);
				for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(9 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
					if (!(entity == entityiterator)) {
						if ((entity.position()).distanceTo((entityiterator.position())) <= 4) {
							if (Math.abs(entity.getY() - entityiterator.getY()) <= 1.75) {
								entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.PLAYER_ATTACK)), 6);
								if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.STUN, 70, 0));
								entityiterator.setDeltaMovement(new Vec3(((entityiterator.getX() - entity.getX()) / Math.sqrt(Math.abs(Math.pow(entity.getX() - entityiterator.getX(), 2) + Math.pow(entity.getZ() - entityiterator.getZ(), 2)))), 0.5,
										((entityiterator.getZ() - entity.getZ()) / Math.sqrt(Math.abs(Math.pow(entity.getX() - entityiterator.getX(), 2) + Math.pow(entity.getZ() - entityiterator.getZ(), 2))))));
								heal = heal + 2;
							}
						}
					}
				}
			}
			if (entity instanceof LivingEntity _livEnt)
				_livEnt.heal((float) heal);
			uhel = 0;
			for (int index55 = 0; index55 < 36; index55++) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.POOF, x, (y + 0.25), z, 0, Math.cos(uhel), 0, Math.sin(uhel), 0.38);
				uhel = uhel + 0.1745;
			}
		}
	}
}