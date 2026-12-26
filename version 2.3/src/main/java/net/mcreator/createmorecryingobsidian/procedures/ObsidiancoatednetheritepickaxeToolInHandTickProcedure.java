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

public class ObsidiancoatednetheritepickaxeToolInHandTickProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Obsidian_coated_abilities == false) {
			if (itemstack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH)) != 0) {
				if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler2
						? _modHandler2.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
						: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + ""
								+ (" / " + Math.round((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler6
										? _modHandler6.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
										: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")))))),
								true);
				} else if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler11
						? _modHandler11.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
						: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + ""
								+ (" / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler15
										? _modHandler15.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
										: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")))))),
								true);
				} else if (!((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler20
						? _modHandler20.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
						: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()
						|| (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler22
								? _modHandler22.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
								: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get())) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + " / 0"))), true);
				}
			} else {
				if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler27
						? _modHandler27.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
						: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + ""
								+ (" / " + Math.round((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler31
										? _modHandler31.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
										: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")))))),
								true);
				} else if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler36
						? _modHandler36.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
						: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
					if (0 == itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + ("10 / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler40
									? _modHandler40.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
									: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses"))))), true);
					} else {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + ""
									+ (" / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler47
											? _modHandler47.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
											: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")))))),
									true);
					}
				} else if (!((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler52
						? _modHandler52.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
						: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()
						|| (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler54
								? _modHandler54.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
								: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get())) {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + " / 0"))), true);
				}
			}
		}
	}
}