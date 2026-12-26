package net.mcreator.createmorecryingobsidian.procedures;

import net.neoforged.neoforge.items.IItemHandlerModifiable;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems;

public class ObsidianSwordToolInHandTick2Procedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		String color = "";
		if (0 == entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses) {
			if (1 >= (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)) {
				color = "\u00A72";
			} else if (3 >= (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)) {
				if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_heal") >= 1) {
					color = "\u00A72";
				} else {
					color = "\u00A76";
				}
			} else if (5 >= (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)) {
				if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_heal") >= 3) {
					color = "\u00A72";
				} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_heal") == 2) {
					color = "\u00A76";
				} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_heal") == 1) {
					color = "\u00A7c";
				} else {
					color = "";
				}
			} else if (10 >= (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)) {
				if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_heal") >= 6) {
					color = "\u00A72";
				} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_heal") == 5) {
					color = "\u00A76";
				} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_heal") == 4) {
					color = "\u00A7c";
				} else {
					color = "";
				}
			} else {
				if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_heal") == 9) {
					color = "\u00A72";
				} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_heal") == 8) {
					color = "\u00A76";
				} else if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_heal") == 7) {
					color = "\u00A7c";
				} else {
					color = "";
				}
			}
			if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler24
					? _modHandler24.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
					: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal((color + ""
							+ (color + ""
									+ ("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_uses")) + ""
											+ (" / " + Math.round((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler28
													? _modHandler28.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
													: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_uses")))))))),
							true);
			} else if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler33
					? _modHandler33.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
					: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
				if (0 == itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_uses")) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal((color + ""
								+ ("Number of uses: " + ("10 / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler37
										? _modHandler37.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
										: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_uses")))))),
								true);
				} else {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal((color + ""
								+ ("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_uses")) + ""
										+ (" / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler44
												? _modHandler44.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
												: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_uses"))))))),
								true);
				}
			} else if (!((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler49
					? _modHandler49.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
					: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()
					|| (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler51
							? _modHandler51.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
							: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get())) {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal((color + "" + (color + "" + ("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("sword_uses")) + " / 0"))))),
							true);
			}
		}
	}
}