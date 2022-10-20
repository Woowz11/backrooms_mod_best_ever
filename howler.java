// Made with Blockbench 4.3.1
// Exported for Minecraft version 1.17 - 1.18 with Mojang mappings
// Paste this class into your mod and generate all required imports


public class howler<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "howler"), "main");
	private final ModelPart bone;
	private final ModelPart bone8;
	private final ModelPart bone15;
	private final ModelPart bone16;
	private final ModelPart bone17;
	private final ModelPart bb_main;

	public howler(ModelPart root) {
		this.bone = root.getChild("bone");
		this.bone8 = root.getChild("bone8");
		this.bone15 = root.getChild("bone15");
		this.bone16 = root.getChild("bone16");
		this.bone17 = root.getChild("bone17");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(-4.6893F, -19.3229F, -2.2524F));

		PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(28, 21).addBox(1.6F, -3.0F, -0.7F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(0.6F, -17.0F, -1.2F, 1.0F, 34.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(15, 30).addBox(0.6F, 14.0F, -0.7F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9326F, 16.0953F, 1.3193F, -0.0357F, 0.0916F, -3.0287F));

		PartDefinition bone4 = bone.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(-5.7F, 35.65F, 1.15F));

		PartDefinition cube_r2 = bone4.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(8, 29).addBox(-0.5F, -0.7314F, -0.4217F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1134F, -1.263F, -2.6846F));

		PartDefinition bone5 = bone4.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r3 = bone5.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(8, 33).addBox(-0.5F, -2.0373F, -0.8434F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.8902F, -1.263F, -2.6846F));

		PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(-4.3F, 36.15F, 0.15F));

		PartDefinition cube_r4 = bone2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(8, 29).addBox(-0.5F, -0.7314F, -0.4217F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2682F, 0.0535F, -3.0065F));

		PartDefinition bone3 = bone2.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r5 = bone3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(8, 33).addBox(-0.5F, -2.0373F, -0.8434F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7353F, 0.0535F, -3.0065F));

		PartDefinition bone7 = bone.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offset(-2.9937F, 33.1315F, 2.2665F));

		PartDefinition cube_r6 = bone7.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(8, 33).addBox(-1.0F, -0.6F, -0.3F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5122F, -1.0068F, -2.366F));

		PartDefinition bone6 = bone.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offset(-5.0F, 34.75F, 2.25F));

		PartDefinition cube_r7 = bone6.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(8, 29).addBox(-0.5F, -0.7314F, -0.4217F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.3632F, -1.0305F, -0.2629F));

		PartDefinition bone8 = partdefinition.addOrReplaceChild("bone8", CubeListBuilder.create(), PartPose.offsetAndRotation(8.1171F, -17.7093F, -0.0323F, 0.0F, 0.0F, -0.0436F));

		PartDefinition cube_r8 = bone8.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(28, 21).mirror().addBox(-4.6F, -3.0F, -0.7F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(0, 0).mirror().addBox(-1.6F, -17.0F, -1.2F, 1.0F, 34.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(15, 30).mirror().addBox(-4.6F, 14.0F, -0.7F, 4.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.7223F, 16.7912F, 1.0992F, -0.0357F, -0.0916F, 3.0287F));

		PartDefinition bone9 = bone8.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offset(5.4897F, 36.3459F, 0.9299F));

		PartDefinition cube_r9 = bone9.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(8, 29).mirror().addBox(-0.5F, -0.7314F, -0.4217F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1134F, 1.263F, 2.6846F));

		PartDefinition bone10 = bone9.addOrReplaceChild("bone10", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r10 = bone10.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(8, 33).mirror().addBox(-0.5F, -2.0373F, -0.8434F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.8902F, 1.263F, 2.6846F));

		PartDefinition bone11 = bone8.addOrReplaceChild("bone11", CubeListBuilder.create(), PartPose.offset(4.0897F, 36.8459F, -0.0701F));

		PartDefinition cube_r11 = bone11.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(8, 29).mirror().addBox(-0.5F, -0.7314F, -0.4217F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2682F, -0.0535F, 3.0065F));

		PartDefinition bone12 = bone11.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r12 = bone12.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(8, 33).mirror().addBox(-0.5F, -2.0373F, -0.8434F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7353F, -0.0535F, 3.0065F));

		PartDefinition bone13 = bone8.addOrReplaceChild("bone13", CubeListBuilder.create(), PartPose.offset(2.7834F, 33.8273F, 2.0464F));

		PartDefinition cube_r13 = bone13.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(8, 33).mirror().addBox(0.0F, -0.6F, -0.3F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5122F, 1.0068F, 2.366F));

		PartDefinition bone14 = bone8.addOrReplaceChild("bone14", CubeListBuilder.create(), PartPose.offset(4.7897F, 35.4459F, 2.0299F));

		PartDefinition cube_r14 = bone14.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(8, 29).mirror().addBox(-0.5F, -0.7314F, -0.4217F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.3632F, 1.0305F, 0.2629F));

		PartDefinition bone15 = partdefinition.addOrReplaceChild("bone15", CubeListBuilder.create(), PartPose.offset(2.852F, -21.2681F, -1.8028F));

		PartDefinition cube_r15 = bone15.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(12, 0).addBox(-5.1F, -3.0F, -1.0F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(16, 9).addBox(-1.1F, -2.0F, -1.0F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.75F, -2.25F, -1.0F, -0.1397F, -0.0467F, 1.7238F));

		PartDefinition bone16 = partdefinition.addOrReplaceChild("bone16", CubeListBuilder.create(), PartPose.offset(-2.5F, 6.5F, -0.5F));

		PartDefinition cube_r16 = bone16.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(58, 16).addBox(-1.5F, -9.0F, 0.0F, 3.0F, 18.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(12, 9).addBox(-0.5F, -9.0F, -0.5F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.5F, 0.0F, 0.0F, 0.0F, 0.0524F));

		PartDefinition cube_r17 = bone16.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(26, 3).addBox(-3.0F, -0.1F, -1.0F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 17.0F, -0.5F, 0.0F, -0.2618F, -0.1745F));

		PartDefinition bone17 = partdefinition.addOrReplaceChild("bone17", CubeListBuilder.create(), PartPose.offset(-1.8667F, 5.7739F, -0.2471F));

		PartDefinition cube_r18 = bone17.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(23, 0).addBox(-3.5F, -0.8F, -1.7F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 18.0F, 1.5F, -3.1284F, -0.7771F, -2.8779F));

		PartDefinition cube_r19 = bone17.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(48, 20).addBox(-0.3F, -7.2F, 1.8F, 4.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(24, 15).addBox(1.7F, -7.2F, 1.3F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5667F, 13.2261F, 0.4471F, -0.0452F, -0.311F, 0.1467F));

		PartDefinition cube_r20 = bone17.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(27, 27).addBox(-0.5F, -4.1F, -0.9F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(31, 6).addBox(-1.5F, -4.1F, -0.4F, 3.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0629F, 3.4893F, 1.3471F, 0.2885F, -0.2862F, -0.4378F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r21 = bb_main.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(23, 30).addBox(-0.8F, -8.6F, 1.7F, 2.0F, 15.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(20, 15).addBox(-1.8F, -7.6F, 1.3F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6783F, -24.6785F, -0.5F, -0.2967F, 0.0F, -0.1745F));

		PartDefinition cube_r22 = bb_main.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(26, 59).addBox(-3.5F, -1.0F, -0.75F, 7.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1942F, -20.1176F, 0.5593F, -0.0785F, 0.0F, -0.1745F));

		PartDefinition cube_r23 = bb_main.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(60, 34).addBox(1.6F, -14.3F, -2.0F, 0.0F, 28.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(54, 0).addBox(1.1F, -10.3F, -7.5F, 5.0F, 14.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(40, -5).addBox(6.1F, -10.3F, -7.5F, 0.0F, 14.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 35).addBox(-2.9F, -10.3F, -2.5F, 9.0F, 14.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(8, 0).addBox(1.1F, -14.3F, -3.0F, 1.0F, 28.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7437F, -34.5765F, 4.5251F, 0.3536F, -0.2295F, 0.3777F));

		PartDefinition cube_r24 = bb_main.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(11, 28).addBox(-0.5F, -3.0F, -0.4F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.052F, -45.0305F, -2.4244F, 0.2208F, -0.3216F, 0.671F));

		PartDefinition cube_r25 = bb_main.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(16, 15).addBox(-0.5F, -7.0F, -0.6F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6179F, -42.526F, -1.2052F, -0.1511F, -0.3922F, 1.7754F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bone8.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bone15.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bone16.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bone17.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}