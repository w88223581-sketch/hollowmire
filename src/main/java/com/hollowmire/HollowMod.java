package com.hollowmire;

import com.hollowmire.net.JumpscarePayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class HollowMod implements ModInitializer {
    public static final String ID = "hollowmire";
    public static final RegistryKey<World> HOLLOW = RegistryKey.of(RegistryKeys.WORLD, id("hollow"));
    public static Identifier id(String p) { return Identifier.of(ID, p); }

    @Override public void onInitialize() {
        PayloadTypeRegistry.playS2C().register(JumpscarePayload.ID, JumpscarePayload.CODEC);
        HollowEntities.init();
        HollowItems.init();
    }
}
