package net.mcreator.createmorecryingobsidian.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;

import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.platform.NeoForgeCatnipServices;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.fluids.FluidStack;

import net.mcreator.createmorecryingobsidian.block.WindChamberBlock;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class WindChamberBlockEntityRenderer extends SmartBlockEntityRenderer<WindChamberBlockEntity> {

	public static final ModelResourceLocation SHAFT_MODEL = ModelResourceLocation.standalone(
		ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", "block/wind_chamber_shaft"));
	public static final ModelResourceLocation NOZZLE_MODEL = ModelResourceLocation.standalone(
		ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", "block/windchamber_net"));

	// Tryska se točí tolikrát pomaleji než hřídel. 
	private static final float NOZZLE_SLOWDOWN = 10f;
	// Velikost trysky (1.0 = původní). 
	public static final float NOZZLE_SCALE = 0.85f;
	// Směr točení (1 nebo -1). 
	private static final float ROTATION_DIRECTION = 1f;

	// false = točí se kolem osy X , true = kolem osy Z
	public static final boolean SPIN_AROUND_Z = false;
	// true = model nozzle je nakreslený na výšku  
	public static final boolean NOZZLE_MODEL_IS_VERTICAL = true;

	// Itemy uvnitř nozzle 
	private static final float ITEM_SCALE = 0.35f;
	// Polovina délky, po které jsou itemy rozprostřené ve směru osy točení (v blocích). 
	private static final float ITEM_AXIS_HALF_LENGTH = 0.32f;
	// Posun celé oblasti itemů podél osy točení (v blocích, záporné = opačně). Použij, pokud model trysky není přesně uprostřed. 
	private static final float ITEM_AXIS_OFFSET = 0f;
	// Poloměr kruhu kolem osy (v blocích). 
	private static final float ITEM_RADIUS = 0.27f;
	// Nejmenší poloměr jako podíl z ITEM_RADIUS (0 = itemy mohou být přímo na ose, 0.5 = drží se dál od ní). 
	private static final float ITEM_MIN_RADIUS_FRACTION = 0.275f;
	// Nejvíc kusů jednoho druhu, které se vykreslí v jednom slotu. 
	private static final int ITEM_MAX_COPIES = 5;
	// Kolik kandidátů se zkouší pro každé místo. Víc = rovnoměrnější rozmístění (a o málo víc práce při prvním vykreslení). 
	private static final int ITEM_SPREAD_CANDIDATES = 30;


	private static final Map<Long, double[][]> POINT_CACHE = new HashMap<>();

	public WindChamberBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	protected void renderSafe(WindChamberBlockEntity be, float partialTicks, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {
		super.renderSafe(be, partialTicks, ms, buffer, light, overlay);
		Level level = be.getLevel();
		if (level == null)
			return;

		float time = AnimationTickHolder.getRenderTime(level);
		float baseAngle = (time * be.getSpeed() * 3f / 10f) * ROTATION_DIRECTION;

		BlockPos pos = be.getBlockPos();
		float phaseOffset = ((pos.getX() + pos.getZ()) % 2 == 0) ? 22.5f : 0f;

		Direction facing = be.getBlockState().getValue(WindChamberBlock.FACING);
		float facingY = -(((facing.get2DDataValue() + 2) % 4) * 90f);
		float nozzleAngle = (baseAngle / NOZZLE_SLOWDOWN) % 360f;

		renderShaft(level, ms, buffer, light, overlay, (baseAngle + phaseOffset) % 360f);
		renderNozzle(level, ms, buffer, light, overlay, facingY, nozzleAngle);
		renderItems(be, level, ms, buffer, light, overlay, facingY, nozzleAngle);
		renderFluids(be, ms, buffer, light);
	}

	private BakedModel loadModel(ModelResourceLocation location) {
		Minecraft mc = Minecraft.getInstance();
		BakedModel model = mc.getModelManager().getModel(location);
		return model == mc.getModelManager().getMissingModel() ? null : model;
	}

	private void drawModel(Level level, PoseStack ms, MultiBufferSource buffer, int light, int overlay, BakedModel model) {
		VertexConsumer consumer = buffer.getBuffer(RenderType.cutout());
		RandomSource random = RandomSource.create(42L);
		PoseStack.Pose pose = ms.last();
		for (int i = 0; i <= 6; i++) {
			Direction side = i == 6 ? null : Direction.from3DDataValue(i);
			for (BakedQuad quad : model.getQuads(null, side, random, ModelData.EMPTY, null)) {
				float shade = level.getShade(quad.getDirection(), quad.isShade());
				consumer.putBulkData(pose, quad, shade, shade, shade, 1f, light, overlay);
			}
		}
	}

	private static void applySpin(PoseStack ms, float angle) {
		ms.mulPose((SPIN_AROUND_Z ? Axis.ZP : Axis.XP).rotationDegrees(angle));
	}

	private void renderShaft(Level level, PoseStack ms, MultiBufferSource buffer, int light, int overlay, float angle) {
		BakedModel model = loadModel(SHAFT_MODEL);
		if (model == null)
			return;
		ms.pushPose();
		ms.translate(0.5, 0.5, 0.5);
		ms.mulPose(Axis.YP.rotationDegrees(angle));
		ms.translate(-0.5, -0.5, -0.5);
		drawModel(level, ms, buffer, light, overlay, model);
		ms.popPose();
	}

	private void renderNozzle(Level level, PoseStack ms, MultiBufferSource buffer, int light, int overlay, float facingY, float angle) {
		BakedModel model = loadModel(NOZZLE_MODEL);
		if (model == null)
			return;
		ms.pushPose();
		ms.translate(0.5, 0.5, 0.5);
		ms.mulPose(Axis.YP.rotationDegrees(facingY));
		applySpin(ms, angle);
		if (NOZZLE_MODEL_IS_VERTICAL)
			ms.mulPose((SPIN_AROUND_Z ? Axis.XP : Axis.ZP).rotationDegrees(90f));
		ms.scale(NOZZLE_SCALE, NOZZLE_SCALE, NOZZLE_SCALE);
		ms.translate(-0.5, -0.5, -0.5);
		drawModel(level, ms, buffer, light, overlay, model);
		ms.popPose();
	}

	// ---- rozmístění itemů ----

	private static long mix(long z) {
		z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
		z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
		return z ^ (z >>> 31);
	}

	private static double[] randomPoint(Random r) {
		double axis = (r.nextDouble() * 2 - 1) * ITEM_AXIS_HALF_LENGTH;
		double ang = r.nextDouble() * Math.PI * 2;
		double rad = ITEM_RADIUS * (ITEM_MIN_RADIUS_FRACTION + (1 - ITEM_MIN_RADIUS_FRACTION) * Math.sqrt(r.nextDouble()));
		return new double[] { axis, Math.cos(ang) * rad, Math.sin(ang) * rad };
	}

	private static double[][] generatePoints(long seed, int count) {
		Random r = new Random(mix(seed));
		double[][] pts = new double[count][5];
		for (int i = 0; i < count; i++) {
			double[] best = null;
			double bestDist = -1;
			int candidates = i == 0 ? 1 : ITEM_SPREAD_CANDIDATES;
			for (int c = 0; c < candidates; c++) {
				double[] cand = randomPoint(r);
				double nearest = Double.MAX_VALUE;
				for (int j = 0; j < i; j++) {
					double dx = cand[0] - pts[j][0];
					double dy = cand[1] - pts[j][1];
					double dz = cand[2] - pts[j][2];
					double d = dx * dx + dy * dy + dz * dz;
					if (d < nearest)
						nearest = d;
				}
				if (best == null || nearest > bestDist) {
					best = cand;
					bestDist = nearest;
				}
			}
			pts[i][0] = best[0];
			pts[i][1] = best[1];
			pts[i][2] = best[2];
			pts[i][3] = r.nextDouble() * 360.0;
			pts[i][4] = r.nextDouble() * 360.0;
		}
		return pts;
	}

	private static double[][] pointsFor(long seed, int count) {
		double[][] cached = POINT_CACHE.get(seed);
		if (cached != null && cached.length >= count)
			return cached;
		if (POINT_CACHE.size() > 256)
			POINT_CACHE.clear();
		double[][] pts = generatePoints(seed, count);
		POINT_CACHE.put(seed, pts);
		return pts;
	}

	private void renderItems(WindChamberBlockEntity be, Level level, PoseStack ms, MultiBufferSource buffer, int light, int overlay, float facingY, float angle) {
		Minecraft mc = Minecraft.getInstance();
		double[][] pts = pointsFor(be.getBlockPos().asLong(), be.getContainerSize() * ITEM_MAX_COPIES);
		for (int slot = 0; slot < be.getContainerSize(); slot++) {
			ItemStack stack = be.getItem(slot);
			if (stack.isEmpty())
				continue;
			int copies = Math.min(ITEM_MAX_COPIES, stack.getCount() / 16 + 1);
			for (int c = 0; c < copies; c++) {
				double[] p = pts[slot * ITEM_MAX_COPIES + c];
				double axisPos = p[0] + ITEM_AXIS_OFFSET;

				double x, y, z;
				if (SPIN_AROUND_Z) {
					x = p[1];
					y = p[2];
					z = axisPos;
				} else {
					x = axisPos;
					y = p[1];
					z = p[2];
				}

				ms.pushPose();
				ms.translate(0.5, 0.5, 0.5);
				ms.mulPose(Axis.YP.rotationDegrees(facingY));
				applySpin(ms, angle);
				ms.translate(x, y, z);
				ms.mulPose(Axis.XP.rotationDegrees((float) p[3]));
				ms.mulPose(Axis.YP.rotationDegrees((float) p[4]));
				ms.scale(ITEM_SCALE, ITEM_SCALE, ITEM_SCALE);
				mc.getItemRenderer().renderStatic(stack, ItemDisplayContext.GROUND, light, overlay, ms, buffer, level, 0);
				ms.popPose();
			}
		}
	}

	private void renderFluids(WindChamberBlockEntity be, PoseStack ms, MultiBufferSource buffer, int light) {
		List<FluidStack> fluids = be.getRenderedFluids();
		float total = 0;
		for (FluidStack f : fluids)
			total += f.getAmount();
		if (total < 1)
			return;

		float minXZ = WindChamberBlockEntity.FLUID_MIN_XZ;
		float maxXZ = WindChamberBlockEntity.FLUID_MAX_XZ;
		float minY = WindChamberBlockEntity.FLUID_MIN_Y;
		float totalHeight = be.getFluidSurface() - minY;

		float y0 = minY;
		for (FluidStack fluid : fluids) {
			float y1 = y0 + totalHeight * (fluid.getAmount() / total);
			NeoForgeCatnipServices.FLUID_RENDERER.renderFluidBox(fluid,
				minXZ, y0, minXZ, maxXZ, y1, maxXZ,
				buffer, ms, light, false, false);
			y0 = y1;
		}
	}

	@Override
	public int getViewDistance() {
		return 16;
	}
}