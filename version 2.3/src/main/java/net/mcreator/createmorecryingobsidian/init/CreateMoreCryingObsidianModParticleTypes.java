/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class CreateMoreCryingObsidianModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, CreateMoreCryingObsidianMod.MODID);
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> WITHER_HEART = REGISTRY.register("wither_heart", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> EMPTY_PARTICLE = REGISTRY.register("empty_particle", () -> new SimpleParticleType(false));
}