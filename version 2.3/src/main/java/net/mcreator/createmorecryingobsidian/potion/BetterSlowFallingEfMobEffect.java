package net.mcreator.createmorecryingobsidian.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.createmorecryingobsidian.procedures.BetterSlowFallingEfActiveTickConditionProcedure;

public class BetterSlowFallingEfMobEffect extends MobEffect {
	public BetterSlowFallingEfMobEffect() {
		super(MobEffectCategory.NEUTRAL, -798791);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(LivingEntity entity, int amplifier) {
		BetterSlowFallingEfActiveTickConditionProcedure.execute(entity);
		return super.applyEffectTick(entity, amplifier);
	}
}