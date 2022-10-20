// Made with Blockbench 4.3.1
// Exported for Minecraft version 1.17 - 1.18 with Mojang mappings
// Paste this class into your mod and generate all required imports


public class radio_monster<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "radio_monster"), "main");
	private final ModelPart leg;
	private final ModelPart head;
	private final ModelPart leg2;
	private final ModelPart leg3;
	private final ModelPart bb_main;

	public radio_monster(ModelPart root) {
		this.leg = root.getChild("leg");
		this.head = root.getChild("head");
		this.leg2 = root.getChild("leg2");
		this.leg3 = root.getChild("leg3");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition leg = partdefinition.addOrReplaceChild("leg", CubeListBuilder.create(), PartPose.offset(2.0701F, 1.8104F, -1.7198F));

		PartDefinition cube_r1 = leg.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(15, 0).addBox(-1.0F, -2.0F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(16, 27).addBox(-1.0F, 2.0F, -0.5F, 1.0F, 15.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(1.0F, 1.0F, 0.0F, -0.8066F, -0.2937F, -0.0797F));

		PartDefinition cube_r2 = leg.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 10).addBox(-0.4015F, -1.3452F, -0.493F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0018F, 21.766F, -6.7038F, -1.5355F, 0.5611F, 0.0179F));

		PartDefinition cube_r3 = leg.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(23, 11).addBox(-3.2037F, -1.3457F, -0.493F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0018F, 21.766F, -6.7038F, -1.5407F, -0.1367F, -0.005F));

		PartDefinition cube_r4 = leg.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(15, 11).addBox(-2.198F, -0.684F, -0.493F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(4.0018F, 21.766F, -6.7038F, -1.4753F, -1.2524F, -0.0916F));

		PartDefinition cube_r5 = leg.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(39, 0).addBox(-1.5F, 3.1F, -6.0F, 3.0F, 0.0F, 13.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-0.5F, 2.6F, -6.0F, 1.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.892F, 14.2335F, -4.4772F, -1.3127F, -0.2937F, -0.0797F));

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(-1.5126F, -0.2708F, -4.2971F));

		PartDefinition cube_r6 = head.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -3.0F, -0.0176F, -0.0015F, 0.0438F));

		PartDefinition cube_r7 = head.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(10, 2).addBox(-0.5F, -1.7F, 0.3F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4393F, 1.4576F, -3.3222F, -0.0174F, -0.0027F, -0.026F));

		PartDefinition cube_r8 = head.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(24, 14).addBox(-5.5F, -8.5916F, 1.8984F, 11.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 27).addBox(-2.5F, -4.5916F, -0.1016F, 5.0F, 6.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(35, 24).addBox(-1.5F, -1.5916F, -2.1016F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0126F, -1.3519F, -0.9138F, -0.1028F, 0.0199F, 0.191F));

		PartDefinition leg2 = partdefinition.addOrReplaceChild("leg2", CubeListBuilder.create(), PartPose.offset(-2.5431F, 13.5635F, -2.7257F));

		PartDefinition cube_r9 = leg2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(33, 7).addBox(-0.2F, -0.5F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 10.0F, 0.5F, 0.0609F, -0.1794F, 0.0927F));

		PartDefinition cube_r10 = leg2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(20, 27).addBox(-0.9F, -5.3F, 0.7F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0431F, 4.007F, -0.5213F, 0.217F, -0.0226F, 0.1023F));

		PartDefinition leg3 = partdefinition.addOrReplaceChild("leg3", CubeListBuilder.create(), PartPose.offset(-0.5F, 13.5705F, -2.747F));

		PartDefinition cube_r11 = leg3.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 14).addBox(2.1F, -5.0F, 0.7F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 4.0F, -0.5F, 0.2143F, 0.0413F, -0.1875F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r12 = bb_main.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(54, 51).addBox(-0.5F, -4.9F, -2.8F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -20.8227F, 2.9031F, 0.176F, 0.1289F, 0.0229F));

		PartDefinition cube_r13 = bb_main.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(58, 0).addBox(-1.55F, -3.6F, 1.4F, 3.0F, 21.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(24, 24).addBox(-0.55F, -3.6F, 0.9F, 1.0F, 21.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 30).addBox(-1.55F, -7.6F, -0.1F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.75F, -16.0152F, -1.3264F, 0.3483F, -0.0239F, 0.0656F));

		PartDefinition cube_r14 = bb_main.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 41).mirror().addBox(-3.0F, -4.0F, -2.5F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(32, 33).mirror().addBox(0.0F, -4.0F, -2.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.7527F, -19.1063F, -6.8307F, 0.1828F, -0.3006F, -0.0547F));

		PartDefinition cube_r15 = bb_main.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 41).addBox(0.0F, -4.0F, -2.5F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(32, 33).addBox(0.0F, -4.0F, -2.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7508F, -19.1062F, -6.8313F, 0.1828F, 0.3006F, 0.0547F));

		PartDefinition cube_r16 = bb_main.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(10, 36).addBox(-0.5F, -4.0F, -0.3F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.2F, -35.3908F, 0.238F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r17 = bb_main.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(28, 37).addBox(-1.2F, -3.7F, 0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -28.3538F, -0.4557F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r18 = bb_main.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -7.0F, 2.5F, 3.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 14).addBox(-3.5F, -7.0F, -2.5F, 7.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -17.0F, -1.5F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r19 = bb_main.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(8, 0).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8658F, -17.7772F, -4.6833F, 0.1615F, -0.0665F, 0.3873F));

		PartDefinition cube_r20 = bb_main.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(9, 9).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.25F, -20.9107F, -5.2358F, 0.1705F, 0.0376F, -0.215F));

		PartDefinition cube_r21 = bb_main.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(9, 11).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.25F, -19.4335F, -4.9754F, 0.1343F, -0.1119F, 0.6906F));

		PartDefinition cube_r22 = bb_main.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(19, 14).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.25F, -17.9563F, -4.7149F, 0.1744F, 0.0076F, -0.043F));

		PartDefinition cube_r23 = bb_main.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(15, 7).addBox(-1.5F, 1.4084F, -0.1016F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -25.6226F, -5.2109F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r24 = bb_main.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(35, 34).addBox(1.6F, -0.4F, 0.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2308F, -0.9187F, 17.015F, 1.8527F, 1.0795F, 1.9659F));

		PartDefinition cube_r25 = bb_main.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(28, 24).addBox(-1.8F, -0.3F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2308F, -0.9187F, 17.015F, 0.6852F, -0.7726F, -0.4406F));

		PartDefinition cube_r26 = bb_main.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(37, 29).addBox(-1.0F, -0.4F, -1.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2308F, -0.9187F, 17.015F, 0.5002F, -0.3333F, -0.0992F));

		PartDefinition cube_r27 = bb_main.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(15, 0).addBox(-0.5F, 2.3F, -5.3F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-6.9462F, -3.0313F, 10.9211F, -0.0531F, -0.0239F, 0.0656F));

		PartDefinition cube_r28 = bb_main.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(0, 36).addBox(-1.5F, -1.8F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -11.4519F, -3.0901F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r29 = bb_main.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(27, 0).addBox(-2.5F, -2.0F, -1.5F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -14.8567F, -2.1375F, -0.1309F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}