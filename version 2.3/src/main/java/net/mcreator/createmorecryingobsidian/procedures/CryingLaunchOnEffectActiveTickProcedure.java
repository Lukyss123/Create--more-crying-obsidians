package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;

public class CryingLaunchOnEffectActiveTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH).getAmplifier() : 0) == 0) {
			entity.setDeltaMovement(new Vec3((-3), 0.473, (-3)));
		} else if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH).getAmplifier() : 0) == 1) {
			entity.setDeltaMovement(new Vec3(0, 0.473, (-4.24)));
		} else if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH).getAmplifier() : 0) == 2) {
			entity.setDeltaMovement(new Vec3(3, 0.473, (-3)));
		} else if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH).getAmplifier() : 0) == 3) {
			entity.setDeltaMovement(new Vec3(4.24, 0.473, 0));
		} else if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH).getAmplifier() : 0) == 4) {
			entity.setDeltaMovement(new Vec3(3, 0.473, 3));
		} else if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH).getAmplifier() : 0) == 5) {
			entity.setDeltaMovement(new Vec3(0, 0.473, 4.24));
		} else if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH).getAmplifier() : 0) == 6) {
			entity.setDeltaMovement(new Vec3((-3), 0.473, 3));
		} else if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.CRYING_LAUNCH).getAmplifier() : 0) == 7) {
			entity.setDeltaMovement(new Vec3((-4.24), 0.473, 0));
		}
	}
}