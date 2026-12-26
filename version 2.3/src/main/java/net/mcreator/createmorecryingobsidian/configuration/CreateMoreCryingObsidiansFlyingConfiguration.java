package net.mcreator.createmorecryingobsidian.configuration;

import net.neoforged.neoforge.common.ModConfigSpec;

public class CreateMoreCryingObsidiansFlyingConfiguration {
	public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
	public static final ModConfigSpec SPEC;
	public static final ModConfigSpec.ConfigValue<Boolean> ALLOW_FLYING_RING;
	public static final ModConfigSpec.ConfigValue<Boolean> ALLOW_REINFORCED_COLORFUL_CRYING_OBSIDIAN;
	static {
		BUILDER.push("all");
		BUILDER.push("flying");
		ALLOW_FLYING_RING = BUILDER.comment("If set to false, Flying Ring will be disabled and unusable.").define("allow_flying_ring", true);
		ALLOW_REINFORCED_COLORFUL_CRYING_OBSIDIAN = BUILDER.comment("If set to false, Reinforced Colorful Crying Obsidian will be disabled and unusable.").define("allow_reinforced_colorful_crying_obsidian", true);
		BUILDER.pop();
		BUILDER.pop();

		SPEC = BUILDER.build();
	}

}