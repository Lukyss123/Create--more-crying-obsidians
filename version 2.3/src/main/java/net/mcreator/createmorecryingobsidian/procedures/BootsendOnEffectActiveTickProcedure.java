package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;

public class BootsendOnEffectActiveTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.onGround()) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(CreateMoreCryingObsidianModMobEffects.BOOTSEND);
		} else {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 2, 1, false, false));
		}
	}
}