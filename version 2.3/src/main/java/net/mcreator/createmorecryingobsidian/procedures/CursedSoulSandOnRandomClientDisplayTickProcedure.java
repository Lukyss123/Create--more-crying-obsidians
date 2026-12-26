package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.particles.ParticleTypes;

public class CursedSoulSandOnRandomClientDisplayTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (0.1 > Mth.nextDouble(RandomSource.create(), 0, 1)) {
			world.addParticle(ParticleTypes.SOUL, (x + Mth.nextDouble(RandomSource.create(), 0.05, 0.95)), (y + 1), (z + Mth.nextDouble(RandomSource.create(), 0.05, 0.95)), 0, 0.005, 0);
		}
	}
}