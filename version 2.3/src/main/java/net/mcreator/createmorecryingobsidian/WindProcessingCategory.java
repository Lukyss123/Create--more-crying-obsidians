package net.mcreator.createmorecryingobsidian.compat.jei;

import java.util.ArrayList;
import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

import com.simibubi.create.AllPartialModels;
import com.simibubi.create.compat.jei.category.ProcessingViaFanCategory;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import com.simibubi.create.foundation.gui.AllGuiTextures;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;

import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.gui.element.GuiGameElement;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import net.mcreator.createmorecryingobsidian.WindProcessingRecipe;
import net.mcreator.createmorecryingobsidian.block.WindChamberBlock;
import net.mcreator.createmorecryingobsidian.block.entity.WindChamberBlockEntityRenderer;
import net.mcreator.createmorecryingobsidian.init.CreateMoreCryingObsidianModBlocks;

public class WindProcessingCategory extends ProcessingViaFanCategory<WindProcessingRecipe> {

	// ---- souřadnice -----
	public static final int BG_WIDTH = 200;
	public static final int BG_HEIGHT = 120;

	// vstupní mřížka
	private static final int INPUT_RIGHT_X = 50;
	private static final int INPUT_Y = 16;

	// 3D objekty 
	private static final float ROW_Y = 50f;
	private static final float FAN_X = 99f;
	private static final float CATALYST_X = 121f;
	private static final float CHAMBER_X = 141f;

	// hloubka 
	private static final float Z_BASE = 100f;            // fan
	private static final float CATALYST_Z_EXTRA = 40f;   // katalyzátor
	private static final float CHAMBER_Z_EXTRA = 80f;    // chamber

	private static final float BLOCK_SCALE = 22f;
	private static final float VIEW_ROTATE_X = -12.5f;
	private static final float VIEW_ROTATE_Y = 22.5f;

	// natočení bloků. 
	private static final double FAN_ROTATION = 195;
	private static final double CHAMBER_ROTATION = 195;
	private static final double CATALYST_ROTATION = 20;
	private static final double FAN_INNER_YAW = 180 - FAN_ROTATION;

	// nozzle v chamberu 
	private static final float NOZZLE_PREVIEW_RPM = 64f;
	private static final float NOZZLE_PREVIEW_SLOWDOWN = 10f;

	// podložka pod katalyzátorem
	private static final int LIGHT_OFFSET_X = -9;
	private static final int LIGHT_OFFSET_Y = 1;

	// výstupní řádek dole
	private static final int OUTPUT_Y = 98;


	private final BlockState catalystState;

	public WindProcessingCategory(Info<WindProcessingRecipe> info, BlockState catalystState) {
		super(info);
		this.catalystState = catalystState;
	}

	private static BlockState fanState() {
		return BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "encased_fan")).defaultBlockState();
	}

	private static int windVariation(BlockState catalyst) {
		if (catalyst == null)
			return 1; 
		Block b = catalyst.getBlock();
		if (b == Blocks.SOUL_FIRE) return 2;
		if (b == Blocks.WATER) return 3;
		if (b == Blocks.LAVA) return 4;
		if (b == Blocks.FIRE) return 5;
		return 1;
	}

	private static List<ItemStack> withCount(Ingredient ingredient, int count) {
		List<ItemStack> list = new ArrayList<>();
		for (ItemStack s : ingredient.getItems()) {
			ItemStack copy = s.copy();
			copy.setCount(count);
			list.add(copy);
		}
		return list;
	}

	private static int gridX(int index) {
		return INPUT_RIGHT_X - (index % 3) * 19;
	}

	private static int gridY(int index) {
		return INPUT_Y + (index / 3) * 19;
	}

	@Override
	public void setRecipe(IRecipeLayoutBuilder builder, WindProcessingRecipe recipe, IFocusGroup focuses) {
		List<WindProcessingRecipe.Input> itemInputs = recipe.getInputs();
		List<WindProcessingRecipe.FluidInput> fluidInputs = recipe.getFluidInputs();

		int idx = 0;
		for (WindProcessingRecipe.Input input : itemInputs) {
			builder.addSlot(RecipeIngredientRole.INPUT, gridX(idx), gridY(idx))
				.setBackground(getRenderedSlot(input.consumeChance()), -1, -1)
				.addIngredients(VanillaTypes.ITEM_STACK, withCount(input.ingredient(), input.count()))
				.addRichTooltipCallback((view, tooltip) -> {
					if (input.consumeChance() < 1.0f) {
						int pct = (int) (input.consumeChance() * 100);
						tooltip.add(Component.literal("Consumed " + (pct == 0 ? "rarely" : pct + "% of the time"))
							.withStyle(ChatFormatting.GOLD));
					}
				});
			idx++;
		}
		for (WindProcessingRecipe.FluidInput fluidInput : fluidInputs) {
			SizedFluidIngredient sized = SizedFluidIngredient.of(fluidInput.fluid(), fluidInput.amount());
			addFluidSlot(builder, gridX(idx), gridY(idx), sized)
				.addRichTooltipCallback((view, tooltip) -> {
					if (fluidInput.consumeChance() < 1.0f) {
						int pct = (int) (fluidInput.consumeChance() * 100);
						tooltip.add(Component.literal("Consumed " + (pct == 0 ? "rarely" : pct + "% of the time"))
							.withStyle(ChatFormatting.GOLD));
					}
				});
			idx++;
		}

		List<WindProcessingRecipe.Result> itemResults = recipe.getResults();
		List<WindProcessingRecipe.FluidResult> fluidResults = recipe.getFluidResults();
		int totalOutputs = itemResults.size() + fluidResults.size();
		int rowWidthPx = (Math.min(totalOutputs, 6) - 1) * 19 + 18;
		int outputStartX = (BG_WIDTH - rowWidthPx) / 2;

		idx = 0;
		for (WindProcessingRecipe.Result result : itemResults) {
			int x = outputStartX + (idx % 6) * 19;
			int y = OUTPUT_Y + (idx / 6) * 19;
			builder.addSlot(RecipeIngredientRole.OUTPUT, x, y)
				.setBackground(getRenderedSlot(result.chance()), -1, -1)
				.addItemStack(result.item())
				.addRichTooltipCallback((view, tooltip) -> {
					if (result.chance() < 1.0f) {
						int pct = (int) (result.chance() * 100);
						tooltip.add(Component.literal("Chance to produce: " + (pct == 0 ? "rare" : pct + "%")).withStyle(ChatFormatting.GOLD));
					}
				});
			idx++;
		}
		for (WindProcessingRecipe.FluidResult fluidResult : fluidResults) {
			int x = outputStartX + (idx % 6) * 19;
			int y = OUTPUT_Y + (idx / 6) * 19;
			FluidStack stack = fluidResult.fluid();
			addFluidSlot(builder, x, y, stack)
				.addRichTooltipCallback((view, tooltip) -> {
					if (fluidResult.chance() < 1.0f) {
						int pct = (int) (fluidResult.chance() * 100);
						tooltip.add(Component.literal("Chance to produce: " + (pct == 0 ? "rare" : pct + "%")).withStyle(ChatFormatting.GOLD));
					}
				});
			idx++;
		}
	}

	@Override
	protected void renderWidgets(GuiGraphics graphics, WindProcessingRecipe recipe, double mouseX, double mouseY) {
	}

	@Override
	protected void renderAttachedBlock(GuiGraphics graphics) {
	}

	private void renderBlock(GuiGraphics graphics, BlockState state, float x, float y, float z, double blockRotationY) {
		PoseStack ms = graphics.pose();
		ms.pushPose();
		ms.translate(x, y, z);
		ms.mulPose(Axis.XP.rotationDegrees(VIEW_ROTATE_X));
		ms.mulPose(Axis.YP.rotationDegrees(VIEW_ROTATE_Y));
		GuiGameElement.of(state)
			.rotateBlock(0, blockRotationY, 0)
			.scale(BLOCK_SCALE)
			.lighting(AnimatedKinetics.DEFAULT_LIGHTING)
			.render(graphics);
		ms.popPose();
	}

	private void renderFan(GuiGraphics graphics, float x, float y, float z) {
		PoseStack ms = graphics.pose();
		ms.pushPose();
		ms.translate(x, y, z);
		ms.mulPose(Axis.XP.rotationDegrees(VIEW_ROTATE_X));
		ms.mulPose(Axis.YP.rotationDegrees(VIEW_ROTATE_Y));

		AnimatedKinetics.defaultBlockElement(AllPartialModels.ENCASED_FAN_INNER)
			.rotateBlock(180, FAN_INNER_YAW, AnimatedKinetics.getCurrentAngle() * 16)
			.scale(BLOCK_SCALE)
			.render(graphics);

		GuiGameElement.of(fanState())
			.rotateBlock(0, FAN_ROTATION, 0)
			.scale(BLOCK_SCALE)
			.lighting(AnimatedKinetics.DEFAULT_LIGHTING)
			.render(graphics);
		ms.popPose();
	}

	private void renderNozzle(GuiGraphics graphics, float x, float y, float z) {
		Minecraft mc = Minecraft.getInstance();
		BakedModel model = mc.getModelManager().getModel(WindChamberBlockEntityRenderer.NOZZLE_MODEL);
		if (model == mc.getModelManager().getMissingModel())
			return;

		Level level = mc.level;
		float time = level == null ? 0f : AnimationTickHolder.getRenderTime(level);
		float angle = (time * NOZZLE_PREVIEW_RPM * 3f / 10f / NOZZLE_PREVIEW_SLOWDOWN) % 360f;
		boolean spinZ = WindChamberBlockEntityRenderer.SPIN_AROUND_Z;
		float nozzleScale = WindChamberBlockEntityRenderer.NOZZLE_SCALE;

		PoseStack ms = graphics.pose();
		ms.pushPose();
		ms.translate(x, y, z);
		ms.mulPose(Axis.XP.rotationDegrees(VIEW_ROTATE_X));
		ms.mulPose(Axis.YP.rotationDegrees(VIEW_ROTATE_Y));
		ms.scale(BLOCK_SCALE, -BLOCK_SCALE, BLOCK_SCALE);
		ms.translate(0.5, 0.5, 0.5);
		ms.mulPose(Axis.YP.rotationDegrees((float) CHAMBER_ROTATION));
		ms.mulPose((spinZ ? Axis.ZP : Axis.XP).rotationDegrees(angle));
		if (WindChamberBlockEntityRenderer.NOZZLE_MODEL_IS_VERTICAL)
			ms.mulPose((spinZ ? Axis.XP : Axis.ZP).rotationDegrees(90f));
		ms.scale(nozzleScale, nozzleScale, nozzleScale);
		ms.translate(-0.5, -0.5, -0.5);

		MultiBufferSource.BufferSource buffers = graphics.bufferSource();
		VertexConsumer consumer = buffers.getBuffer(RenderType.cutout());
		RandomSource random = RandomSource.create(42L);
		PoseStack.Pose pose = ms.last();
		for (int i = 0; i <= 6; i++) {
			Direction side = i == 6 ? null : Direction.from3DDataValue(i);
			for (BakedQuad quad : model.getQuads(null, side, random, ModelData.EMPTY, null))
				consumer.putBulkData(pose, quad, 1f, 1f, 1f, 1f, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
		}
		buffers.endBatch(RenderType.cutout());
		ms.popPose();
	}

	@Override
	public void draw(WindProcessingRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
		if (catalystState != null)
			AllGuiTextures.JEI_LIGHT.render(graphics, (int) CATALYST_X + LIGHT_OFFSET_X, (int) ROW_Y + LIGHT_OFFSET_Y);

		renderFan(graphics, FAN_X, ROW_Y, Z_BASE);

		if (catalystState != null)
			renderBlock(graphics, catalystState, CATALYST_X, ROW_Y + 5, Z_BASE + CATALYST_Z_EXTRA, CATALYST_ROTATION);

		BlockState chamberState = CreateMoreCryingObsidianModBlocks.WIND_CHAMBER.get().defaultBlockState()
			.setValue(WindChamberBlock.WIND_VARIATION, windVariation(catalystState));
		float chamberZ = Z_BASE + CATALYST_Z_EXTRA + CHAMBER_Z_EXTRA;
		renderBlock(graphics, chamberState, CHAMBER_X, ROW_Y + 10, chamberZ, CHAMBER_ROTATION);
		renderNozzle(graphics, CHAMBER_X, ROW_Y + 10, chamberZ);
	}

	@Override
	protected AllGuiTextures getBlockShadow() {
		return AllGuiTextures.JEI_LIGHT;
	}
}