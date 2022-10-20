// Made with Blockbench 4.4.1
// Exported for Minecraft version 1.17 - 1.18 with Mojang mappings
// Paste this class into your mod and generate all required imports


public class rat<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "rat"), "main");
	private final ModelPart head;
	private final ModelPart l_leg;
	private final ModelPart l_leg_2;
	private final ModelPart r_leg_2;
	private final ModelPart r_leg;
	private final ModelPart hvost;
	private final ModelPart bb_main;

	public rat(ModelPart root) {
		this.head = root.getChild("head");
		this.l_leg = root.getChild("l_leg");
		this.l_leg_2 = root.getChild("l_leg_2");
		this.r_leg_2 = root.getChild("r_leg_2");
		this.r_leg = root.getChild("r_leg");
		this.hvost = root.getChild("hvost");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, 22.25F, -2.5F));

		PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(6, 7).addBox(-1.5F, -1.3F, 1.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(6, 6).addBox(0.5F, -1.3F, 1.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(8, 0).addBox(-0.5F, -0.3F, -0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, 0.3054F, 0.0F, 0.0F));

		PartDefinition l_leg = partdefinition.addOrReplaceChild("l_leg", CubeListBuilder.create().texOffs(0, 2).addBox(-1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.75F, 23.5F, -1.5F));

		PartDefinition l_leg_2 = partdefinition.addOrReplaceChild("l_leg_2", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.75F, 23.5F, 1.5F));

		PartDefinition r_leg_2 = partdefinition.addOrReplaceChild("r_leg_2", CubeListBuilder.create().texOffs(0, 6).addBox(0.0F, -0.5F, 2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.75F, 23.5F, -1.5F));

		PartDefinition r_leg = partdefinition.addOrReplaceChild("r_leg", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, -0.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.75F, 23.5F, 1.5F));

		PartDefinition hvost = partdefinition.addOrReplaceChild("hvost", CubeListBuilder.create(), PartPose.offset(0.0F, 22.2595F, 2.0942F));

		PartDefinition cube_r2 = hvost.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(6, 6).addBox(-0.4F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 1.5F, 4.25F, -0.044F, 0.1308F, -0.0057F));

		PartDefinition cube_r3 = hvost.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 6).addBox(-0.5F, 0.1F, -3.65F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.7905F, 3.1058F, -0.4363F, 0.0F, 0.0F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.5F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(9, 10).addBox(-0.5F, -2.25F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		l_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		l_leg_2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		r_leg_2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		r_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hvost.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}