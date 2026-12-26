/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

import net.mcreator.createmorecryingobsidian.fluid.SuspiciousStewFluid;
import net.mcreator.createmorecryingobsidian.fluid.RabbitsStewFluid;
import net.mcreator.createmorecryingobsidian.fluid.PowderSnowFluid;
import net.mcreator.createmorecryingobsidian.fluid.MushroomStewFluid;
import net.mcreator.createmorecryingobsidian.fluid.BeetrootSoupFluid;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class CreateMoreCryingObsidianModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, CreateMoreCryingObsidianMod.MODID);
	public static final DeferredHolder<Fluid, FlowingFluid> POWDER_SNOW = REGISTRY.register("powder_snow", PowderSnowFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_POWDER_SNOW = REGISTRY.register("flowing_powder_snow", PowderSnowFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> BEETROOT_SOUP = REGISTRY.register("beetroot_soup", BeetrootSoupFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_BEETROOT_SOUP = REGISTRY.register("flowing_beetroot_soup", BeetrootSoupFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> MUSHROOM_STEW = REGISTRY.register("mushroom_stew", MushroomStewFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_MUSHROOM_STEW = REGISTRY.register("flowing_mushroom_stew", MushroomStewFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> RABBITS_STEW = REGISTRY.register("rabbits_stew", RabbitsStewFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_RABBITS_STEW = REGISTRY.register("flowing_rabbits_stew", RabbitsStewFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> SUSPICIOUS_STEW = REGISTRY.register("suspicious_stew", SuspiciousStewFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_SUSPICIOUS_STEW = REGISTRY.register("flowing_suspicious_stew", SuspiciousStewFluid.Flowing::new);

	@EventBusSubscriber(Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(POWDER_SNOW.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_POWDER_SNOW.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(BEETROOT_SOUP.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_BEETROOT_SOUP.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(MUSHROOM_STEW.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_MUSHROOM_STEW.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(RABBITS_STEW.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_RABBITS_STEW.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(SUSPICIOUS_STEW.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_SUSPICIOUS_STEW.get(), RenderType.translucent());
		}
	}
}