package com.hollowmire.client;

import com.hollowmire.HollowMod;
import com.hollowmire.entity.WraithEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class WraithModel extends EntityModel<WraithEntity> {
    public static final EntityModelLayer LAYER = new EntityModelLayer(HollowMod.id("wraith"), "main");
    private final ModelPart root, head, rightArm, leftArm;

    public WraithModel(ModelPart root) {
        this.root = root; head = root.getChild("head");
        rightArm = root.getChild("right_arm"); leftArm = root.getChild("left_arm");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData d = new ModelData(); ModelPartData r = d.getRoot();
        r.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-4, -8, -4, 8, 8, 8), ModelTransform.pivot(0, -2, 0));
        r.addChild("body", ModelPartBuilder.create().uv(0, 16).cuboid(-3, 0, -2, 6, 18, 4), ModelTransform.pivot(0, -2, 0));
        r.addChild("right_arm", ModelPartBuilder.create().uv(32, 16).cuboid(-1, 0, -1, 2, 20, 2), ModelTransform.pivot(-4, 0, 0));
        r.addChild("left_arm", ModelPartBuilder.create().uv(32, 16).mirrored().cuboid(-1, 0, -1, 2, 20, 2), ModelTransform.pivot(4, 0, 0));
        r.addChild("skirt", ModelPartBuilder.create().uv(0, 40).cuboid(-5, 18, -3, 10, 8, 6), ModelTransform.pivot(0, -2, 0));
        return TexturedModelData.of(d, 64, 64);
    }

    @Override public void setAngles(WraithEntity e, float limbAngle, float limbDistance, float anim, float headYaw, float headPitch) {
        head.yaw = headYaw * 0.017453292f; head.pitch = headPitch * 0.017453292f;
        float sway = MathHelper.sin(anim * 0.07f) * 0.08f;
        if (e.isAttacking()) {
            rightArm.pitch = leftArm.pitch = -1.45f;
            rightArm.roll = 0.1f + sway; leftArm.roll = -0.1f - sway;
        } else {
            rightArm.pitch = MathHelper.cos(limbAngle * 0.6662f) * limbDistance * 0.6f;
            leftArm.pitch = -rightArm.pitch;
            rightArm.roll = 0.08f + sway; leftArm.roll = -0.08f - sway;
        }
    }

    @Override public void render(MatrixStack m, VertexConsumer v, int light, int overlay, int color) {
        root.render(m, v, light, overlay, color);
    }
}
