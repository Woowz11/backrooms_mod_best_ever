// Made with Blockbench 4.4.1
// Exported for Minecraft version 1.17 - 1.18 with Mojang mappings
// Paste this class into your mod and generate all required imports


public class villy_angry<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "villy_angry"), "main");
	private final ModelPart head;
	private final ModelPart r_arm;
	private final ModelPart r_leg;
	private final ModelPart l_arm;
	private final ModelPart l_leg;
	private final ModelPart bb_main;

	public villy_angry(ModelPart root) {
		this.head = root.getChild("head");
		this.r_arm = root.getChild("r_arm");
		this.r_leg = root.getChild("r_leg");
		this.l_arm = root.getChild("l_arm");
		this.l_leg = root.getChild("l_leg");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(1.5621F, -13.1496F, -11.2437F));

		PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(8, 0).addBox(-5.0F, -6.0241F, -0.1173F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0099F, -3.7209F, -0.6913F, 0.2491F, 0.0642F, 0.0142F));

		PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(33, 35).addBox(-2.0F, 4.0F, -1.25F, 4.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(21, 19).addBox(-3.0F, -2.0F, -1.25F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0099F, -3.7209F, -0.6913F, 0.1182F, 0.0642F, 0.0142F));

		PartDefinition r_arm = partdefinition.addOrReplaceChild("r_arm", CubeListBuilder.create(), PartPose.offset(2.8708F, -12.5712F, -0.8207F));

		PartDefinition cube_r3 = r_arm.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(32, 6).addBox(-0.5F, -2.5575F, -1.7028F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(23.6405F, 12.9317F, -3.5671F, -2.5042F, -0.3427F, 0.1504F));

		PartDefinition cube_r4 = r_arm.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(43, 19).addBox(-0.5F, -1.6695F, -0.7914F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(24.5929F, 15.7989F, -7.4111F, -0.2353F, -0.3427F, 0.1504F));

		PartDefinition cube_r5 = r_arm.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(32, 43).addBox(-0.5F, -1.6695F, -1.3914F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.6405F, 12.9317F, -3.5671F, -1.0643F, -0.3427F, 0.1504F));

		PartDefinition cube_r6 = r_arm.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(12, 41).addBox(-1.143F, 3.2547F, -7.2072F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(26.9492F, 14.7811F, 0.5853F, -0.8196F, -0.8035F, 2.0488F));

		PartDefinition cube_r7 = r_arm.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(42, 42).addBox(-1.143F, 2.7547F, -7.2072F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.8961F, 11.8074F, -0.4409F, -2.085F, -0.8035F, 2.0488F));

		PartDefinition cube_r8 = r_arm.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(40, 0).addBox(-1.143F, 3.786F, 1.9244F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(18.8961F, 11.8074F, -0.4409F, 2.7583F, -0.8035F, 2.0488F));

		PartDefinition cube_r9 = r_arm.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(16, 41).addBox(-5.0194F, 1.4659F, -1.8672F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.8961F, 11.8074F, -0.4409F, -3.1093F, -0.0424F, -3.0566F));

		PartDefinition cube_r10 = r_arm.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(36, 12).addBox(-0.5194F, -0.5049F, 4.1145F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(18.8961F, 11.8074F, -0.4409F, 1.7538F, 0.0113F, 2.0931F));

		PartDefinition cube_r11 = r_arm.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(4, 0).addBox(-1.143F, -23.2762F, 0.008F, 1.0F, 28.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.8961F, 11.8074F, -0.4409F, -3.0449F, -0.8035F, 2.0488F));

		PartDefinition r_leg = partdefinition.addOrReplaceChild("r_leg", CubeListBuilder.create(), PartPose.offset(3.7203F, -8.2566F, 5.4885F));

		PartDefinition cube_r12 = r_leg.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(20, 30).addBox(-7.4F, -4.9F, -0.7F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.75F, 36.0F, -3.5F, 0.0514F, -0.1384F, 0.0109F));

		PartDefinition cube_r13 = r_leg.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(24, 14).addBox(-2.5795F, 8.7034F, -0.7687F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(16, 22).addBox(-1.5795F, -4.2966F, -1.2687F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4805F, 18.4355F, -6.1092F, 0.6179F, 1.0463F, 0.4149F));

		PartDefinition cube_r14 = r_leg.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(28, 0).addBox(-0.5F, -8.0F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6566F, 7.6837F, -3.387F, -0.4338F, 0.0012F, 0.0921F));

		PartDefinition l_arm = partdefinition.addOrReplaceChild("l_arm", CubeListBuilder.create(), PartPose.offset(-0.8792F, -12.8212F, -0.3207F));

		PartDefinition cube_r15 = l_arm.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(8, 10).addBox(-0.5F, -2.5575F, -1.7028F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(-25.8321F, 10.1817F, -4.0671F, -2.5042F, 0.3427F, -0.0195F));

		PartDefinition cube_r16 = l_arm.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(42, 12).addBox(-0.5F, -1.6695F, -0.7914F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-26.7845F, 13.0489F, -7.9111F, -0.2353F, 0.3427F, -0.0195F));

		PartDefinition cube_r17 = l_arm.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(42, 26).addBox(-0.5F, -1.6695F, -1.3914F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-25.8321F, 10.1817F, -4.0671F, -1.0643F, 0.3427F, -0.0195F));

		PartDefinition cube_r18 = l_arm.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(28, 36).addBox(0.143F, 3.2547F, -7.2072F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-29.1408F, 12.0311F, 0.0853F, -0.8196F, 0.8035F, -1.9179F));

		PartDefinition cube_r19 = l_arm.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(39, 18).addBox(0.143F, 2.7547F, -7.2072F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.0877F, 9.0574F, -0.9409F, -2.085F, 0.8035F, -1.9179F));

		PartDefinition cube_r20 = l_arm.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(20, 30).addBox(0.143F, 3.786F, 1.9244F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(-21.0877F, 9.0574F, -0.9409F, 2.7583F, 0.8035F, -1.9179F));

		PartDefinition cube_r21 = l_arm.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(8, 41).addBox(4.0194F, 1.4659F, -1.8672F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.0877F, 9.0574F, -0.9409F, -3.1093F, 0.0424F, -3.0957F));

		PartDefinition cube_r22 = l_arm.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(32, 0).addBox(-0.4806F, -0.5049F, 4.1145F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(-21.0877F, 9.0574F, -0.9409F, 1.7538F, -0.0113F, -1.9622F));

		PartDefinition cube_r23 = l_arm.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(0, 0).addBox(0.143F, -23.2762F, 0.008F, 1.0F, 28.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.0877F, 9.0574F, -0.9409F, -3.0449F, 0.8035F, -1.9179F));

		PartDefinition l_leg = partdefinition.addOrReplaceChild("l_leg", CubeListBuilder.create(), PartPose.offset(-2.9703F, -8.0066F, 4.2385F));

		PartDefinition cube_r24 = l_leg.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(27, 12).addBox(5.4F, -4.9F, 1.4F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.25F, 35.75F, -3.25F, 0.0514F, 0.1384F, -0.0109F));

		PartDefinition cube_r25 = l_leg.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(20, 10).addBox(1.5795F, 9.7034F, -1.2687F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(8, 22).addBox(0.5795F, -3.2966F, -1.7687F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9805F, 18.1855F, -5.8592F, 0.9056F, -0.9307F, -0.6541F));

		PartDefinition cube_r26 = l_leg.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(12, 22).addBox(-0.5F, -9.0F, -0.5F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1566F, 7.4337F, -3.137F, -0.4338F, -0.0012F, -0.0921F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r27 = bb_main.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(20, 28).addBox(-3.9106F, 4.0067F, -1.0103F, 8.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F))
		.texOffs(29, 30).addBox(-1.9106F, 4.0067F, -2.0103F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4448F, -34.7763F, 1.4141F, 1.0999F, -0.0457F, 0.0857F));

		PartDefinition cube_r28 = bb_main.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(0, 25).addBox(0.3116F, -5.1379F, 2.2505F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 37).addBox(-2.6884F, -5.1379F, -1.7495F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(8, 10).addBox(-1.6884F, -5.1379F, -1.7495F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4448F, -34.7763F, 1.4141F, 0.8426F, -0.1769F, 0.2017F));

		PartDefinition cube_r29 = bb_main.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(32, 0).addBox(-1.0041F, 1.2467F, -3.434F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(1.7333F, -36.8281F, -7.2577F, -0.7092F, -0.0401F, 0.0201F));

		PartDefinition cube_r30 = bb_main.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(32, 6).addBox(-1.0041F, -0.8591F, -3.1818F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(20, 36).addBox(-1.0041F, -0.8591F, 0.8182F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7333F, -36.8281F, -7.2577F, 1.2979F, -0.0401F, 0.0201F));

		PartDefinition cube_r31 = bb_main.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(20, 10).addBox(-0.7358F, 2.2634F, -1.5525F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4448F, -34.7763F, 1.4141F, 1.1871F, -0.0457F, 0.0857F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		r_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		r_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		l_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		l_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}