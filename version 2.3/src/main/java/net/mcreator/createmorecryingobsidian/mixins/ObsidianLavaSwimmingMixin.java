package net.mcreator.createmorecryingobsidian.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.simibubi.create.content.equipment.armor.DivingBootsItem;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import net.mcreator.createmorecryingobsidian.ObsidianDivingHandler;

@Mixin(LivingEntity.class)
public abstract class ObsidianLavaSwimmingMixin extends Entity {
	private ObsidianLavaSwimmingMixin(EntityType<?> type, Level level) {
		super(type, level);
	}

	// Kopie LavaSwimmingMixin z Create: stejné místo vložení, jen místo kontroly
	// "jsou to originální netherite diving boots" kontrolujeme tvůj diving režim
	@Inject(method = "travel(Lnet/minecraft/world/phys/Vec3;)V", slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isInLava()Z")), at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V", shift = Shift.AFTER, ordinal = 0))
	private void createmorecryingobsidian$onLavaTravel(Vec3 travelVector, CallbackInfo ci) {
		if ((Object) this instanceof Player player && ObsidianDivingHandler.isDivingMode(player)) {
			setDeltaMovement(getDeltaMovement().multiply(DivingBootsItem.getMovementMultiplier((LivingEntity) (Object) this)));
		}
	}
}