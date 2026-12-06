package com.hollowmire.net;

import com.hollowmire.HollowMod;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;

public record JumpscarePayload(int type) implements CustomPayload {
    public static final Id<JumpscarePayload> ID = new Id<>(HollowMod.id("jumpscare"));
    public static final PacketCodec<RegistryByteBuf, JumpscarePayload> CODEC =
        PacketCodecs.INTEGER.xmap(JumpscarePayload::new, JumpscarePayload::type).cast();
    @Override public Id<? extends CustomPayload> getId() { return ID; }
}
