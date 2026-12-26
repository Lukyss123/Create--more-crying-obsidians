/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.FluidType;

import net.mcreator.createmorecryingobsidian.fluid.types.SuspiciousStewFluidType;
import net.mcreator.createmorecryingobsidian.fluid.types.RabbitsStewFluidType;
import net.mcreator.createmorecryingobsidian.fluid.types.PowderSnowFluidType;
import net.mcreator.createmorecryingobsidian.fluid.types.MushroomStewFluidType;
import net.mcreator.createmorecryingobsidian.fluid.types.BeetrootSoupFluidType;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class CreateMoreCryingObsidianModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, CreateMoreCryingObsidianMod.MODID);
	public static final DeferredHolder<FluidType, FluidType> POWDER_SNOW_TYPE = REGISTRY.register("powder_snow", PowderSnowFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> BEETROOT_SOUP_TYPE = REGISTRY.register("beetroot_soup", BeetrootSoupFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> MUSHROOM_STEW_TYPE = REGISTRY.register("mushroom_stew", MushroomStewFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> RABBITS_STEW_TYPE = REGISTRY.register("rabbits_stew", RabbitsStewFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> SUSPICIOUS_STEW_TYPE = REGISTRY.register("suspicious_stew", SuspiciousStewFluidType::new);
}