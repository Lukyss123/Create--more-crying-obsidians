package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModMobEffects;

public class BucketOfSuspiciousStewPlayerFinishesUsingItemProcedure {
	public static void execute(LivingEntity entity) {
		if (entity == null || entity.level().isClientSide())
			return;

		int time = Mth.nextInt(RandomSource.create(), 120, 600);

		java.util.Set<net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect>> uniqueEffects =
			new java.util.LinkedHashSet<>();

		net.minecraft.core.registries.BuiltInRegistries.POTION.forEach(potion -> {
			potion.getEffects().forEach(effectInstance -> {
				net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect =
					effectInstance.getEffect();

				if (!effect.value().isInstantenous()) {
					uniqueEffects.add(effect);
				}
			});
		});

		uniqueEffects.add(CreateMoreCryingObsidianModMobEffects.STUN.getDelegate());
		uniqueEffects.add(net.minecraft.world.effect.MobEffects.CONFUSION);
		uniqueEffects.add(net.minecraft.world.effect.MobEffects.GLOWING);
		uniqueEffects.add(net.minecraft.world.effect.MobEffects.DARKNESS);
		uniqueEffects.add(net.minecraft.world.effect.MobEffects.SATURATION);
		uniqueEffects.add(net.minecraft.world.effect.MobEffects.DIG_SLOWDOWN);
		uniqueEffects.add(net.minecraft.world.effect.MobEffects.HUNGER);
		uniqueEffects.add(net.minecraft.world.effect.MobEffects.DIG_SPEED);
		uniqueEffects.add(net.minecraft.world.effect.MobEffects.BLINDNESS);
		uniqueEffects.add(net.minecraft.world.effect.MobEffects.WITHER);

		if (uniqueEffects.isEmpty())
			return;

		java.util.List<net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect>> allEffects =
			new java.util.ArrayList<>(uniqueEffects);

		java.util.List<net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect>> positive =
			new java.util.ArrayList<>();
		java.util.List<net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect>> neutral =
			new java.util.ArrayList<>();
		java.util.List<net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect>> negative =
			new java.util.ArrayList<>();

		for (net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect : allEffects) {
			MobEffectCategory category = effect.value().getCategory();
			if (category == MobEffectCategory.BENEFICIAL) {
				positive.add(effect);
			} else if (category == MobEffectCategory.NEUTRAL) {
				neutral.add(effect);
			} else {
				negative.add(effect);
			}
		}

		double roll = entity.getRandom().nextDouble();
		java.util.List<net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect>> pool;
		if (roll < 0.40) {
			pool = positive;
		} else if (roll < 0.65) {
			pool = neutral;
		} else if (roll < 0.75) {
			pool = negative;
		} else {
			pool = allEffects;
		}

		if (pool.isEmpty()) {
			pool = allEffects;
		}

		net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> selected =
			pool.get(entity.getRandom().nextInt(pool.size()));

		if (entity.hasEffect(selected) && entity.getRandom().nextFloat() < 0.5F) {
			java.util.List<net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect>> rerollPool =
				new java.util.ArrayList<>(pool);
			rerollPool.remove(selected);

			if (rerollPool.isEmpty()) {
				rerollPool = new java.util.ArrayList<>(allEffects);
				rerollPool.remove(selected);
			}

			if (!rerollPool.isEmpty()) {
				selected = rerollPool.get(entity.getRandom().nextInt(rerollPool.size()));
			}
		}

		entity.addEffect(new MobEffectInstance(selected, time, 0));
	}
}