/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.createmorecryingobsidian.client.particle.WitherHeartParticle;
import net.mcreator.createmorecryingobsidian.client.particle.EmptyParticleParticle;

@EventBusSubscriber(Dist.CLIENT)
public class CreateMoreCryingObsidianModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(CreateMoreCryingObsidianModParticleTypes.WITHER_HEART.get(), WitherHeartParticle::provider);
		event.registerSpriteSet(CreateMoreCryingObsidianModParticleTypes.EMPTY_PARTICLE.get(), EmptyParticleParticle::provider);
	}
}