package net.mcreator.createmorecryingobsidian.procedures;

import net.neoforged.neoforge.items.IItemHandlerModifiable;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.BlockPos;

import net.mcreator.createmorecryingobsidian.network.CreateMoreCryingObsidianModVariables;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModItems;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class ObsidiancoatednetheritepickaxeBlockDestroyedWithToolProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).Obsidian_coated_abilities == false) {
			if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses") == 0) {
				if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler2
						? _modHandler2.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
						: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
					if (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler) {
						ItemStack _setstack = new ItemStack(CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()).copy();
						_setstack.setCount((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler4
								? _modHandler4.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
								: ItemStack.EMPTY).getCount() - 1);
						_modHandler.setStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot, _setstack);
					}
					{
						final String _tagName = "pickaxe_uses";
						final double _tagValue = 1;
						CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
					}
				}
				if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler9
						? _modHandler9.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
						: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
					if (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler) {
						ItemStack _setstack = new ItemStack(CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()).copy();
						_setstack.setCount((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler11
								? _modHandler11.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
								: ItemStack.EMPTY).getCount() - 1);
						_modHandler.setStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot, _setstack);
					}
					{
						final String _tagName = "pickaxe_uses";
						final double _tagValue = 10;
						CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
					}
				}
			}
			if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses") > 0) {
				if (!(itemstack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH)) != 0) && !((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.ANCIENT_DEBRIS)
						&& ((world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(ResourceLocation.parse("minecraft:ores")))
								|| (world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(ResourceLocation.parse("c:ores"))))) {
					{
						final String _tagName = "pickaxe_uses";
						final double _tagValue = (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses") - 1);
						CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
					}
					{
						final String _tagName = "oredes";
						final String _tagValue = (BuiltInRegistries.BLOCK.getKey((world.getBlockState(BlockPos.containing(x, y, z))).getBlock()).toString());
						CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putString(_tagName, _tagValue));
					}
					if (Math.random() < 0.5) {
						CreateMoreCryingObsidianMod.queueServerWork((int) 0.01, () -> {
							world.setBlock(BlockPos.containing(x, y, z),
									BuiltInRegistries.BLOCK.get(ResourceLocation.parse(((itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getString("oredes"))).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState(),
									3);
							{
								final String _tagName = "oredes";
								final String _tagValue = (BuiltInRegistries.BLOCK.getKey(Blocks.AIR).toString());
								CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putString(_tagName, _tagValue));
							}
						});
					}
				} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.ANCIENT_DEBRIS) {
					{
						final String _tagName = "pickaxe_uses";
						final double _tagValue = (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses") - 1);
						CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
					}
					if (Math.random() < 0.25) {
						if (world instanceof ServerLevel _level) {
							ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(Items.NETHERITE_SCRAP));
							entityToSpawn.setPickUpDelay(10);
							_level.addFreshEntity(entityToSpawn);
						}
					}
				}
			}
			if (entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).timer_uses == 1) {
				if (itemstack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH)) != 0) {
					if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler51
							? _modHandler51.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
							: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + ""
									+ (" / " + Math.round((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler55
											? _modHandler55.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
											: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")))))),
									true);
					} else if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler60
							? _modHandler60.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
							: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + ""
									+ (" / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler64
											? _modHandler64.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
											: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")))))),
									true);
					} else if (!((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler69
							? _modHandler69.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
							: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()
							|| (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler71
									? _modHandler71.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
									: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get())) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + " / 0"))), true);
					}
				} else {
					if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler76
							? _modHandler76.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
							: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(1 + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + ""
									+ (" / " + Math.round((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler80
											? _modHandler80.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
											: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")))))),
									true);
					} else if ((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler85
							? _modHandler85.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
							: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get()) {
						if (0 == itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) {
							if (entity instanceof Player _player && !_player.level().isClientSide())
								_player.displayClientMessage(Component.literal(("Number of uses: " + ("10 / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler89
										? _modHandler89.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
										: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses"))))), true);
						} else {
							if (entity instanceof Player _player && !_player.level().isClientSide())
								_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + ""
										+ (" / " + Math.round(10 * (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler96
												? _modHandler96.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
												: ItemStack.EMPTY).getCount() + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")))))),
										true);
						}
					} else if (!((entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler101
							? _modHandler101.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
							: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get()
							|| (entity.getCapability(Capabilities.ItemHandler.ENTITY, null) instanceof IItemHandlerModifiable _modHandler103
									? _modHandler103.getStackInSlot((int) entity.getData(CreateMoreCryingObsidianModVariables.PLAYER_VARIABLES).magical_slot).copy()
									: ItemStack.EMPTY).getItem() == CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get())) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal(("Number of uses: " + (Math.round(1 + itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("pickaxe_uses")) + " / 0"))), true);
					}
				}
			}
		}
	}
}