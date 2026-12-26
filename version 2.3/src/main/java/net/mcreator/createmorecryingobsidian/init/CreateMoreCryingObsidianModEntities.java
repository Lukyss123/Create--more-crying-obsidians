/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;

import net.mcreator.createmorecryingobsidian.entity.CogguientityEntity;
import net.mcreator.createmorecryingobsidian.entity.Cogguientity3Entity;
import net.mcreator.createmorecryingobsidian.entity.Cogguientity2Entity;
import net.mcreator.createmorecryingobsidian.entity.CoatedAxeEntityEntity;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

@EventBusSubscriber
public class CreateMoreCryingObsidianModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, CreateMoreCryingObsidianMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<CogguientityEntity>> COGGUIENTITY = register("cogguientity",
			EntityType.Builder.<CogguientityEntity>of(CogguientityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(0).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Cogguientity2Entity>> COGGUIENTITY_2 = register("cogguientity_2",
			EntityType.Builder.<Cogguientity2Entity>of(Cogguientity2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(0).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Cogguientity3Entity>> COGGUIENTITY_3 = register("cogguientity_3",
			EntityType.Builder.<Cogguientity3Entity>of(Cogguientity3Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(0).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CoatedAxeEntityEntity>> COATED_AXE_ENTITY = register("coated_axe_entity",
			EntityType.Builder.<CoatedAxeEntityEntity>of(CoatedAxeEntityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(3f, 1.7f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		CogguientityEntity.init(event);
		Cogguientity2Entity.init(event);
		Cogguientity3Entity.init(event);
		CoatedAxeEntityEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(COGGUIENTITY.get(), CogguientityEntity.createAttributes().build());
		event.put(COGGUIENTITY_2.get(), Cogguientity2Entity.createAttributes().build());
		event.put(COGGUIENTITY_3.get(), Cogguientity3Entity.createAttributes().build());
		event.put(COATED_AXE_ENTITY.get(), CoatedAxeEntityEntity.createAttributes().build());
	}
}