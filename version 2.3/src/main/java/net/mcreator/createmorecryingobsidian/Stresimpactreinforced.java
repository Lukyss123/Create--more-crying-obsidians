package net.mcreator.createmorecryingobsidian.custom;

import com.simibubi.create.api.stress.BlockStressValues;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

public class Stresimpactreinforced {

	public static void registerStressValues() {
		// 0su
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_LAUNCHER, 0.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_LAUNCHER_BIG, 0.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.COLORFUL_OBSIDIAN_BAREL, 0.0);
		//==============================================

		// other
		registerBlock(CreateMoreCryingObsidianModBlocks.WIND_CHAMBER, 16.0);
		//==============================================
		
		// White = 2048 SU při 256 RPM -> 8 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_WHITE_CRYING_OBSIDIAN, 8.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_WHITE_CRYING_OBSIDIAN, 8.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WHITE_CRYING_OBSIDIAN, 8.0);
		//==============================================
		
		// Light grey = 1024 SU při 256 RPM -> 4 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIGHT_GRAY_CRYING_OBSIDIAN, 4.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIGHT_GRAY_CRYING_OBSIDIAN, 4.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN, 4.0);
		//==============================================
		
		// Grey = 2048 SU při 256 RPM -> 8 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_GRAY_CRYING_OBSIDIAN, 8.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_GRAY_CRYING_OBSIDIAN, 8.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_GRAY_CRYING_OBSIDIAN, 8.0);
		//==============================================
		
		// Obsidian = 4096 SU při 256 RPM -> 16 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_OBSIDIAN, 16.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_OBSIDIAN, 16.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_OBSIDIAN, 16.0);
		//==============================================
		
		// Brown = 1024 SU při 256 RPM -> 4 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_BROWN_CRYING_OBSIDIAN, 4.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_BROWN_CRYING_OBSIDIAN, 4.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_BROWN_CRYING_OBSIDIAN, 4.0);
		//==============================================
		
		// Red = 24 576 SU při 256 RPM -> 96 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_RED_CRYING_OBSIDIAN, 96.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_RED_CRYING_OBSIDIAN, 96.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_RED_CRYING_OBSIDIAN, 96.0);
		//==============================================
		
		// Orange = 2048 SU při 256 RPM -> 8 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_ORANGE_CRYING_OBSIDIAN, 8.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_ORANGE_CRYING_OBSIDIAN, 8.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ORANGE_CRYING_OBSIDIAN, 8.0);
		//==============================================
		
		// Yellow = 1024 SU při 256 RPM -> 4 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_YELLOW_CRYING_OBSIDIAN, 4.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_YELLOW_CRYING_OBSIDIAN, 4.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_YELLOW_CRYING_OBSIDIAN, 4.0);
		//==============================================
		
		// Lime = 4096 SU při 256 RPM -> 16 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIME_CRYING_OBSIDIAN, 16.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIME_CRYING_OBSIDIAN, 16.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_LIME_CRYING_OBSIDIAN, 16.0);
		//==============================================
		
		// Green = 4096 SU při 256 RPM -> 16 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_GREEN_CRYING_OBSIDIAN, 32.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_GREEN_CRYING_OBSIDIAN, 32.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_GREEN_CRYING_OBSIDIAN, 32.0);
		//==============================================
		
		// Cyan = 2048 SU při 256 RPM -> 8 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_CYAN_CRYING_OBSIDIAN, 8.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_CYAN_CRYING_OBSIDIAN, 8.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_CYAN_CRYING_OBSIDIAN, 8.0);
		//==============================================
		
		// Light blue = 24 576 SU při 256 RPM -> 96 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_LIGHT_BLUE_CRYING_OBSIDIAN, 96.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_LIGHT_BLUE_CRYING_OBSIDIAN, 96.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN, 96.0);
		//==============================================
		
		// Blue = 2048 SU při 256 RPM -> 8 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_BLUE_CRYING_OBSIDIAN, 8.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_BLUE_CRYING_OBSIDIAN, 8.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_BLUE_CRYING_OBSIDIAN, 8.0);
		//==============================================
		
		// Crying = 1024 SU při 256 RPM -> 4 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_CRYING_OBSIDIAN, 4.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_CRYING_OBSIDIAN, 4.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_CRYING_OBSIDIAN, 4.0);
		//==============================================
		
		// Magenta = 8128 SU při 256 RPM -> 32 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_MAGENTA_CRYING_OBSIDIAN, 32.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_MAGENTA_CRYING_OBSIDIAN, 32.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_MAGENTA_CRYING_OBSIDIAN, 32.0);
		//==============================================
		
		// Pink = 4096 SU při 256 RPM -> 16 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_PINK_CRYING_OBSIDIAN, 16.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_PINK_CRYING_OBSIDIAN, 16.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_PINK_CRYING_OBSIDIAN, 16.0);
		//==============================================
		
		// Colorful = od 8128 do 8 388 608 SU při 256 RPM -> 32 - 32 768 SU/RPM
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_ACTIVATED_COLORFUL_CRYING_OBSIDIAN, 576.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_WAITING_COLORFUL_CRYING_OBSIDIAN, 576.0);
		registerBlock(CreateMoreCryingObsidianModBlocks.REINFORCED_COLORFUL_CRYING_OBSIDIAN, 576.0);		
		//==============================================
	}

	private static void registerBlock(DeferredHolder<Block, ? extends Block> blockHolder,double baseImpactPerRpm) {
		BlockStressValues.IMPACTS.register(blockHolder.get(), () -> baseImpactPerRpm);
	}
	public static double getImpactPerRpm(Block block) {

	if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_WHITE_CRYING_OBSIDIAN.get()) return 8.0;
	
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_GRAY_CRYING_OBSIDIAN.get()) return 4.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_GRAY_CRYING_OBSIDIAN.get()) return 8.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_OBSIDIAN.get()) return 16.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_BROWN_CRYING_OBSIDIAN.get()) return 4.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_RED_CRYING_OBSIDIAN.get()) return 96.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_ORANGE_CRYING_OBSIDIAN.get()) return 8.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_YELLOW_CRYING_OBSIDIAN.get()) return 4.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_LIME_CRYING_OBSIDIAN.get()) return 16.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_GREEN_CRYING_OBSIDIAN.get()) return 32.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_CYAN_CRYING_OBSIDIAN.get()) return 8.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_LIGHT_BLUE_CRYING_OBSIDIAN.get()) return 96.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_BLUE_CRYING_OBSIDIAN.get()) return 8.0;
    
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_CRYING_OBSIDIAN.get()) return 4.0;
    
	if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_MAGENTA_CRYING_OBSIDIAN.get()) return 32.0;
	
    if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_PINK_CRYING_OBSIDIAN.get()) return 16.0;
    
	if (block == CreateMoreCryingObsidianModBlocks.REINFORCED_COLORFUL_CRYING_OBSIDIAN.get()) return 576.0;

	if (block == CreateMoreCryingObsidianModBlocks.WIND_CHAMBER.get()) return 16.0;
    return -1; 
}
}