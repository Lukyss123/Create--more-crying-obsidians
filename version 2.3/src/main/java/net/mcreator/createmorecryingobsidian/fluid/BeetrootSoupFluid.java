package net.mcreator.createmorecryingobsidian.fluid;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModFluids;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModFluidTypes;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

public abstract class BeetrootSoupFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> CreateMoreCryingObsidianModFluidTypes.BEETROOT_SOUP_TYPE.get(), () -> CreateMoreCryingObsidianModFluids.BEETROOT_SOUP.get(),
			() -> CreateMoreCryingObsidianModFluids.FLOWING_BEETROOT_SOUP.get()).explosionResistance(100f).tickRate(99999).levelDecreasePerBlock(8).block(() -> (LiquidBlock) CreateMoreCryingObsidianModBlocks.BEETROOT_SOUP.get());

	private BeetrootSoupFluid() {
		super(PROPERTIES);
	}

	public static class Source extends BeetrootSoupFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends BeetrootSoupFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}