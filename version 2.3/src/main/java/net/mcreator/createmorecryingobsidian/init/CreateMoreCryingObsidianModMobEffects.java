/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.createmorecryingobsidian.procedures.WitheringStage3EffectExpiresProcedure;
import net.mcreator.createmorecryingobsidian.procedures.WitheringStage2EffectExpiresProcedure;
import net.mcreator.createmorecryingobsidian.procedures.WitheringStage1EffectExpiresProcedure;
import net.mcreator.createmorecryingobsidian.procedures.StunEffectExpiresProcedure;
import net.mcreator.createmorecryingobsidian.procedures.LightWeightedEffectExpiresProcedure;
import net.mcreator.createmorecryingobsidian.potion.*;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

@EventBusSubscriber
public class CreateMoreCryingObsidianModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, CreateMoreCryingObsidianMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> BOOTSEND = REGISTRY.register("bootsend", BootsendMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> BETTER_SLOW_FALLING_EF = REGISTRY.register("better_slow_falling_ef", BetterSlowFallingEfMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> CRYING_LAUNCH = REGISTRY.register("crying_launch", CryingLaunchMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> STUN = REGISTRY.register("stun", StunMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> STUN_COUNTER = REGISTRY.register("stun_counter", StunCounterMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> COOLDOWNSTUN = REGISTRY.register("cooldownstun", CooldownstunMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> LIGHT_WEIGHTED = REGISTRY.register("light_weighted", LightWeightedMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> RANDOM_STEW = REGISTRY.register("random_stew", RandomStewMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> WITHERING_STAGE_1 = REGISTRY.register("withering_stage_1", WitheringStage1MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> WITHERING_STAGE_2 = REGISTRY.register("withering_stage_2", WitheringStage2MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> WITHERING_STAGE_3 = REGISTRY.register("withering_stage_3", WitheringStage3MobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> WITHERING_CONTROL = REGISTRY.register("withering_control", WitheringControlMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> REVIVING = REGISTRY.register("reviving", RevivingMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> SHIELD_IN_HAND = REGISTRY.register("shield_in_hand", ShieldInHandMobEffect::new);

	@SubscribeEvent
	public static void onEffectRemoved(MobEffectEvent.Remove event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	@SubscribeEvent
	public static void onEffectExpired(MobEffectEvent.Expired event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	private static void expireEffects(Entity entity, MobEffectInstance effectInstance) {
		if (effectInstance.getEffect().is(STUN)) {
			StunEffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(LIGHT_WEIGHTED)) {
			LightWeightedEffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(WITHERING_STAGE_1)) {
			WitheringStage1EffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(WITHERING_STAGE_2)) {
			WitheringStage2EffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(WITHERING_STAGE_3)) {
			WitheringStage3EffectExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		}
	}
}