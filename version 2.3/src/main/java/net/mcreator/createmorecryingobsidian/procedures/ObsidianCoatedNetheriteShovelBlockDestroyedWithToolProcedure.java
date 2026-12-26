package net.mcreator.createmorecryingobsidian.procedures;

import net.neoforged.neoforge.items.IItemHandlerModifiable;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems;

public class ObsidianCoatedNetheriteShovelBlockDestroyedWithToolProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Obsidian_coated_abilities == false) {
			if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses") == 0) {
				if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler2
						? _modHandler2.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
						: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
					if (Math.random() > (itemstack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING)) != 0
							? itemstack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING)) * 0.1 + 0.5
							: 0.5)) {
						if (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler) {
							ItemStack _setstack = new ItemStack(CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()).copy();
							_setstack.setCount((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler8
									? _modHandler8.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
									: ItemStack.EMPTY).getCount() - 1);
							_modHandler.setStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot, _setstack);
						}
					}
					{
						final String _tagName = "shovel_uses";
						final double _tagValue = 1;
						CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
					}
				}
				if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler13
						? _modHandler13.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
						: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
					if (Math.random() > (itemstack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING)) != 0
							? itemstack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING)) * 0.1 + 0.5
							: 0.5)) {
						if (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler) {
							ItemStack _setstack = new ItemStack(CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()).copy();
							_setstack.setCount((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler19
									? _modHandler19.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
									: ItemStack.EMPTY).getCount() - 1);
							_modHandler.setStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot, _setstack);
						}
					}
					{
						final String _tagName = "shovel_uses";
						final double _tagValue = 10;
						CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
					}
				}
			}
			if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler24
					? _modHandler24.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
					: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
				if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 1) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")) + ""
								+ (" / " + Math.round((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler28
										? _modHandler28.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
										: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")))))),
								true);
				}
			} else if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler33
					? _modHandler33.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
					: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
				if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 1) {
					if (0 == itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + ("10 / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler37
									? _modHandler37.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
									: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses"))))), true);
					} else {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")) + ""
									+ (" / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler44
											? _modHandler44.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
											: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")))))),
									true);
					}
				}
			} else if (!((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler49
					? _modHandler49.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
					: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()
					|| (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler51
							? _modHandler51.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
							: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get())) {
				if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 1) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("shovel_uses")) + " / 0"))), true);
				}
			}
		}
	}
}