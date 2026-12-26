package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class WitheringControlOnEffectActiveTickProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL) ? _livEnt.getEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL).getDuration() : 0) % 20 == 0) {
			if (!(entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1)
					|| entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2)
					|| entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3))) {
				CreateMoreCryingObsidianMod.queueServerWork(5, () -> {
					if (!(entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1)
							|| entity instanceof LivingEntity _livEnt5 && _livEnt5.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2)
							|| entity instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3))) {
						if (entity instanceof LivingEntity _entity)
							_entity.removeEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL);
					}
				});
			}
		}
	}
}