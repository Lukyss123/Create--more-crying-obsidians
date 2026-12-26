// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelcreate_cogwheel_entity3<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "create_cogwheel_entity3"), "main");
	private final ModelPart shield;
	private final ModelPart bb_main;

	public Modelcreate_cogwheel_entity3(ModelPart root) {
		this.shield = root.getChild("shield");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition shield = partdefinition.addOrReplaceChild("shield", CubeListBuilder.create(),
				PartPose.offset(1.0F, 8.5F, 3.0F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition GearCaseOuter_r1 = bb_main.addOrReplaceChild("GearCaseOuter_r1",
				CubeListBuilder.create().texOffs(42, 6)
						.addBox(-4.0F, -2.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 21)
						.addBox(-6.0F, -1.45F, -6.0F, 12.0F, 2.9F, 12.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-1.5F, -1.5F, -9.0F, 3.0F, 3.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(0, 36)
						.addBox(-9.0F, -1.5F, -1.5F, 18.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(42, 36)
						.addBox(-2.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, 0.0F, 1.0472F, 0.0F));

		PartDefinition Gear3_r1 = bb_main.addOrReplaceChild("Gear3_r1",
				CubeListBuilder.create().texOffs(42, 0).addBox(-9.0F, -1.5F, -1.5F, 18.0F, 3.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, 3.1416F, 1.309F, 3.1416F));

		PartDefinition Gear2_r1 = bb_main
				.addOrReplaceChild("Gear2_r1",
						CubeListBuilder.create().texOffs(0, 42).addBox(-9.0F, -1.5F, -1.5F, 18.0F, 3.0F, 3.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, 0.0F, 0.2618F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		shield.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}