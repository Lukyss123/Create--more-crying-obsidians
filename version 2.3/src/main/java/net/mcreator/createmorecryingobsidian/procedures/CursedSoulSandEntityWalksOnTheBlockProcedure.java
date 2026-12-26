package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleTypes;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModParticleTypes;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class CursedSoulSandEntityWalksOnTheBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!entity.getType().is(EntityTypeTags.UNDEAD)) {
			if (!(entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1)
					|| entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2)
					|| entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3))) {
				CreateMoreCryingObsidianMod.queueServerWork(2, () -> {
					if (!(entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1)
							|| entity instanceof LivingEntity _livEnt5 && _livEnt5.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_2)
							|| entity instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_3))) {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_CONTROL, 12005, 0, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.WITHERING_STAGE_1, 12000, 0));
					}
				});
				for (int index52 = 0; index52 < 22; index52++) {
					world.addParticle(ParticleTypes.SOUL, (x + Mth.nextDouble(RandomSource.create(), 0.02, 0.98)), (y + 1), (z + Mth.nextDouble(RandomSource.create(), 0.02, 0.98)), 0, 0.08, 0);
				}
				for (int index53 = 0; index53 < 5; index53++) {
					world.addParticle((SimpleParticleType) (CreateMoreCryingObsidianModParticleTypes.WITHER_HEART.get()), (x + Mth.nextDouble(RandomSource.create(), 0.02, 0.98)), (y + 2.5), (z + Mth.nextDouble(RandomSource.create(), 0.02, 0.98)), 0,
							(-0.08), 0);
				}
			}
		}
	}
}