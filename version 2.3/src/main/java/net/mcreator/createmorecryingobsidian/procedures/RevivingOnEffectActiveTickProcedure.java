package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;

public class RevivingOnEffectActiveTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1)) {
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1).getDuration() : 0) > 12000) {
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1);
			} else {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1).getDuration() : 0) + 2,
							0));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1).getDuration() : 0) + 7, 0,
							false, false));
			}
		} else if (entity instanceof LivingEntity _livEnt7 && _livEnt7.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2)) {
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2).getDuration() : 0) > 6000) {
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2);
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1, 6000, 0));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL, 6005, 0, false, false));
			} else {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2).getDuration() : 0) + 2,
							0));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2).getDuration() : 0) + 7, 0,
							false, false));
			}
		} else if (entity instanceof LivingEntity _livEnt16 && _livEnt16.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3)) {
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3).getDuration() : 0) > 12000) {
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3);
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2, 4500, 0));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL, 4505, 0, false, false));
			} else {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3).getDuration() : 0) + 2,
							0));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3).getDuration() : 0) + 7, 0,
							false, false));
			}
		}
	}
}