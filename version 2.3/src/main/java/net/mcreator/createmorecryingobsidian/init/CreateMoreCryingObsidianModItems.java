/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.createmorecryingobsidian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.item.ItemProperties;

import net.mcreator.createmorecryingobsidian.item.*;
import net.mcreator.createmorecryingobsidian.CreateMoreCryingObsidianMod;

public class CreateMoreCryingObsidianModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(CreateMoreCryingObsidianMod.MODID);
	public static final DeferredItem<Item> REDCRYINGOBSIDIAN;
	public static final DeferredItem<Item> ORANGECRYINGOBSIDIAN;
	public static final DeferredItem<Item> YELLOWCRYINGOBSIDIAN;
	public static final DeferredItem<Item> LIMECRYINGOBSIDIAN;
	public static final DeferredItem<Item> BLUECRYINGOBSIDIAN;
	public static final DeferredItem<Item> BROWNCRYINGOBSIDIAN;
	public static final DeferredItem<Item> CYANCRYINGOBSIDIAN;
	public static final DeferredItem<Item> GREYCRYINGOBSIDIAN;
	public static final DeferredItem<Item> GREENCRYINGOBSIDIAN;
	public static final DeferredItem<Item> LIGHTBLUECRYINGOBSIDIAN;
	public static final DeferredItem<Item> LIGHTGREYCRYINGOBSIDIAN;
	public static final DeferredItem<Item> MAGENTACRYINGOBSIDIAN;
	public static final DeferredItem<Item> PINKCRYINGOBSIDIAN;
	public static final DeferredItem<Item> WHITECRYINGOBSIDIAN;
	public static final DeferredItem<Item> CRACKOBSIDIAN;
	public static final DeferredItem<Item> MULTICRYINGOBSIDIAN;
	public static final DeferredItem<Item> OBSIDIANBREAKER;
	public static final DeferredItem<Item> OBSIDIAN_BOOTS_BOOTS;
	public static final DeferredItem<Item> OBSIDIAN_STAFF;
	public static final DeferredItem<Item> OBSIDIANUBGRADE;
	public static final DeferredItem<Item> CRACKEDOBSIDIANPRES;
	public static final DeferredItem<Item> OBSIDIAN_CORE;
	public static final DeferredItem<Item> COLORFUL_OBSIDIANDUST;
	public static final DeferredItem<Item> REINFORCED_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_COLORFUL_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_WHITE_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_GRAY_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_BROWN_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_RED_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_ORANGE_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_YELLOW_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_LIME_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_GREEN_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_CYAN_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_BLUE_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_MAGENTA_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> REINFORCED_PINK_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> OBSIDIAN_ACTIVATOR;
	public static final DeferredItem<Item> OBSIDIAN_COATED_NETHERITE;
	public static final DeferredItem<Item> OBSIDIAN_SWORD;
	public static final DeferredItem<Item> COMPACTED_COLORFUL_OBSIDIAN_DUST;
	public static final DeferredItem<Item> OBSIDIAN_COATED_NETHERITE_HOE;
	public static final DeferredItem<Item> OBSIDIAN_COATED_NETHERITE_SHOVEL;
	public static final DeferredItem<Item> OBSIDIANCOATEDNETHERITEPICKAXE;
	public static final DeferredItem<Item> OBSIDIAN_COATED_NETHERITE_AXE;
	public static final DeferredItem<Item> GUIDE;
	public static final DeferredItem<Item> BROKEN_IRON_SWORD;
	public static final DeferredItem<Item> ALMOST_BROKEN_IRON_SWORD;
	public static final DeferredItem<Item> REINFORCED_LAUNCHER;
	public static final DeferredItem<Item> REINFORCED_OBSIDIAN_DISCHARGER;
	public static final DeferredItem<Item> REINFORCED_LAUNCHER_BIG;
	public static final DeferredItem<Item> REINFORCED_OBSIDIAN_COOLDOWN_RECHARGER;
	public static final DeferredItem<Item> BLAZE_BLADE;
	public static final DeferredItem<Item> REINFORCED_COGWHEEL;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_WHITE_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_LIGHT_GREY_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_GREY_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_BROWN_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_RED_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_ORANGE_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_YELLOW_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_LIME_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_GREEN_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_CYAN_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_BLUE_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_MAGENTA_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_PINK_CRYING_OBSIDIAN;
	public static final DeferredItem<Item> DECORATIVE_REINFORCED_COLORFUL_OBSIDIAN;
	public static final DeferredItem<Item> COLORFUL_OBSIDIAN_BAREL;
	public static final DeferredItem<Item> UNFINISHED_BLAZE_BLADE;
	public static final DeferredItem<Item> FLYING_ESSENCE;
	public static final DeferredItem<Item> WIND_CHAMBER;
	public static final DeferredItem<Item> LEAKY_BUCKET;
	public static final DeferredItem<Item> BUCKET_OF_BEETROOT_SOUP;
	public static final DeferredItem<Item> BUCKET_OF_BEETROOT_SOUP_34;
	public static final DeferredItem<Item> BUCKET_OF_BEETROOT_SOUP_12;
	public static final DeferredItem<Item> BUCKET_OF_BEETROOT_SOUP_14;
	public static final DeferredItem<Item> BUCKET_OF_MUSHROOM_STEW;
	public static final DeferredItem<Item> BUCKET_OF_MUSHROOM_STEW_34;
	public static final DeferredItem<Item> BUCKET_OF_MUSHROOM_STEW_12;
	public static final DeferredItem<Item> BUCKET_OF_MUSHROOM_STEW_14;
	public static final DeferredItem<Item> BUCKET_OF_RABBIT_STEW;
	public static final DeferredItem<Item> BUCKET_OF_RABBIT_STEW_34;
	public static final DeferredItem<Item> BUCKET_OF_RABBIT_STEW_12;
	public static final DeferredItem<Item> BUCKET_OF_RABBIT_STEW_14;
	public static final DeferredItem<Item> WINDCHAMBER_NET;
	public static final DeferredItem<Item> BUCKET_OF_SUSPICIOUS_STEW;
	public static final DeferredItem<Item> BUCKET_OF_SUSPICIOUS_STEW_34;
	public static final DeferredItem<Item> BUCKET_OF_SUSPICIOUS_STEW_12;
	public static final DeferredItem<Item> BUCKET_OF_SUSPICIOUS_STEW_14;
	public static final DeferredItem<Item> WIND_CHAMBER_SHAFT;
	public static final DeferredItem<Item> FLYING_CORE;
	public static final DeferredItem<Item> FLYING_RING;
	public static final DeferredItem<Item> UNFINISHED_ELYTRA;
	public static final DeferredItem<Item> CURSED_SOUL_SAND;
	public static final DeferredItem<Item> REINFORCED_OBSIDIAN_CAMOUFLAGE;
	public static final DeferredItem<Item> HEAVY_SHIELD;
	public static final DeferredItem<Item> OBSIDIAN_COATED_NETHERITE_BLOCK;
	static {
		REDCRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REDCRYINGOBSIDIAN);
		ORANGECRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.ORANGECRYINGOBSIDIAN);
		YELLOWCRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.YELLOWCRYINGOBSIDIAN);
		LIMECRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.LIMECRYINGOBSIDIAN);
		BLUECRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.BLUECRYINGOBSIDIAN);
		BROWNCRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.BROWNCRYINGOBSIDIAN);
		CYANCRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.CYANCRYINGOBSIDIAN);
		GREYCRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.GREYCRYINGOBSIDIAN);
		GREENCRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.GREENCRYINGOBSIDIAN);
		LIGHTBLUECRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.LIGHTBLUECRYINGOBSIDIAN);
		LIGHTGREYCRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.LIGHTGREYCRYINGOBSIDIAN);
		MAGENTACRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.MAGENTACRYINGOBSIDIAN);
		PINKCRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.PINKCRYINGOBSIDIAN);
		WHITECRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.WHITECRYINGOBSIDIAN);
		CRACKOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.CRACKOBSIDIAN);
		MULTICRYINGOBSIDIAN = block(CreateMoreCryingObsidianModBlocks.MULTICRYINGOBSIDIAN);
		OBSIDIANBREAKER = REGISTRY.register("obsidianbreaker", ObsidianbreakerItem::new);
		OBSIDIAN_BOOTS_BOOTS = REGISTRY.register("obsidian_boots_boots", ObsidianBootsItem.Boots::new);
		OBSIDIAN_STAFF = REGISTRY.register("obsidian_staff", ObsidianStaffItem::new);
		OBSIDIANUBGRADE = REGISTRY.register("obsidianubgrade", ObsidianubgradeItem::new);
		CRACKEDOBSIDIANPRES = block(CreateMoreCryingObsidianModBlocks.CRACKEDOBSIDIANPRES);
		OBSIDIAN_CORE = REGISTRY.register("obsidian_core", ObsidianCoreItem::new);
		COLORFUL_OBSIDIANDUST = REGISTRY.register("colorful_obsidiandust", ColorfulObsidiandustItem::new);
		REINFORCED_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_COLORFUL_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_COLORFUL_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_WHITE_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_WHITE_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_GRAY_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_GRAY_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_BROWN_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_BROWN_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_RED_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_RED_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_ORANGE_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_ORANGE_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_YELLOW_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_YELLOW_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_LIME_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_LIME_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_GREEN_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_GREEN_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_CYAN_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_CYAN_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_BLUE_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_BLUE_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_MAGENTA_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_MAGENTA_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		REINFORCED_PINK_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.REINFORCED_PINK_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		OBSIDIAN_ACTIVATOR = REGISTRY.register("obsidian_activator", ObsidianActivatorItem::new);
		OBSIDIAN_COATED_NETHERITE = REGISTRY.register("obsidian_coated_netherite", ObsidianCoatedNetheriteItem::new);
		OBSIDIAN_SWORD = REGISTRY.register("obsidian_sword", ObsidianSwordItem::new);
		COMPACTED_COLORFUL_OBSIDIAN_DUST = REGISTRY.register("compacted_colorful_obsidian_dust", CompactedColorfulObsidianDustItem::new);
		OBSIDIAN_COATED_NETHERITE_HOE = REGISTRY.register("obsidian_coated_netherite_hoe", ObsidianCoatedNetheriteHoeItem::new);
		OBSIDIAN_COATED_NETHERITE_SHOVEL = REGISTRY.register("obsidian_coated_netherite_shovel", ObsidianCoatedNetheriteShovelItem::new);
		OBSIDIANCOATEDNETHERITEPICKAXE = REGISTRY.register("obsidiancoatednetheritepickaxe", ObsidiancoatednetheritepickaxeItem::new);
		OBSIDIAN_COATED_NETHERITE_AXE = REGISTRY.register("obsidian_coated_netherite_axe", ObsidianCoatedNetheriteAxeItem::new);
		GUIDE = REGISTRY.register("guide", GuideItem::new);
		BROKEN_IRON_SWORD = REGISTRY.register("broken_iron_sword", BrokenIronSwordItem::new);
		ALMOST_BROKEN_IRON_SWORD = REGISTRY.register("almost_broken_iron_sword", AlmostBrokenIronSwordItem::new);
		REINFORCED_LAUNCHER = block(CreateMoreCryingObsidianModBlocks.REINFORCED_LAUNCHER);
		REINFORCED_OBSIDIAN_DISCHARGER = REGISTRY.register("reinforced_obsidian_discharger", ReinforcedObsidianDischargerItem::new);
		REINFORCED_LAUNCHER_BIG = block(CreateMoreCryingObsidianModBlocks.REINFORCED_LAUNCHER_BIG);
		REINFORCED_OBSIDIAN_COOLDOWN_RECHARGER = REGISTRY.register("reinforced_obsidian_cooldown_recharger", ReinforcedObsidianCooldownRechargerItem::new);
		BLAZE_BLADE = REGISTRY.register("blaze_blade", BlazeBladeItem::new);
		REINFORCED_COGWHEEL = block(CreateMoreCryingObsidianModBlocks.REINFORCED_COGWHEEL);
		DECORATIVE_REINFORCED_WHITE_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_WHITE_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_LIGHT_GREY_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_LIGHT_GREY_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_GREY_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_GREY_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_BROWN_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_BROWN_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_RED_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_RED_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_ORANGE_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_ORANGE_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_YELLOW_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_YELLOW_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_LIME_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_LIME_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_GREEN_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_GREEN_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_CYAN_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_CYAN_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_BLUE_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_BLUE_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_MAGENTA_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_MAGENTA_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_PINK_CRYING_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_PINK_CRYING_OBSIDIAN, new Item.Properties().fireResistant());
		DECORATIVE_REINFORCED_COLORFUL_OBSIDIAN = block(CreateMoreCryingObsidianModBlocks.DECORATIVE_REINFORCED_COLORFUL_OBSIDIAN, new Item.Properties().fireResistant());
		COLORFUL_OBSIDIAN_BAREL = block(CreateMoreCryingObsidianModBlocks.COLORFUL_OBSIDIAN_BAREL);
		UNFINISHED_BLAZE_BLADE = REGISTRY.register("unfinished_blaze_blade", UnfinishedBlazeBladeItem::new);
		FLYING_ESSENCE = REGISTRY.register("flying_essence", FlyingEssenceItem::new);
		WIND_CHAMBER = block(CreateMoreCryingObsidianModBlocks.WIND_CHAMBER);
		LEAKY_BUCKET = REGISTRY.register("leaky_bucket", LeakyBucketItem::new);
		BUCKET_OF_BEETROOT_SOUP = REGISTRY.register("bucket_of_beetroot_soup", BucketOfBeetrootSoupItem::new);
		BUCKET_OF_BEETROOT_SOUP_34 = REGISTRY.register("bucket_of_beetroot_soup_34", BucketOfBeetrootSoup34Item::new);
		BUCKET_OF_BEETROOT_SOUP_12 = REGISTRY.register("bucket_of_beetroot_soup_12", BucketOfBeetrootSoup12Item::new);
		BUCKET_OF_BEETROOT_SOUP_14 = REGISTRY.register("bucket_of_beetroot_soup_14", BucketOfBeetrootSoup14Item::new);
		BUCKET_OF_MUSHROOM_STEW = REGISTRY.register("bucket_of_mushroom_stew", BucketOfMushroomStewItem::new);
		BUCKET_OF_MUSHROOM_STEW_34 = REGISTRY.register("bucket_of_mushroom_stew_34", BucketOfMushroomStew34Item::new);
		BUCKET_OF_MUSHROOM_STEW_12 = REGISTRY.register("bucket_of_mushroom_stew_12", BucketOfMushroomStew12Item::new);
		BUCKET_OF_MUSHROOM_STEW_14 = REGISTRY.register("bucket_of_mushroom_stew_14", BucketOfMushroomStew14Item::new);
		BUCKET_OF_RABBIT_STEW = REGISTRY.register("bucket_of_rabbit_stew", BucketOfRabbitStewItem::new);
		BUCKET_OF_RABBIT_STEW_34 = REGISTRY.register("bucket_of_rabbit_stew_34", BucketOfRabbitStew34Item::new);
		BUCKET_OF_RABBIT_STEW_12 = REGISTRY.register("bucket_of_rabbit_stew_12", BucketOfRabbitStew12Item::new);
		BUCKET_OF_RABBIT_STEW_14 = REGISTRY.register("bucket_of_rabbit_stew_14", BucketOfRabbitStew14Item::new);
		WINDCHAMBER_NET = block(CreateMoreCryingObsidianModBlocks.WINDCHAMBER_NET);
		BUCKET_OF_SUSPICIOUS_STEW = REGISTRY.register("bucket_of_suspicious_stew", BucketOfSuspiciousStewItem::new);
		BUCKET_OF_SUSPICIOUS_STEW_34 = REGISTRY.register("bucket_of_suspicious_stew_34", BucketOfSuspiciousStew34Item::new);
		BUCKET_OF_SUSPICIOUS_STEW_12 = REGISTRY.register("bucket_of_suspicious_stew_12", BucketOfSuspiciousStew12Item::new);
		BUCKET_OF_SUSPICIOUS_STEW_14 = REGISTRY.register("bucket_of_suspicious_stew_14", BucketOfSuspiciousStew14Item::new);
		WIND_CHAMBER_SHAFT = block(CreateMoreCryingObsidianModBlocks.WIND_CHAMBER_SHAFT);
		FLYING_CORE = REGISTRY.register("flying_core", FlyingCoreItem::new);
		FLYING_RING = REGISTRY.register("flying_ring", FlyingRingItem::new);
		UNFINISHED_ELYTRA = REGISTRY.register("unfinished_elytra", UnfinishedElytraItem::new);
		CURSED_SOUL_SAND = block(CreateMoreCryingObsidianModBlocks.CURSED_SOUL_SAND);
		REINFORCED_OBSIDIAN_CAMOUFLAGE = REGISTRY.register("reinforced_obsidian_camouflage", ReinforcedObsidianCamouflageItem::new);
		HEAVY_SHIELD = REGISTRY.register("heavy_shield", HeavyShieldItem::new);
		OBSIDIAN_COATED_NETHERITE_BLOCK = block(CreateMoreCryingObsidianModBlocks.OBSIDIAN_COATED_NETHERITE_BLOCK, new Item.Properties().rarity(Rarity.UNCOMMON).fireResistant());
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class ItemsClientSideHandler {
		@SubscribeEvent
		@OnlyIn(Dist.CLIENT)
		public static void clientLoad(FMLClientSetupEvent event) {
			event.enqueueWork(() -> {
				ItemProperties.register(HEAVY_SHIELD.get(), ResourceLocation.parse("minecraft:blocking"), ItemProperties.getProperty(new ItemStack(Items.SHIELD), ResourceLocation.parse("minecraft:blocking")));
			});
		}
	}
}