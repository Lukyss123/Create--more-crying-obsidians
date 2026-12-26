package net.mcreator.createmorecryingobsidian.configuration;

import net.neoforged.neoforge.common.ModConfigSpec;

public class CreateMoreCryingObsidiansDustConfiguration {
	public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
	public static final ModConfigSpec SPEC;
	public static final ModConfigSpec.IntValue MAGICAL_INVENTORY_SLOT;
	static {
		BUILDER.push("all");
		BUILDER.push("tools");
		MAGICAL_INVENTORY_SLOT = BUILDER.comment(
				"Inventory slot from which Obsidian Coated Tools take Colorful Obsidian Dust for their abilities.",
				"",
				"Inventory:",
				"09 | 10 | 11 | 12 | 13 | 14 | 15 | 16 | 17",
				"18 | 19 | 20 | 21 | 22 | 23 | 24 | 25 | 26",
				"27 | 28 | 29 | 30 | 31 | 32 | 33 | 34 | 35",
				"",
				"Hotbar:",
				"00 | 01 | 02 | 03 | 04 | 05 | 06 | 07 | 08")
				.defineInRange("magical_inventory_slot", 35, 0, 35);
		BUILDER.pop();
		BUILDER.pop();

		SPEC = BUILDER.build();
	}
}