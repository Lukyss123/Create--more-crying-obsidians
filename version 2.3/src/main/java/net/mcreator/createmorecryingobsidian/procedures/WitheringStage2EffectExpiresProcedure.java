package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class WitheringStage2EffectExpiresProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2).getDuration() : 0) <= 5
				&& entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(CreateMoreCryingObsidianModMobEffects.REVIVING)
				|| (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2).getDuration() : 0) >= 5995
						&& entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(CreateMoreCryingObsidianModMobEffects.REVIVING))) {
			CreateMoreCryingObsidianMod.queueServerWork(1, () -> {
				if (!(entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL))) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3, 6000, 0));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL, 6005, 0, false, false));
					entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.MAGIC)), 8);
				} else if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL).getDuration() : 0) > 0
						&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL).getDuration() : 0) <= 10) {
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL);
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3, 12000, 0));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL, 12005, 0, false, false));
				} else {
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL);
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3, 9000, 0));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL, 9005, 0, false, false));
					entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.MAGIC)), 4);
				}
			});
		}
	}
}