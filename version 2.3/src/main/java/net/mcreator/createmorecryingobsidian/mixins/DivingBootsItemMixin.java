package net.mcreator.createmorecryingobsidian.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import com.simibubi.create.content.equipment.armor.DivingBootsItem;

import net.mcreator.createmorecryingobsidian.ObsidianDivingHandler;

@Mixin(value = DivingBootsItem.class, remap = false)
public class DivingBootsItemMixin {

    @Inject(method = "getWornItem", at = @At("HEAD"), cancellable = true)
    private static void createmorecryingobsidian$getWornItem(Entity entity, CallbackInfoReturnable<ItemStack> cir) {
        if (entity instanceof Player player && ObsidianDivingHandler.isDivingMode(player)) {
            cir.setReturnValue(player.getItemBySlot(EquipmentSlot.FEET));
        }
    }
}