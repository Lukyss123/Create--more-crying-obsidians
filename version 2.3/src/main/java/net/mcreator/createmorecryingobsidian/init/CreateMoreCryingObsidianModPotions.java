/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.registries.Registries;

import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class CreateMoreCryingObsidianModPotions {
	public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(Registries.POTION, CreateMoreCryingObsidianMod.MODID);
	public static final DeferredHolder<Potion, Potion> BETTER_SLOW_FALLING = REGISTRY.register("better_slow_falling", () -> new Potion(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.BETTER_SLOW_FALLING_EF, 1800, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> BETTER_SLOW_FALLING_LONG = REGISTRY.register("better_slow_falling_long",
			() -> new Potion(new MobEffectInstance(CreateMoreCryingObsidianModMobEffects.BETTER_SLOW_FALLING_EF, 4800, 0, false, true)));
}