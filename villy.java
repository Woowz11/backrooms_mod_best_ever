// Made with Blockbench 4.3.1
// Exported for Minecraft version 1.17 - 1.18 with Mojang mappings
// Paste this class into your mod and generate all required imports


public class villy<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "villy"), "main");
	private final ModelPart head;
	private final ModelPart r_arm;
	private final ModelPart l_arm;
	private final ModelPart r_leg;
	private final ModelPart l_leg;
	private final ModelPart bb_main;

	public villy(ModelPart root) {
		this.head = root.getChild("head");
		this.r_arm = root.getChild("r_arm");
		this.l_arm = root.getChild("l_arm");
		this.r_leg = root.getChild("r_leg");
		this.l_leg = root.getChild("l_leg");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(1.5621F, -17.1496F, 4.0063F));

		PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(12, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.75F, 0.0F, -0.057F, 0.0655F, -0.0058F));

		PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(12, 22).addBox(-2.0F, -7.8F, -3.0F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0867F, 2.3035F, 0.693F, -0.1879F, 0.0655F, -0.0058F));

		PartDefinition r_arm = partdefinition.addOrReplaceChild("r_arm", CubeListBuilder.create(), PartPose.offset(2.8708F, -14.5712F, 3.1793F));

		PartDefinition cube_r3 = r_arm.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(34, 32).addBox(-2.1467F, -1.6883F, -1.3836F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(7.75F, 25.5F, -11.25F, -1.108F, 0.7265F, 0.0285F));

		PartDefinition cube_r4 = r_arm.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(4, 35).addBox(-2.1467F, -1.2396F, -2.2116F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.75F, 25.5F, -11.25F, 0.3319F, 0.7265F, 0.0285F));

		PartDefinition cube_r5 = r_arm.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(20, 31).addBox(-0.2625F, -0.4141F, -1.7109F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.75F, 25.5F, -11.25F, 0.5983F, -0.0662F, -0.2701F));

		PartDefinition cube_r6 = r_arm.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(16, 35).addBox(-0.2625F, -2.0769F, -0.4999F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(7.75F, 25.5F, -11.25F, -0.8416F, -0.0662F, -0.2701F));

		PartDefinition cube_r7 = r_arm.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(32, 0).addBox(0.3243F, -1.9736F, -3.0199F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.75F, 25.5F, -11.25F, -0.5758F, -0.7971F, 0.1451F));

		PartDefinition cube_r8 = r_arm.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(12, 35).addBox(0.3243F, -0.9827F, -2.2169F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(7.75F, 25.5F, -11.25F, -2.0157F, -0.7971F, 0.1451F));

		PartDefinition cube_r9 = r_arm.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(4, 0).addBox(2.6F, -3.1F, 0.6F, 1.0F, 28.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2149F, 2.5316F, -2.1182F, -0.3616F, -0.0662F, -0.2701F));

		PartDefinition l_arm = partdefinition.addOrReplaceChild("l_arm", CubeListBuilder.create(), PartPose.offset(-0.4792F, -15.2212F, 3.7293F));

		PartDefinition cube_r10 = l_arm.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(30, 32).addBox(-2.1467F, -1.2396F, -2.2116F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 21.25F, -10.0F, -0.7398F, 1.0635F, -1.7901F));

		PartDefinition cube_r11 = l_arm.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(28, 16).addBox(-2.1467F, -1.6883F, -1.3836F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(-9.0F, 21.25F, -10.0F, -2.1797F, 1.0635F, -1.7901F));

		PartDefinition cube_r12 = l_arm.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(0, 32).addBox(0.3243F, -1.9736F, -3.0199F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 21.25F, -10.0F, -0.9551F, -0.1594F, -0.6092F));

		PartDefinition cube_r13 = l_arm.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(12, 10).addBox(0.3243F, -0.9827F, -2.2169F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(-9.0F, 21.25F, -10.0F, -2.395F, -0.1594F, -0.6092F));

		PartDefinition cube_r14 = l_arm.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(24, 10).addBox(-0.2625F, -2.0769F, -0.4999F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(-9.0F, 21.25F, -10.0F, -1.462F, 0.3054F, -1.2878F));

		PartDefinition cube_r15 = l_arm.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(4, 29).addBox(-0.2625F, -0.4141F, -1.7109F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 21.25F, -10.0F, -0.0221F, 0.3054F, -1.2878F));

		PartDefinition cube_r16 = l_arm.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(8, 0).addBox(-3.0F, -5.3F, 0.6F, 1.0F, 26.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1351F, 3.1816F, -2.6682F, -0.3293F, 0.166F, 0.3534F));

		PartDefinition r_leg = partdefinition.addOrReplaceChild("r_leg", CubeListBuilder.create(), PartPose.offset(1.4703F, -6.5066F, 1.4885F));

		PartDefinition cube_r17 = r_leg.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(27, 5).addBox(-1.0F, -0.5F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 30.25F, -5.5F, 0.0645F, -0.6612F, -0.0217F));

		PartDefinition cube_r18 = r_leg.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(23, 22).addBox(-2.7795F, 8.3034F, 1.6313F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(26, 22).addBox(-1.7795F, -4.6966F, 1.1313F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4695F, 17.7855F, -2.7092F, -0.2618F, 0.0F, -0.3927F));

		PartDefinition cube_r19 = r_leg.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(8, 27).addBox(-2.7342F, -19.4539F, 2.1691F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9695F, 18.6855F, -2.7092F, 0.0059F, 0.056F, 0.211F));

		PartDefinition l_leg = partdefinition.addOrReplaceChild("l_leg", CubeListBuilder.create(), PartPose.offset(-1.4495F, -6.579F, 1.6609F));

		PartDefinition cube_r20 = l_leg.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(0, 0).addBox(-3.9F, -16.0F, -0.5F, 1.0F, 31.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(12, 22).addBox(-2.9F, 11.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 15.5F, 0.0F, 0.0132F, 0.0548F, 0.0803F));

		PartDefinition cube_r21 = l_leg.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(28, 16).addBox(-1.9F, -0.8F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2011F, 30.7307F, -1.1344F, 0.0176F, 0.3614F, -0.0913F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r22 = bb_main.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(30, 21).addBox(-3.0F, -5.3F, -0.4F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(12, 10).addBox(-2.0F, -5.3F, -0.4F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6559F, -36.0396F, 1.0611F, -0.3462F, 0.1254F, 0.2369F));

		PartDefinition cube_r23 = bb_main.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(30, 28).addBox(-1.0F, 0.2F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6488F, -41.9461F, 4.3993F, 0.0744F, 0.0648F, -0.1196F));

		PartDefinition cube_r24 = bb_main.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(12, 31).addBox(-1.0F, 2.7F, -0.2F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6559F, -36.2396F, 1.0611F, -0.0303F, 0.0648F, 0.0724F));

		PartDefinition cube_r25 = bb_main.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(28, 11).addBox(-3.65F, -17.5F, -3.5F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5505F, -14.179F, 1.2609F, -0.1175F, 0.0648F, 0.0724F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		r_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		l_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		r_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		l_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}