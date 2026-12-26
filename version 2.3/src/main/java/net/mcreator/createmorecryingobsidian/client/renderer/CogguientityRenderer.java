package net.mcreator.createmorecryingobsidian.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.createmorecryingobsidian.entity.CogguientityEntity;
import net.mcreator.createmorecryingobsidian.client.model.Modelcreate_cogwheel_entity;

public class CogguientityRenderer extends MobRenderer<CogguientityEntity, Modelcreate_cogwheel_entity<CogguientityEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("create_more_crying_obsidian:textures/entities/cog_entity_texture.png");

	public CogguientityRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelcreate_cogwheel_entity<CogguientityEntity>(context.bakeLayer(Modelcreate_cogwheel_entity.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(CogguientityEntity entity) {
		return entityTexture;
	}
}