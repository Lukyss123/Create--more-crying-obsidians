/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.createmorecryingobsidian.block.entity.*;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

@EventBusSubscriber
public class CreateMoreCryingObsidianModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, CreateMoreCryingObsidianMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Crackedobsidianstage1BlockEntity>> CRACKEDOBSIDIANSTAGE_1 = register("crackedobsidianstage_1", CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1,
			Crackedobsidianstage1BlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Crackedobsidianstage2BlockEntity>> CRACKEDOBSIDIANSTAGE_2 = register("crackedobsidianstage_2", CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_2,
			Crackedobsidianstage2BlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Crackedobsidianstage3BlockEntity>> CRACKEDOBSIDIANSTAGE_3 = register("crackedobsidianstage_3", CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_3,
			Crackedobsidianstage3BlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Crackedobsidianstage1nolavaBlockEntity>> CRACKEDOBSIDIANSTAGE_1NOLAVA = register("crackedobsidianstage_1nolava",
			CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_1NOLAVA, Crackedobsidianstage1nolavaBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Crackedobsidianstage2nolavaBlockEntity>> CRACKEDOBSIDIANSTAGE_2NOLAVA = register("crackedobsidianstage_2nolava",
			CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_2NOLAVA, Crackedobsidianstage2nolavaBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Crackedobsidianstage3nolavaBlockEntity>> CRACKEDOBSIDIANSTAGE_3NOLAVA = register("crackedobsidianstage_3nolava",
			CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANSTAGE_3NOLAVA, Crackedobsidianstage3nolavaBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedObsidianBlockEntity>> REINFORCED_OBSIDIAN = register("reinforced_obsidian", CreateMoreCryingObsidianModBlocks.REINFORCED_OBSIDIAN,
			ReinforcedObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedColorfulCryingObsidianBlockEntity>> REINFORCED_COLORFUL_CRYING_OBSIDIAN = register("reinforced_colorful_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_COLORFUL_CRYING_OBSIDIAN, ReinforcedColorfulCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWhiteCryingObsidianBlockEntity>> REINFORCED_WHITE_CRYING_OBSIDIAN = register("reinforced_white_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WHITE_CRYING_OBSIDIAN, ReinforcedWhiteCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedLightGrayCryingObsidianBlockEntity>> REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN = register("reinforced_light_gray_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN, ReinforcedLightGrayCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedGrayCryingObsidianBlockEntity>> REINFORCED_GRAY_CRYING_OBSIDIAN = register("reinforced_gray_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_GRAY_CRYING_OBSIDIAN, ReinforcedGrayCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedBrownCryingObsidianBlockEntity>> REINFORCED_BROWN_CRYING_OBSIDIAN = register("reinforced_brown_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_BROWN_CRYING_OBSIDIAN, ReinforcedBrownCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedRedCryingObsidianBlockEntity>> REINFORCED_RED_CRYING_OBSIDIAN = register("reinforced_red_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_RED_CRYING_OBSIDIAN, ReinforcedRedCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedOrangeCryingObsidianBlockEntity>> REINFORCED_ORANGE_CRYING_OBSIDIAN = register("reinforced_orange_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ORANGE_CRYING_OBSIDIAN, ReinforcedOrangeCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedYellowCryingObsidianBlockEntity>> REINFORCED_YELLOW_CRYING_OBSIDIAN = register("reinforced_yellow_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_YELLOW_CRYING_OBSIDIAN, ReinforcedYellowCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedLimeCryingObsidianBlockEntity>> REINFORCED_LIME_CRYING_OBSIDIAN = register("reinforced_lime_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_LIME_CRYING_OBSIDIAN, ReinforcedLimeCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedGreenCryingObsidianBlockEntity>> REINFORCED_GREEN_CRYING_OBSIDIAN = register("reinforced_green_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_GREEN_CRYING_OBSIDIAN, ReinforcedGreenCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedCyanCryingObsidianBlockEntity>> REINFORCED_CYAN_CRYING_OBSIDIAN = register("reinforced_cyan_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_CYAN_CRYING_OBSIDIAN, ReinforcedCyanCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedLightBlueCryingObsidianBlockEntity>> REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN = register("reinforced_light_blue_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN, ReinforcedLightBlueCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedBlueCryingObsidianBlockEntity>> REINFORCED_BLUE_CRYING_OBSIDIAN = register("reinforced_blue_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_BLUE_CRYING_OBSIDIAN, ReinforcedBlueCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedCryingObsidianBlockEntity>> REINFORCED_CRYING_OBSIDIAN = register("reinforced_crying_obsidian", CreateMoreCryingObsidianModBlocks.REINFORCED_CRYING_OBSIDIAN,
			ReinforcedCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedMagentaCryingObsidianBlockEntity>> REINFORCED_MAGENTA_CRYING_OBSIDIAN = register("reinforced_magenta_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_MAGENTA_CRYING_OBSIDIAN, ReinforcedMagentaCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedPinkCryingObsidianBlockEntity>> REINFORCED_PINK_CRYING_OBSIDIAN = register("reinforced_pink_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_PINK_CRYING_OBSIDIAN, ReinforcedPinkCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingObsidianBlockEntity>> REINFORCED_WAITING_OBSIDIAN = register("reinforced_waiting_obsidian", CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_OBSIDIAN,
			ReinforcedWaitingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingColorfulCryingObsidianBlockEntity>> REINFORCED_WAITING_COLORFUL_CRYING_OBSIDIAN = register("reinforced_waiting_colorful_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_COLORFUL_CRYING_OBSIDIAN, ReinforcedWaitingColorfulCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingWhiteCryingObsidianBlockEntity>> REINFORCED_WAITING_WHITE_CRYING_OBSIDIAN = register("reinforced_waiting_white_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_WHITE_CRYING_OBSIDIAN, ReinforcedWaitingWhiteCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingLightGrayCryingObsidianBlockEntity>> REINFORCED_WAITING_LIGHT_GRAY_CRYING_OBSIDIAN = register("reinforced_waiting_light_gray_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIGHT_GRAY_CRYING_OBSIDIAN, ReinforcedWaitingLightGrayCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingGrayCryingObsidianBlockEntity>> REINFORCED_WAITING_GRAY_CRYING_OBSIDIAN = register("reinforced_waiting_gray_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_GRAY_CRYING_OBSIDIAN, ReinforcedWaitingGrayCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingBrownCryingObsidianBlockEntity>> REINFORCED_WAITING_BROWN_CRYING_OBSIDIAN = register("reinforced_waiting_brown_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_BROWN_CRYING_OBSIDIAN, ReinforcedWaitingBrownCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingRedCryingObsidianBlockEntity>> REINFORCED_WAITING_RED_CRYING_OBSIDIAN = register("reinforced_waiting_red_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_RED_CRYING_OBSIDIAN, ReinforcedWaitingRedCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingOrangeCryingObsidianBlockEntity>> REINFORCED_WAITING_ORANGE_CRYING_OBSIDIAN = register("reinforced_waiting_orange_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_ORANGE_CRYING_OBSIDIAN, ReinforcedWaitingOrangeCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingYellowCryingObsidianBlockEntity>> REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN = register("reinforced_waiting_yellow_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN, ReinforcedWaitingYellowCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingLimeCryingObsidianBlockEntity>> REINFORCED_WAITING_LIME_CRYING_OBSIDIAN = register("reinforced_waiting_lime_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIME_CRYING_OBSIDIAN, ReinforcedWaitingLimeCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingGreenCryingObsidianBlockEntity>> REINFORCED_WAITING_GREEN_CRYING_OBSIDIAN = register("reinforced_waiting_green_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_GREEN_CRYING_OBSIDIAN, ReinforcedWaitingGreenCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingCyanCryingObsidianBlockEntity>> REINFORCED_WAITING_CYAN_CRYING_OBSIDIAN = register("reinforced_waiting_cyan_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_CYAN_CRYING_OBSIDIAN, ReinforcedWaitingCyanCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingLightBlueCryingObsidianBlockEntity>> REINFORCED_WAITING_LIGHT_BLUE_CRYING_OBSIDIAN = register("reinforced_waiting_light_blue_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIGHT_BLUE_CRYING_OBSIDIAN, ReinforcedWaitingLightBlueCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingBlueCryingObsidianBlockEntity>> REINFORCED_WAITING_BLUE_CRYING_OBSIDIAN = register("reinforced_waiting_blue_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_BLUE_CRYING_OBSIDIAN, ReinforcedWaitingBlueCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingCryingObsidianBlockEntity>> REINFORCED_WAITING_CRYING_OBSIDIAN = register("reinforced_waiting_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_CRYING_OBSIDIAN, ReinforcedWaitingCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingMagentaCryingObsidianBlockEntity>> REINFORCED_WAITING_MAGENTA_CRYING_OBSIDIAN = register("reinforced_waiting_magenta_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_MAGENTA_CRYING_OBSIDIAN, ReinforcedWaitingMagentaCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedWaitingPinkCryingObsidianBlockEntity>> REINFORCED_WAITING_PINK_CRYING_OBSIDIAN = register("reinforced_waiting_pink_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_PINK_CRYING_OBSIDIAN, ReinforcedWaitingPinkCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedObsidianBlockEntity>> REINFORCED_ACTIVATED_OBSIDIAN = register("reinforced_activated_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_OBSIDIAN, ReinforcedActivatedObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedColorfulCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_COLORFUL_CRYING_OBSIDIAN = register("reinforced_activated_colorful_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_COLORFUL_CRYING_OBSIDIAN, ReinforcedActivatedColorfulCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedWhiteCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_WHITE_CRYING_OBSIDIAN = register("reinforced_activated_white_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_WHITE_CRYING_OBSIDIAN, ReinforcedActivatedWhiteCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedLightGrayCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_LIGHT_GRAY_CRYING_OBSIDIAN = register("reinforced_activated_light_gray_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIGHT_GRAY_CRYING_OBSIDIAN, ReinforcedActivatedLightGrayCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedGrayCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_GRAY_CRYING_OBSIDIAN = register("reinforced_activated_gray_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_GRAY_CRYING_OBSIDIAN, ReinforcedActivatedGrayCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedBrownCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN = register("reinforced_activated_brown_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN, ReinforcedActivatedBrownCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedRedCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_RED_CRYING_OBSIDIAN = register("reinforced_activated_red_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_RED_CRYING_OBSIDIAN, ReinforcedActivatedRedCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedOrangeCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_ORANGE_CRYING_OBSIDIAN = register("reinforced_activated_orange_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_ORANGE_CRYING_OBSIDIAN, ReinforcedActivatedOrangeCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedYellowCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN = register("reinforced_activated_yellow_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN, ReinforcedActivatedYellowCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedLimeCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN = register("reinforced_activated_lime_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN, ReinforcedActivatedLimeCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedGreenCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_GREEN_CRYING_OBSIDIAN = register("reinforced_activated_green_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_GREEN_CRYING_OBSIDIAN, ReinforcedActivatedGreenCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedCyanCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_CYAN_CRYING_OBSIDIAN = register("reinforced_activated_cyan_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_CYAN_CRYING_OBSIDIAN, ReinforcedActivatedCyanCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedLightBlueCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_LIGHT_BLUE_CRYING_OBSIDIAN = register("reinforced_activated_light_blue_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIGHT_BLUE_CRYING_OBSIDIAN, ReinforcedActivatedLightBlueCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedBlueCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_BLUE_CRYING_OBSIDIAN = register("reinforced_activated_blue_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_BLUE_CRYING_OBSIDIAN, ReinforcedActivatedBlueCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_CRYING_OBSIDIAN = register("reinforced_activated_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_CRYING_OBSIDIAN, ReinforcedActivatedCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedMagentaCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_MAGENTA_CRYING_OBSIDIAN = register("reinforced_activated_magenta_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_MAGENTA_CRYING_OBSIDIAN, ReinforcedActivatedMagentaCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedActivatedPinkCryingObsidianBlockEntity>> REINFORCED_ACTIVATED_PINK_CRYING_OBSIDIAN = register("reinforced_activated_pink_crying_obsidian",
			CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_PINK_CRYING_OBSIDIAN, ReinforcedActivatedPinkCryingObsidianBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedLauncherBlockEntity>> REINFORCED_LAUNCHER = register("reinforced_launcher", CreateMoreCryingObsidianModBlocks.REINFORCED_LAUNCHER,
			ReinforcedLauncherBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ReinforcedLauncherBigBlockEntity>> REINFORCED_LAUNCHER_BIG = register("reinforced_launcher_big", CreateMoreCryingObsidianModBlocks.REINFORCED_LAUNCHER_BIG,
			ReinforcedLauncherBigBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ColorfulObsidianBarelBlockEntity>> COLORFUL_OBSIDIAN_BAREL = register("colorful_obsidian_barel", CreateMoreCryingObsidianModBlocks.COLORFUL_OBSIDIAN_BAREL,
			ColorfulObsidianBarelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WindChamberBlockEntity>> WIND_CHAMBER = register("wind_chamber", CreateMoreCryingObsidianModBlocks.WIND_CHAMBER, WindChamberBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_LAUNCHER_BIG.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_RED_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_RED_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_GRAY_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_LIME_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_LAUNCHER.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CRACKEDOBSIDIANSTAGE_1.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_BROWN_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CRACKEDOBSIDIANSTAGE_3.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CRACKEDOBSIDIANSTAGE_2.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_CYAN_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_ORANGE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CRACKEDOBSIDIANSTAGE_1NOLAVA.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_MAGENTA_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, WIND_CHAMBER.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, COLORFUL_OBSIDIAN_BAREL.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_BLUE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_BLUE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_COLORFUL_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_GREEN_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_COLORFUL_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_MAGENTA_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_LIGHT_BLUE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_PINK_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_PINK_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_PINK_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_ORANGE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CRACKEDOBSIDIANSTAGE_2NOLAVA.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_LIGHT_BLUE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ORANGE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_CYAN_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_COLORFUL_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_LIME_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_RED_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_GRAY_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_YELLOW_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_CYAN_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_LIGHT_GRAY_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_BLUE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_WHITE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_MAGENTA_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_LIGHT_GRAY_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_BROWN_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_GREEN_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_GRAY_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_WHITE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_WHITE_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CRACKEDOBSIDIANSTAGE_3NOLAVA.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, REINFORCED_ACTIVATED_GREEN_CRYING_OBSIDIAN.get(), SidedInvWrapper::new);
	}
}