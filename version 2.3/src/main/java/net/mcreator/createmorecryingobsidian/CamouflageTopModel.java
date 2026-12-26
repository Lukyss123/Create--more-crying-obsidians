package net.mcreator.createmorecryingobsidian.custom;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.ChunkRenderTypeSet;
import net.neoforged.neoforge.client.model.BakedModelWrapper;
import net.neoforged.neoforge.client.model.data.ModelData;

import net.mcreator.createmorecryingobsidian.block.entity.CamoKineticBlockEntity;

import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CamouflageTopModel extends BakedModelWrapper<BakedModel> {

	private static final Direction[] FACES = { Direction.UP, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST, Direction.DOWN };

	// když je vrch pokrytý aspoň z poloviny, použije se jako první
	private static final float TOP_PREFERRED_AREA = 0.5f;

	public CamouflageTopModel(BakedModel original) {
		super(original);
	}

	// true, pokud je plocha směřující nahoru ve výšce vrchu bloku (všechny 4 vrcholy y >= 0.99)
	private static boolean isTopLayerQuad(BakedQuad quad) {
		if (quad.getDirection() != Direction.UP)
			return false;
		int[] v = quad.getVertices();
		for (int i = 0; i < 4; i++) {
			float y = Float.intBitsToFloat(v[i * 8 + 1]);
			if (y < 0.99f)
				return false;
		}
		return true;
	}

	// všechny plochy modelu směřující do dané strany (z cullface i bez něj, proto fungují i neplné bloky)
	private static List<BakedQuad> faceQuads(BakedModel model, BlockState state, Direction face, RandomSource rand, @Nullable RenderType renderType) {
		List<BakedQuad> out = new ArrayList<>(model.getQuads(state, face, rand, ModelData.EMPTY, renderType));
		for (BakedQuad quad : model.getQuads(state, null, rand, ModelData.EMPTY, renderType)) {
			if (quad.getDirection() == face)
				out.add(quad);
		}
		return out;
	}

	// celkový obsah ploch
	private static float area(List<BakedQuad> quads) {
		float total = 0;
		for (BakedQuad quad : quads) {
			int[] v = quad.getVertices();
			float minX = Float.MAX_VALUE, minY = Float.MAX_VALUE, minZ = Float.MAX_VALUE;
			float maxX = -Float.MAX_VALUE, maxY = -Float.MAX_VALUE, maxZ = -Float.MAX_VALUE;
			for (int i = 0; i < 4; i++) {
				float x = Float.intBitsToFloat(v[i * 8]);
				float y = Float.intBitsToFloat(v[i * 8 + 1]);
				float z = Float.intBitsToFloat(v[i * 8 + 2]);
				minX = Math.min(minX, x);
				maxX = Math.max(maxX, x);
				minY = Math.min(minY, y);
				maxY = Math.max(maxY, y);
				minZ = Math.min(minZ, z);
				maxZ = Math.max(maxZ, z);
			}
			switch (quad.getDirection().getAxis()) {
				case X -> total += (maxY - minY) * (maxZ - minZ);
				case Y -> total += (maxX - minX) * (maxZ - minZ);
				default -> total += (maxX - minX) * (maxY - minY);
			}
		}
		return total;
	}

	// vybere stranu: první je vrch (pokud je dost pokrytý), jinak strana s největší plochou.
	// Další kliknutí přepíná mezi ostatními neprázdnými stranami.
	@Nullable
	private static Direction pickFace(BakedModel camoModel, BlockState camo, RandomSource rand, int steps) {
		List<Direction> faces = new ArrayList<>();
		float bestArea = 0;
		int bestIndex = 0;
		int topIndex = -1;
		float topArea = 0;
		for (Direction face : FACES) {
			float a = area(faceQuads(camoModel, camo, face, rand, null));
			if (a > 0.001f) {
				if (face == Direction.UP) {
					topIndex = faces.size();
					topArea = a;
				}
				if (a > bestArea + 0.001f) {
					bestArea = a;
					bestIndex = faces.size();
				}
				faces.add(face);
			}
		}
		if (faces.isEmpty())
			return null;
		int startIndex = (topIndex >= 0 && topArea >= TOP_PREFERRED_AREA) ? topIndex : bestIndex;
		return faces.get((startIndex + steps) % faces.size());
	}

	// přetočí plochu dané strany tak, aby ležela nahoře, a srovná ji na výšku 1.0
	private static BakedQuad flattenToTop(BakedQuad quad, Direction face) {
		int[] old = quad.getVertices();
		int[] v = old.clone();
		for (int i = 0; i < 4; i++) {
			float x = Float.intBitsToFloat(old[i * 8]);
			float y = Float.intBitsToFloat(old[i * 8 + 1]);
			float z = Float.intBitsToFloat(old[i * 8 + 2]);
			float nx, nz;
			switch (face) {
				case NORTH -> { nx = x; nz = y; }
				case SOUTH -> { nx = x; nz = 1 - y; }
				case EAST -> { nx = 1 - y; nz = z; }
				case WEST -> { nx = y; nz = z; }
				case DOWN -> { nx = x; nz = 1 - z; }
				default -> { nx = x; nz = z; } // UP
			}
			v[i * 8] = Float.floatToRawIntBits(nx);
			v[i * 8 + 1] = Float.floatToRawIntBits(1.0f);
			v[i * 8 + 2] = Float.floatToRawIntBits(nz);
			v[i * 8 + 7] = 0x7F00; // normála nahoru
		}
		return new BakedQuad(v, quad.getTintIndex(), Direction.UP, quad.getSprite(), quad.isShade());
	}

	@Override
	public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand, ModelData data, @Nullable RenderType renderType) {
		BlockState camo = data.get(CamoKineticBlockEntity.CAMO_PROPERTY);
		if (camo == null)
			return super.getQuads(state, side, rand, data, renderType);

		Integer rotation = data.get(CamoKineticBlockEntity.CAMO_ROTATION_PROPERTY);
		int steps = rotation == null ? 0 : rotation;

		BakedModel camoModel = Minecraft.getInstance().getBlockRenderer().getBlockModel(camo);
		List<BakedQuad> result = new ArrayList<>();

		// původní model, vynechá se jen vrchní plocha ve výšce vrchu
		for (BakedQuad quad : super.getQuads(state, side, rand, data, renderType)) {
			if (!isTopLayerQuad(quad))
				result.add(quad);
		}

		// plocha použitého bloku
		if (side == Direction.UP && (renderType == null || camoModel.getRenderTypes(camo, rand, ModelData.EMPTY).contains(renderType))) {
			Direction face = pickFace(camoModel, camo, rand, steps);
			if (face != null) {
				for (BakedQuad quad : faceQuads(camoModel, camo, face, rand, renderType)) {
					result.add(flattenToTop(quad, face));
				}
			}
		}
		return result;
	}

	@Override
	public ChunkRenderTypeSet getRenderTypes(BlockState state, RandomSource rand, ModelData data) {
		ChunkRenderTypeSet base = super.getRenderTypes(state, rand, data);
		BlockState camo = data.get(CamoKineticBlockEntity.CAMO_PROPERTY);
		if (camo == null)
			return base;
		BakedModel camoModel = Minecraft.getInstance().getBlockRenderer().getBlockModel(camo);
		return ChunkRenderTypeSet.union(base, camoModel.getRenderTypes(camo, rand, ModelData.EMPTY));
	}
}