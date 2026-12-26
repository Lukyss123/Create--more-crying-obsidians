package net.mcreator.createmorecryingobsidian.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.particles.ParticleTypes;

public class CursedSoulSandBlockDestroyedByPlayerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		for (int index54 = 0; index54 < 10; index54++) {
			world.addParticle(ParticleTypes.SOUL, (x + Mth.nextDouble(RandomSource.create(), 0.05, 0.95)), (y + Mth.nextDouble(RandomSource.create(), 0.2, 1)), (z + Mth.nextDouble(RandomSource.create(), 0.05, 0.95)), 0, 0.05, 0);
		}
	}
}