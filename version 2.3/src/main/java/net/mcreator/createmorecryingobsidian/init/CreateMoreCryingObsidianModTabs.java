/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

@EventBusSubscriber
public class CreateMoreCryingObsidianModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CreateMoreCryingObsidianMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CRYINGOBSIDIANTAB = REGISTRY.register("cryingobsidiantab", () -> CreativeModeTab.builder()
			.title(Component.translatable("item_group.create_more_crying_obsidian.cryingobsidiantab")).icon(() -> new ItemStack(CreateMoreCryingObsidianModBlocks.MULTICRYINGOBSIDIAN.get())).displayItems((parameters, tabData) -> {
				tabData.accept(CreateMoreCryingObsidianModBlocks.WHITECRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.LIGHTGREYCRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.GREYCRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.CRACKOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.BROWNCRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REDCRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.ORANGECRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.YELLOWCRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.LIMECRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.GREENCRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.CYANCRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.LIGHTBLUECRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.BLUECRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.MAGENTACRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.PINKCRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.MULTICRYINGOBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_WHITE_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_GRAY_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_BROWN_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_RED_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_ORANGE_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_YELLOW_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_LIME_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_GREEN_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_CYAN_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_BLUE_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_MAGENTA_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_PINK_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_COLORFUL_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.REINFORCED_LAUNCHER.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_WHITE_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_LIGHT_GREY_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_GREY_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_BROWN_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_RED_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_ORANGE_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_YELLOW_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_LIME_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_GREEN_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_CYAN_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_BLUE_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_MAGENTA_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_PINK_CRYING_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_COLORFUL_OBSIDIAN.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModItems.REINFORCED_OBSIDIAN_CAMOUFLAGE.get());
				tabData.accept(CreateMoreCryingObsidianModBlocks.COLORFUL_OBSIDIAN_BAREL.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModBlocks.WIND_CHAMBER.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModItems.COLORFUL_OBSIDIANDUST.get());
				tabData.accept(CreateMoreCryingObsidianModItems.COMPACTED_COLORFUL_OBSIDIAN_DUST.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIANUBGRADE.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIAN_COATED_NETHERITE.get());
				tabData.accept(CreateMoreCryingObsidianModBlocks.OBSIDIAN_COATED_NETHERITE_BLOCK.get().asItem());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIANBREAKER.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIAN_COATED_NETHERITE_SHOVEL.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIANCOATEDNETHERITEPICKAXE.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIAN_COATED_NETHERITE_AXE.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIAN_COATED_NETHERITE_HOE.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIAN_SWORD.get());
				tabData.accept(CreateMoreCryingObsidianModItems.BLAZE_BLADE.get());
				tabData.accept(CreateMoreCryingObsidianModItems.BROKEN_IRON_SWORD.get());
				tabData.accept(CreateMoreCryingObsidianModItems.ALMOST_BROKEN_IRON_SWORD.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIAN_STAFF.get());
				tabData.accept(CreateMoreCryingObsidianModItems.FLYING_RING.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIAN_BOOTS_BOOTS.get());
				tabData.accept(CreateMoreCryingObsidianModItems.HEAVY_SHIELD.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIAN_ACTIVATOR.get());
				tabData.accept(CreateMoreCryingObsidianModItems.LEAKY_BUCKET.get());
				tabData.accept(CreateMoreCryingObsidianModItems.BUCKET_OF_BEETROOT_SOUP.get());
				tabData.accept(CreateMoreCryingObsidianModItems.BUCKET_OF_MUSHROOM_STEW.get());
				tabData.accept(CreateMoreCryingObsidianModItems.BUCKET_OF_RABBIT_STEW.get());
				tabData.accept(CreateMoreCryingObsidianModItems.BUCKET_OF_SUSPICIOUS_STEW.get());
				tabData.accept(CreateMoreCryingObsidianModItems.FLYING_ESSENCE.get());
				tabData.accept(CreateMoreCryingObsidianModItems.OBSIDIAN_CORE.get());
				tabData.accept(CreateMoreCryingObsidianModItems.FLYING_CORE.get());
				tabData.accept(CreateMoreCryingObsidianModItems.GUIDE.get());
			}).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.OP_BLOCKS) {
			if (tabData.hasPermissions()) {
				tabData.accept(CreateMoreCryingObsidianModItems.REINFORCED_OBSIDIAN_COOLDOWN_RECHARGER.get());
				tabData.accept(CreateMoreCryingObsidianModItems.REINFORCED_OBSIDIAN_DISCHARGER.get());
			}
		}
	}
}