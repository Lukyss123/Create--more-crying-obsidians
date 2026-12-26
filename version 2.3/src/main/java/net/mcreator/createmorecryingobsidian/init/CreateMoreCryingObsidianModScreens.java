/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import org.joml.Vector3f;
import org.joml.Quaternionf;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.createmorecryingobsidian.client.gui.*;

import net.createmod.ponder.mixin.client.accessor.ScreenAccessor;

@EventBusSubscriber(Dist.CLIENT)
public class CreateMoreCryingObsidianModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(CreateMoreCryingObsidianModMenus.PAGE_1HELP.get(), Page1helpScreen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_ACTIVATOR_GUIPAGE_3.get(), ObsidianActivatorGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OTHER_GUIPAGE_2.get(), OtherGuipage2Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_COATED_INGOT_GUIPAGE_3.get(), ObsidianCoatedIngotGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.COLORFUL_OBSIDIAN_DUSTS_GUIPAGE_3.get(), ColorfulObsidianDustsGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_STAFF_GUIPAGE_3.get(), ObsidianStaffGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_BREAKER_GUIPAGE_3.get(), ObsidianBreakerGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.CRACKED_OBSIDIAN_GUIPAGE_3.get(), CrackedObsidianGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_UPGRADE_GUIPAGE_3.get(), ObsidianUpgradeGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_CORE_GUIPAGE_3.get(), ObsidianCoreGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.BETTER_SLOW_FALLING_GUIPAGE_3.get(), BetterSlowFallingGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_COATED_NETHERITE_TOOLS_GUIPAGE_2.get(), ObsidianCoatedNetheriteToolsGuipage2Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.WHAT_DO_YOU_MEAN_BOTTOM_RIGHT_SLOT_OF_INVENTORY_GUIPAGE_3.get(), WhatDoYouMeanBottomRightSlotOfInventoryGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_COATED_NETHERITE_PICKAXE_GUIPAGE_3.get(), ObsidianCoatedNetheritePickaxeGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_COATED_NETHERITE_SWORD_GUIPAGE_3.get(), ObsidianCoatedNetheriteSwordGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_COATED_NETHERITE_AXE_GUIPAGE_3.get(), ObsidianCoatedNetheriteAxeGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_COATED_NETHERITE_SHOWEL_GUIPAGE_3.get(), ObsidianCoatedNetheriteShowelGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_COATED_NETHERITE_HOE_GUIPAGE_3.get(), ObsidianCoatedNetheriteHoeGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.OBSIDIAN_WALKERS_GUIPAGE_3.get(), ObsidianWalkersGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.BLAZE_BLADE_GUIPAGE_3.get(), BlazeBladeGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.HEAVY_SHIELD_GUIPAGE_3.get(), HeavyShieldGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.BROKEN_SWORD_GUIPAGE_3.get(), BrokenSwordGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.REINFORCED_CALCULATOR.get(), ReinforcedCalculatorScreen::new);
		event.register(CreateMoreCryingObsidianModMenus.REINFORCED_CRYING_OBSIDIAN_LAUNCHER_GUIPAGE_3.get(), ReinforcedCryingObsidianLauncherGuipage3Screen::new);
		event.register(CreateMoreCryingObsidianModMenus.COLORFUL_BARREL_GUI.get(), ColorfulBarrelGuiScreen::new);
		event.register(CreateMoreCryingObsidianModMenus.COLORFUL_BARREL_GUID.get(), ColorfulBarrelGuidScreen::new);
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}

	public static void renderEntityInInventoryFollowsAngle(GuiGraphics guiGraphics, int x, int y, int scale, float angleXComponent, float angleYComponent, LivingEntity entity) {
		Quaternionf pose = new Quaternionf().rotateZ((float) Math.PI);
		Quaternionf cameraOrientation = new Quaternionf().rotateX(angleYComponent * 20 * ((float) Math.PI / 180F));
		pose.mul(cameraOrientation);
		float f2 = entity.yBodyRot;
		float f3 = entity.getYRot();
		float f4 = entity.getXRot();
		float f5 = entity.yHeadRotO;
		float f6 = entity.yHeadRot;
		entity.yBodyRot = 180.0F + angleXComponent * 20.0F;
		entity.setYRot(180.0F + angleXComponent * 40.0F);
		entity.setXRot(-angleYComponent * 20.0F);
		entity.yHeadRot = entity.getYRot();
		entity.yHeadRotO = entity.getYRot();
		InventoryScreen.renderEntityInInventory(guiGraphics, x, y, scale, new Vector3f(0, 0, 0), pose, cameraOrientation, entity);
		entity.yBodyRot = f2;
		entity.setYRot(f3);
		entity.setXRot(f4);
		entity.yHeadRotO = f5;
		entity.yHeadRot = f6;
	}
}