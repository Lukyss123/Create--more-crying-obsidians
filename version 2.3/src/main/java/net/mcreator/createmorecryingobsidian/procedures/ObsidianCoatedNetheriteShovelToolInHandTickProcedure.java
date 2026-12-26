package net.mcreator.createmorecryingobsidian.procedures;

import net.neoforged.neoforge.items.IItemHandlerModifiable;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems;

public class ObsidianCoatedNetheriteShovelToolInHandTickProcedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Obsidian_coated_abilities == false) {
			if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler0
					? _modHandler0.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
					: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
				if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 0) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")) + ""
								+ (" / " + Math.round((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler4
										? _modHandler4.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
										: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")))))),
								true);
				}
			} else if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler9
					? _modHandler9.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
					: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
				if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 0) {
					if (0 == itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + ("10 / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler13
									? _modHandler13.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
									: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses"))))), true);
					} else {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")) + ""
									+ (" / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler20
											? _modHandler20.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
											: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")))))),
									true);
					}
				}
			} else if (!((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler25
					? _modHandler25.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
					: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()
					|| (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler27
							? _modHandler27.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
							: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get())) {
				if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 0) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")) + " / 0"))), true);
				}
			}
		}
	}
}