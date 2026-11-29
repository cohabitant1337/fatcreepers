package com.fatcreepers.client;

import com.fatcreepers.FatCreepersCommon;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.CreeperRenderState;
import net.minecraft.util.Mth;

public class FatCreeperModel extends EntityModel<CreeperRenderState> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
        FatCreepersCommon.id(FatCreepersCommon.MOD_ID, "fat_creeper"),
        "main"
    );

    private static final float BELLY_BASE_Y = 6.0F;

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart torso;
    private final ModelPart belly;
    private final ModelPart upperBelly;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;

    public FatCreeperModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.torso = this.body.getChild("torso");
        this.belly = this.body.getChild("belly");
        this.upperBelly = this.body.getChild("upper_belly");
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");

        // Scale standard-UV boxes to 16x12x8 torso and 12x7x4 belly so all faces stay inside valid green creeper UVs.
        this.torso.xScale = 16.0F / 8.0F;
        this.torso.zScale = 8.0F / 4.0F;
        this.belly.xScale = 2.0F;
        this.belly.zScale = 2.0F;
        this.upperBelly.xScale = 2.0F;
    }

    public static LayerDefinition createBodyLayer() {
        return createBodyLayer(CubeDeformation.NONE);
    }

    public static LayerDefinition createBodyLayer(CubeDeformation cubeDeformation) {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition partDefinition = meshDefinition.getRoot();

        partDefinition.addOrReplaceChild(
            "head",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, cubeDeformation),
            PartPose.offset(0.0F, 6.0F, 0.0F)
        );

        PartDefinition body = partDefinition.addOrReplaceChild(
            "body",
            CubeListBuilder.create(),
            PartPose.offset(0.0F, 6.0F, 0.0F)
        );

        body.addOrReplaceChild(
            "torso",
            CubeListBuilder.create()
                .texOffs(16, 16)
                .addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, cubeDeformation),
            PartPose.ZERO
        );

        body.addOrReplaceChild(
            "belly",
            CubeListBuilder.create()
                .texOffs(18, 20)
                .addBox(-3.0F, 0.0F, -2.0F, 6.0F, 7.0F, 2.0F, cubeDeformation),
            PartPose.offset(0.0F, BELLY_BASE_Y, -1.5F)
        );

        body.addOrReplaceChild(
            "upper_belly",
            CubeListBuilder.create()
                .texOffs(18, 20)
                .addBox(-3.5F, 0.0F, -1.0F, 7.0F, 9.0F, 1.0F, cubeDeformation),
            PartPose.offset(0.0F, 3.0F, -2.0F)
        );

        CubeListBuilder legBuilder = CubeListBuilder.create()
            .texOffs(0, 16)
            .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, cubeDeformation);

        partDefinition.addOrReplaceChild("right_hind_leg", legBuilder, PartPose.offset(-3.5F, 18.0F, 4.0F));
        partDefinition.addOrReplaceChild("left_hind_leg", legBuilder, PartPose.offset(3.5F, 18.0F, 4.0F));
        partDefinition.addOrReplaceChild("right_front_leg", legBuilder, PartPose.offset(-3.5F, 18.0F, -4.0F));
        partDefinition.addOrReplaceChild("left_front_leg", legBuilder, PartPose.offset(3.5F, 18.0F, -4.0F));

        return LayerDefinition.create(meshDefinition, 64, 32);
    }

    @Override
    public void setupAnim(CreeperRenderState state) {
        this.head.x = 0.0F;
        super.setupAnim(state);

        this.rightHindLeg.zRot = 0.12F;
        this.rightFrontLeg.zRot = 0.12F;
        this.leftHindLeg.zRot = -0.12F;
        this.leftFrontLeg.zRot = -0.12F;

        this.body.zRot = Mth.cos(state.walkAnimationPos * 0.6662F) * 0.35F * state.walkAnimationSpeed;
        this.head.zRot = this.body.zRot * 0.9F;
        this.head.x = Mth.sin(this.body.zRot) * 5.0F;

        this.head.yRot = state.yRot * ((float) Math.PI / 180.0F);
        this.head.xRot = state.xRot * ((float) Math.PI / 180.0F);

        float walkPos = state.walkAnimationPos;
        float walkSpeed = state.walkAnimationSpeed;

        this.rightHindLeg.xRot = Mth.cos(walkPos * 0.6662F) * 1.4F * walkSpeed;
        this.leftHindLeg.xRot = Mth.cos(walkPos * 0.6662F + (float) Math.PI) * 1.4F * walkSpeed;
        this.rightFrontLeg.xRot = Mth.cos(walkPos * 0.6662F + (float) Math.PI) * 1.4F * walkSpeed;
        this.leftFrontLeg.xRot = Mth.cos(walkPos * 0.6662F) * 1.4F * walkSpeed;

        this.belly.zRot = this.body.zRot;

        float breath = Mth.sin(state.ageInTicks * 0.15F) * 0.12F;
        this.belly.yScale = 1.0F + breath;
        this.belly.zScale = 2.0F * (1.0F + breath);
        this.belly.y = BELLY_BASE_Y + breath * 1.5F;
    }
}
