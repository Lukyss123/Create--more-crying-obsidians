package net.mcreator.createmorecryingobsidian;

import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;

import net.minecraft.resources.ResourceLocation;

public class PonderPlugin implements net.createmod.ponder.api.registration.PonderPlugin {

    @Override
    public String getModId() {
        return "create_more_crying_obsidian";
    }

    private static ResourceLocation block(String name) {
        return ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", name);
    }

    @Override
    public void registerScenes(PonderSceneRegistrationHelper<ResourceLocation> helper) {
        helper.forComponents(block("wind_chamber"))
            .addStoryBoard("wind_chamber_ponder", WindChamberScenes::intro)
            .addStoryBoard("wind_chamber_interaction", WindChamberScenes::interaction);

        helper.forComponents(
            block("reinforced_crying_obsidian"),
            block("reinforced_launcher"))
                .addStoryBoard("ponder_reinforced_crying_obsidian", ReinforcedObsidiansScenes::crying);

        helper.forComponents(
            block("reinforced_crying_obsidian"),
            block("reinforced_white_crying_obsidian"),
            block("reinforced_light_gray_crying_obsidian"),
            block("reinforced_gray_crying_obsidian"),
            block("reinforced_obsidian"),
            block("reinforced_brown_crying_obsidian"),
            block("reinforced_red_crying_obsidian"),
            block("reinforced_orange_crying_obsidian"),
            block("reinforced_yellow_crying_obsidian"),
            block("reinforced_lime_crying_obsidian"),
            block("reinforced_green_crying_obsidian"),
            block("reinforced_cyan_crying_obsidian"),
            block("reinforced_light_blue_crying_obsidian"),
            block("reinforced_blue_crying_obsidian"),
            block("reinforced_magenta_crying_obsidian"),
            block("reinforced_pink_crying_obsidian"),
            block("reinforced_colorful_crying_obsidian"))
            .addStoryBoard("ponder_reinforced_obsidians", ReinforcedObsidiansScenes::intro);

        helper.forComponents(
            block("reinforced_white_crying_obsidian"),
            block("reinforced_light_gray_crying_obsidian"),
            block("reinforced_gray_crying_obsidian"),
            block("reinforced_obsidian"),
            block("reinforced_brown_crying_obsidian"),
            block("reinforced_red_crying_obsidian"),
            block("reinforced_orange_crying_obsidian"),
            block("reinforced_yellow_crying_obsidian"),
            block("reinforced_lime_crying_obsidian"),
            block("reinforced_green_crying_obsidian"),
            block("reinforced_cyan_crying_obsidian"),
            block("reinforced_light_blue_crying_obsidian"),
            block("reinforced_blue_crying_obsidian"),
            block("reinforced_magenta_crying_obsidian"),
            block("reinforced_pink_crying_obsidian"),
            block("reinforced_colorful_crying_obsidian"))
            .addStoryBoard("ponder_reinforced_crying_obsidian", ReinforcedObsidiansScenes::crying);

        helper.forComponents(
            block("reinforced_camouflage"),
            block("reinforced_crying_obsidian"),
            block("reinforced_white_crying_obsidian"),
            block("reinforced_light_gray_crying_obsidian"),
            block("reinforced_gray_crying_obsidian"),
            block("reinforced_obsidian"),
            block("reinforced_brown_crying_obsidian"),
            block("reinforced_red_crying_obsidian"),
            block("reinforced_orange_crying_obsidian"),
            block("reinforced_yellow_crying_obsidian"),
            block("reinforced_lime_crying_obsidian"),
            block("reinforced_green_crying_obsidian"),
            block("reinforced_cyan_crying_obsidian"),
            block("reinforced_light_blue_crying_obsidian"),
            block("reinforced_blue_crying_obsidian"),
            block("reinforced_magenta_crying_obsidian"),
            block("reinforced_pink_crying_obsidian"),
            block("reinforced_colorful_crying_obsidian"),
            block("reinforced_launcher"))
            .addStoryBoard("ponder_reinforced_crying_obsidian", ReinforcedObsidiansScenes::camouflage);
    }
}