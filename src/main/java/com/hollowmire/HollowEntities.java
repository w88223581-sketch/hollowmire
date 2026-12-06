package com.hollowmire;

import com.hollowmire.entity.MotherEntity;
import com.hollowmire.entity.WraithEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.world.Difficulty;
import net.minecraft.world.Heightmap;

public class HollowEntities {
    public static final EntityType<WraithEntity> WRAITH = reg("wraith",
        EntityType.Builder.create(WraithEntity::new, SpawnGroup.MONSTER).dimensions(0.6f, 2.1f).maxTrackingRange(10));
    public static final EntityType<MotherEntity> MOTHER = reg("mother",
        EntityType.Builder.create(MotherEntity::new, SpawnGroup.MONSTER).dimensions(1.0f, 3.4f).maxTrackingRange(16));

    private static <T extends Entity> EntityType<T> reg(String n, EntityType.Builder<T> b) {
        return Registry.register(Registries.ENTITY_TYPE, HollowMod.id(n), b.build(n));
    }

    public static void init() {
        FabricDefaultAttributeRegistry.register(WRAITH, WraithEntity.createWraithAttributes());
        FabricDefaultAttributeRegistry.register(MOTHER, MotherEntity.createMotherAttributes());
        SpawnRestriction.register(WRAITH, SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
            (type, world, reason, pos, random) ->
                world.getDifficulty() != Difficulty.PEACEFUL && MobEntity.canMobSpawn(type, world, reason, pos, random));
    }
}
