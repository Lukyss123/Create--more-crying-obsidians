package net.mcreator.createmorecryingobsidian.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleOptions;

import net.mcreator.createmorecryingobsidian.procedures.RandomStewEffectStartedappliedProcedure;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModParticleTypes;

public class RandomStewMobEffect extends MobEffect {
	public RandomStewMobEffect() {
		super(MobEffectCategory.NEUTRAL, -1);
	}

	@Override
	public ParticleOptions createParticleOptions(MobEffectInstance mobEffectInstance) {
		return (SimpleParticleType) (CreateMoreCryingObsidianModParticleTypes.EMPTY_PARTICLE.get());
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		RandomStewEffectStartedappliedProcedure.execute(entity);
	}
}