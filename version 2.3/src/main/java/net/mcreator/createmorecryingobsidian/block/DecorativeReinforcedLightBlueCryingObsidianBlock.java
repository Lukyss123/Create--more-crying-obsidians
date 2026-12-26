package net.mcreator.createmorecryingobsidian.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class DecorativeReinforcedLightBlueCryingObsidianBlock extends Block {
	public DecorativeReinforcedLightBlueCryingObsidianBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.NETHERITE_BLOCK).strength(50f, 1200f).lightLevel(blockstate -> 12).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.IRON_XYLOPHONE));
	}
}