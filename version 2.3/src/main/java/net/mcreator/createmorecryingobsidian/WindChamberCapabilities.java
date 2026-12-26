package net.mcreator.createmorecryingobsidian;

import net.minecraft.core.Direction;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import net.mcreator.createmorecryingobsidian.block.WindChamberBlock;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlockEntities;

@EventBusSubscriber
public class WindChamberCapabilities {

	@SubscribeEvent
	public static void register(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(
			Capabilities.FluidHandler.BLOCK,
			CreateMoreCryingObsidianModBlockEntities.WIND_CHAMBER.get(),
			(be, side) -> {
				if (side == null)
					return be.getFluidHandler();
				Direction facing = be.getBlockState().getValue(WindChamberBlock.FACING);
				if (side == Direction.DOWN || side == facing || side == facing.getOpposite())
					return null;
				return be.getFluidHandler();
			}
		);
	}
}