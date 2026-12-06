package com.hollowmire.client;

import com.hollowmire.HollowMod;
import com.hollowmire.entity.MotherEntity;
import com.hollowmire.entity.WraithEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class WraithRenderer extends MobEntityRenderer<WraithEntity, WraithModel> {
    private static final Identifier TEX = HollowMod.id("textures/entity/wraith.png");
    private static final Identifier TEX_MOTHER = HollowMod.id("textures/entity/mother.png");

    public WraithRenderer(EntityRendererFactory.Context ctx) {
        super(ctx, new WraithModel(ctx.getPart(WraithModel.LAYER)), 0.4f);
    }
    @Override public Identifier getTexture(WraithEntity e) { return e instanceof MotherEntity ? TEX_MOTHER : TEX; }
    @Override protected void scale(WraithEntity e, MatrixStack m, float amount) {
        if (e instanceof MotherEntity) m.scale(1.6f, 1.6f, 1.6f);
    }
}
