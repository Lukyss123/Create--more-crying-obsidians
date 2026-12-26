package net.mcreator.createmorecryingobsidian.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.createmorecryingobsidian.entity.Cogguientity3Entity;
import net.mcreator.createmorecryingobsidian.client.model.Modelcreate_cogwheel_entity3;

public class Cogguientity3Renderer extends MobRenderer<Cogguientity3Entity, Modelcreate_cogwheel_entity3<Cogguientity3Entity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("create_more_crying_obsidian:textures/entities/cog_entity_texture.png");

	public Cogguientity3Renderer(EntityRendererProvider.Context context) {
		super(context, new Modelcreate_cogwheel_entity3<Cogguientity3Entity>(context.bakeLayer(Modelcreate_cogwheel_entity3.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(Cogguientity3Entity entity) {
		return entityTexture;
	}
}