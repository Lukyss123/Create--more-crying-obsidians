package net.mcreator.createmorecryingobsidian.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.createmorecryingobsidian.entity.CoatedAxeEntityEntity;
import net.mcreator.createmorecryingobsidian.client.model.ModelAxe_entit;

import com.mojang.blaze3d.vertex.PoseStack;

public class CoatedAxeEntityRenderer extends MobRenderer<CoatedAxeEntityEntity, ModelAxe_entit<CoatedAxeEntityEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("create_more_crying_obsidian:textures/entities/axe_enity_texture.png");

	public CoatedAxeEntityRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelAxe_entit<CoatedAxeEntityEntity>(context.bakeLayer(ModelAxe_entit.LAYER_LOCATION)), 0.1f);
	}

	@Override
	protected void scale(CoatedAxeEntityEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(2.5f, 2.5f, 2.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(CoatedAxeEntityEntity entity) {
		return entityTexture;
	}
}