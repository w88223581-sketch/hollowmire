package com.hollowmire.client;

import com.hollowmire.HollowEntities;
import com.hollowmire.HollowMod;
import com.hollowmire.net.JumpscarePayload;
import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.Random;

public class HollowClient implements ClientModInitializer {
    private static final Identifier TEX = HollowMod.id("textures/gui/jumpscare.png");
    private static final int DURATION = 24;
    private static int ticks = 0;
    private static final Random RNG = new Random();

    @Override public void onInitializeClient() {
        EntityRendererRegistry.register(HollowEntities.WRAITH, WraithRenderer::new);
        EntityRendererRegistry.register(HollowEntities.MOTHER, WraithRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(WraithModel.LAYER, WraithModel::getTexturedModelData);

        ClientPlayNetworking.registerGlobalReceiver(JumpscarePayload.ID, (payload, ctx) -> {
            ticks = payload.type() == 1 ? DURATION + 14 : DURATION;
            var sm = ctx.client().getSoundManager();
            sm.play(PositionedSoundInstance.master(SoundEvents.ENTITY_GHAST_SCREAM, 0.5f, 1.0f));
            sm.play(PositionedSoundInstance.master(SoundEvents.ENTITY_ENDERMAN_SCREAM, 0.4f, 1.0f));
        });
        ClientTickEvents.END_CLIENT_TICK.register(c -> { if (ticks > 0) ticks--; });
        HudRenderCallback.EVENT.register(HollowClient::render);
    }

    private static void render(DrawContext ctx, RenderTickCounter tc) {
        if (ticks <= 0) return;
        int w = ctx.getScaledWindowWidth(), h = ctx.getScaledWindowHeight();
        int side = Math.max(w, h);
        float alpha = Math.min(1f, ticks / 10f);
        float scale = 1f + (DURATION - ticks) * 0.012f;
        float sx = (RNG.nextFloat() - 0.5f) * 14f, sy = (RNG.nextFloat() - 0.5f) * 14f;
        RenderSystem.enableBlend();
        RenderSystem.setShaderColor(1f, 1f, 1f, alpha);
        var m = ctx.getMatrices();
        m.push();
        m.translate(w / 2f + sx, h / 2f + sy, 0);
        m.scale(scale, scale, 1f);
        m.translate(-w / 2f, -h / 2f, 0);
        ctx.drawTexture(TEX, (w - side) / 2, (h - side) / 2, side, side, 0, 0, 512, 512, 512, 512);
        m.pop();
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        RenderSystem.disableBlend();
    }
}
