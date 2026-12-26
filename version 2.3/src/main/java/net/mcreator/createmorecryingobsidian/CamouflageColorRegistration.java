package net.mcreator.createmorecryingobsidian.custom;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.mcreator.createmorecryingobsidian.block.entity.CamoKineticBlockEntity;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class CamouflageColorRegistration {

	@SubscribeEvent
	public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
		List<net.minecraft.world.level.block.Block> blocks = new ArrayList<>();

		// Automaticky všechny bloky z modu, které mají camouflage block entity
		for (DeferredHolder<net.minecraft.world.level.block.Block, ? extends net.minecraft.world.level.block.Block> holder : CreateMoreCryingObsidianModBlocks.REGISTRY.getEntries()) {
			net.minecraft.world.level.block.Block block = holder.get();
			if (block instanceof net.minecraft.world.level.block.EntityBlock eb) {
				BlockEntity probe = eb.newBlockEntity(BlockPos.ZERO, block.defaultBlockState());
				if (probe instanceof CamoKineticBlockEntity)
					blocks.add(block);
			}
		}

		if (blocks.isEmpty())
			return;

		event.register((BlockState state, BlockAndTintGetter level, BlockPos pos, int tintIndex) -> {
			if (level == null || pos == null)
				return -1;
			BlockEntity be = level.getBlockEntity(pos);
			if (!(be instanceof CamoKineticBlockEntity camo))
				return -1;
			ItemStack stored = camo.getCamouflage();
			if (stored.isEmpty() || !(stored.getItem() instanceof BlockItem blockItem))
				return -1;
			BlockState camoState = blockItem.getBlock().defaultBlockState();
			return Minecraft.getInstance().getBlockColors().getColor(camoState, level, pos, tintIndex);
		}, blocks.toArray(new net.minecraft.world.level.block.Block[0]));
	}
}