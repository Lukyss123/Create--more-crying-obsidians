package net.mcreator.createmorecryingobsidian.init;

import top.theillusivec4.curios.api.type.capability.ICurio;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.CuriosCapability;

import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import net.minecraft.world.item.ItemStack;

import net.mcreator.createmorecryingobsidian.procedures.FlyingRingToolInHandTickProcedure;

public class CreateMoreCryingObsidianModCuriosCompat {
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerItem(CuriosCapability.ITEM, (stack, context) -> new ICurio() {
			@Override
			public ItemStack getStack() {
				return stack;
			}

			@Override
			public void curioTick(SlotContext slotContext) {
				FlyingRingToolInHandTickProcedure.execute(slotContext.entity().level(), slotContext.entity(), stack);
			}
		}, CreateMoreCryingObsidianModItems.FLYING_RING.get());
	}
}