/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;

import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.registries.Registries;
import net.minecraft.client.Minecraft;

import net.mcreator.createmorecryingobsidian.world.inventory.*;
import net.mcreator.createmorecryingobsidian.network.MenuStateUpdateMessage;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

import java.util.Map;

public class CreateMoreCryingObsidianModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, CreateMoreCryingObsidianMod.MODID);
	public static final DeferredHolder<MenuType<?>, MenuType<Page1helpMenu>> PAGE_1HELP = REGISTRY.register("page_1help", () -> IMenuTypeExtension.create(Page1helpMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianActivatorGuipage3Menu>> OBSIDIAN_ACTIVATOR_GUIPAGE_3 = REGISTRY.register("obsidian_activator_guipage_3", () -> IMenuTypeExtension.create(ObsidianActivatorGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<OtherGuipage2Menu>> OTHER_GUIPAGE_2 = REGISTRY.register("other_guipage_2", () -> IMenuTypeExtension.create(OtherGuipage2Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianCoatedIngotGuipage3Menu>> OBSIDIAN_COATED_INGOT_GUIPAGE_3 = REGISTRY.register("obsidian_coated_ingot_guipage_3",
			() -> IMenuTypeExtension.create(ObsidianCoatedIngotGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ColorfulObsidianDustsGuipage3Menu>> COLORFUL_OBSIDIAN_DUSTS_GUIPAGE_3 = REGISTRY.register("colorful_obsidian_dusts_guipage_3",
			() -> IMenuTypeExtension.create(ColorfulObsidianDustsGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianStaffGuipage3Menu>> OBSIDIAN_STAFF_GUIPAGE_3 = REGISTRY.register("obsidian_staff_guipage_3", () -> IMenuTypeExtension.create(ObsidianStaffGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianBreakerGuipage3Menu>> OBSIDIAN_BREAKER_GUIPAGE_3 = REGISTRY.register("obsidian_breaker_guipage_3", () -> IMenuTypeExtension.create(ObsidianBreakerGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<CrackedObsidianGuipage3Menu>> CRACKED_OBSIDIAN_GUIPAGE_3 = REGISTRY.register("cracked_obsidian_guipage_3", () -> IMenuTypeExtension.create(CrackedObsidianGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianUpgradeGuipage3Menu>> OBSIDIAN_UPGRADE_GUIPAGE_3 = REGISTRY.register("obsidian_upgrade_guipage_3", () -> IMenuTypeExtension.create(ObsidianUpgradeGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianCoreGuipage3Menu>> OBSIDIAN_CORE_GUIPAGE_3 = REGISTRY.register("obsidian_core_guipage_3", () -> IMenuTypeExtension.create(ObsidianCoreGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<BetterSlowFallingGuipage3Menu>> BETTER_SLOW_FALLING_GUIPAGE_3 = REGISTRY.register("better_slow_falling_guipage_3", () -> IMenuTypeExtension.create(BetterSlowFallingGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianCoatedNetheriteToolsGuipage2Menu>> OBSIDIAN_COATED_NETHERITE_TOOLS_GUIPAGE_2 = REGISTRY.register("obsidian_coated_netherite_tools_guipage_2",
			() -> IMenuTypeExtension.create(ObsidianCoatedNetheriteToolsGuipage2Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<WhatDoYouMeanBottomRightSlotOfInventoryGuipage3Menu>> WHAT_DO_YOU_MEAN_BOTTOM_RIGHT_SLOT_OF_INVENTORY_GUIPAGE_3 = REGISTRY
			.register("what_do_you_mean_bottom_right_slot_of_inventory_guipage_3", () -> IMenuTypeExtension.create(WhatDoYouMeanBottomRightSlotOfInventoryGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianCoatedNetheritePickaxeGuipage3Menu>> OBSIDIAN_COATED_NETHERITE_PICKAXE_GUIPAGE_3 = REGISTRY.register("obsidian_coated_netherite_pickaxe_guipage_3",
			() -> IMenuTypeExtension.create(ObsidianCoatedNetheritePickaxeGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianCoatedNetheriteSwordGuipage3Menu>> OBSIDIAN_COATED_NETHERITE_SWORD_GUIPAGE_3 = REGISTRY.register("obsidian_coated_netherite_sword_guipage_3",
			() -> IMenuTypeExtension.create(ObsidianCoatedNetheriteSwordGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianCoatedNetheriteAxeGuipage3Menu>> OBSIDIAN_COATED_NETHERITE_AXE_GUIPAGE_3 = REGISTRY.register("obsidian_coated_netherite_axe_guipage_3",
			() -> IMenuTypeExtension.create(ObsidianCoatedNetheriteAxeGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianCoatedNetheriteShowelGuipage3Menu>> OBSIDIAN_COATED_NETHERITE_SHOWEL_GUIPAGE_3 = REGISTRY.register("obsidian_coated_netherite_showel_guipage_3",
			() -> IMenuTypeExtension.create(ObsidianCoatedNetheriteShowelGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianCoatedNetheriteHoeGuipage3Menu>> OBSIDIAN_COATED_NETHERITE_HOE_GUIPAGE_3 = REGISTRY.register("obsidian_coated_netherite_hoe_guipage_3",
			() -> IMenuTypeExtension.create(ObsidianCoatedNetheriteHoeGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ObsidianWalkersGuipage3Menu>> OBSIDIAN_WALKERS_GUIPAGE_3 = REGISTRY.register("obsidian_walkers_guipage_3", () -> IMenuTypeExtension.create(ObsidianWalkersGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<BlazeBladeGuipage3Menu>> BLAZE_BLADE_GUIPAGE_3 = REGISTRY.register("blaze_blade_guipage_3", () -> IMenuTypeExtension.create(BlazeBladeGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<HeavyShieldGuipage3Menu>> HEAVY_SHIELD_GUIPAGE_3 = REGISTRY.register("heavy_shield_guipage_3", () -> IMenuTypeExtension.create(HeavyShieldGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<BrokenSwordGuipage3Menu>> BROKEN_SWORD_GUIPAGE_3 = REGISTRY.register("broken_sword_guipage_3", () -> IMenuTypeExtension.create(BrokenSwordGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ReinforcedCalculatorMenu>> REINFORCED_CALCULATOR = REGISTRY.register("reinforced_calculator", () -> IMenuTypeExtension.create(ReinforcedCalculatorMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ReinforcedCryingObsidianLauncherGuipage3Menu>> REINFORCED_CRYING_OBSIDIAN_LAUNCHER_GUIPAGE_3 = REGISTRY.register("reinforced_crying_obsidian_launcher_guipage_3",
			() -> IMenuTypeExtension.create(ReinforcedCryingObsidianLauncherGuipage3Menu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ColorfulBarrelGuiMenu>> COLORFUL_BARREL_GUI = REGISTRY.register("colorful_barrel_gui", () -> IMenuTypeExtension.create(ColorfulBarrelGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ColorfulBarrelGuidMenu>> COLORFUL_BARREL_GUID = REGISTRY.register("colorful_barrel_guid", () -> IMenuTypeExtension.create(ColorfulBarrelGuidMenu::new));

	public interface MenuAccessor {
		Map<String, Object> getMenuState();

		Map<Integer, Slot> getSlots();

		default void sendMenuStateUpdate(Player player, int elementType, String name, Object elementState, boolean needClientUpdate) {
			getMenuState().put(elementType + ":" + name, elementState);
			if (player instanceof ServerPlayer serverPlayer) {
				PacketDistributor.sendToPlayer(serverPlayer, new MenuStateUpdateMessage(elementType, name, elementState));
			} else if (player.level().isClientSide) {
				if (Minecraft.getInstance().screen instanceof CreateMoreCryingObsidianModScreens.ScreenAccessor accessor && needClientUpdate)
					accessor.updateMenuState(elementType, name, elementState);
				PacketDistributor.sendToServer(new MenuStateUpdateMessage(elementType, name, elementState));
			}
		}

		default <T> T getMenuState(int elementType, String name, T defaultValue) {
			try {
				return (T) getMenuState().getOrDefault(elementType + ":" + name, defaultValue);
			} catch (ClassCastException e) {
				return defaultValue;
			}
		}
	}
}