package net.mcreator.createmorecryingobsidian.procedures;

import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.fml.util.ObfuscationReflectionHelper;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.monster.Guardian;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

@EventBusSubscriber
public class StunOnEffectActiveTickProcedure {
    private static final String STUN_KEY = "cmco_stun";

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;
        if (entity instanceof LivingEntity _livStun) {
            _livStun.stopUsingItem();
        }
        if (entity instanceof Mob _mob && !_mob.level().isClientSide()) {
            _mob.getPersistentData().putLong(STUN_KEY, _mob.level().getGameTime());
            _mob.setTarget(null);
            _mob.getBrain().eraseMemory(MemoryModuleType.ATTACK_TARGET);
        }
    }

    private static boolean isStunned(Entity entity) {
        return entity.getPersistentData().contains(STUN_KEY) && entity.level().getGameTime() - entity.getPersistentData().getLong(STUN_KEY) <= 5;
    }

    @SubscribeEvent
    public static void onVisibility(LivingEvent.LivingVisibilityEvent event) {
        if (event.getLookingEntity() != null && isStunned(event.getLookingEntity())) {
            event.modifyVisibility(0);
        }
    }

    @SubscribeEvent
    public static void onChangeTarget(LivingChangeTargetEvent event) {
        if (event.getNewAboutToBeSetTarget() != null && isStunned(event.getEntity())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void beforeEntityTick(EntityTickEvent.Pre event) {
        Entity entity = event.getEntity();
        if (entity.level().isClientSide() || !isStunned(entity))
            return;
        if (entity instanceof Creeper _creeper && !_creeper.isIgnited()) {
            _creeper.setSwellDir(-1);
            ObfuscationReflectionHelper.setPrivateValue(Creeper.class, _creeper, 0, "swell");
        }
        if (entity instanceof Guardian _guardian && !_guardian.isInWater()) {
            _guardian.setOnGround(false);
        }
    }
}