package net.mcreator.createmorecryingobsidian.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.createmorecryingobsidian.entity.Cogguientity2Entity;
import net.mcreator.createmorecryingobsidian.client.model.Modelcreate_cogwheel_entity2;

public class Cogguientity2Renderer extends MobRenderer<Cogguientity2Entity, Modelcreate_cogwheel_entity2<Cogguientity2Entity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("create_more_crying_obsidian:textures/entities/cog_entity_texture.png");

	public Cogguientity2Renderer(EntityRendererProvider.Context context) {
		super(context, new Modelcreate_cogwheel_entity2<Cogguientity2Entity>(context.bakeLayer(Modelcreate_cogwheel_entity2.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(Cogguientity2Entity entity) {
		return entityTexture;
	}
}