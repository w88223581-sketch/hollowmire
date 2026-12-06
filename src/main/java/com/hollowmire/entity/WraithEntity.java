package com.hollowmire.entity;

import com.hollowmire.HollowEntities;
import com.hollowmire.HollowItems;
import com.hollowmire.net.JumpscarePayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class WraithEntity extends HostileEntity {
    private static final Map<UUID, Long> LAST_SCARE = new HashMap<>();

    public WraithEntity(EntityType<? extends WraithEntity> type, World world) { super(type, world); }

    public static DefaultAttributeContainer.Builder createWraithAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.GENERIC_MAX_HEALTH, 30)
            .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.32)
            .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 6)
            .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 32);
    }

    @Override protected void initGoals() {
        goalSelector.add(0, new SwimGoal(this));
        goalSelector.add(2, new MeleeAttackGoal(this, 1.1, false));
        goalSelector.add(5, new WanderAroundFarGoal(this, 0.8));
        goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 16f));
        goalSelector.add(7, new LookAroundGoal(this));
        targetSelector.add(1, new RevengeGoal(this));
        targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    protected int teleportInterval() { return 160; }

    @Override public void tick() {
        super.tick();
        World w = getWorld();
        if (w.isClient) {
            if (random.nextInt(5) == 0)
                w.addParticle(ParticleTypes.SOUL, getParticleX(0.5), getRandomBodyY(), getParticleZ(0.5), 0, 0.02, 0);
            return;
        }
        if (isAlive() && getTarget() instanceof ServerPlayerEntity p) {
            double d = distanceTo(p);
            if (d < 3.5) scare(p);
            else if (d > 10 && age % teleportInterval() == 0 && random.nextInt(3) == 0) teleportBehind(p);
        }
    }

    protected void scare(ServerPlayerEntity p) {
        long now = getWorld().getTime();
        if (now - LAST_SCARE.getOrDefault(p.getUuid(), -99999L) < 1200) return;
        LAST_SCARE.put(p.getUuid(), now);
        ServerPlayNetworking.send(p, new JumpscarePayload(0));
        p.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 80, 0));
        p.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 40, 1));
    }

    private void teleportBehind(ServerPlayerEntity p) {
        Vec3d look = p.getRotationVec(1f).multiply(1, 0, 1).normalize();
        Vec3d to = p.getPos().subtract(look.multiply(3));
        Vec3d old = getPos();
        refreshPositionAndAngles(to.x, p.getY(), to.z, p.getYaw() + 180, 0);
        if (!getWorld().isSpaceEmpty(this)) { refreshPositionAndAngles(old.x, old.y, old.z, getYaw(), 0); return; }
        getNavigation().stop();
        scare(p);
    }

    @Override public void onDeath(DamageSource source) {
        super.onDeath(source);
        if (!getWorld().isClient && random.nextFloat() < 0.4f)
            dropStack(new ItemStack(HollowItems.MEMORY_SHARD));
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.ENTITY_PHANTOM_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource s) { return SoundEvents.ENTITY_VEX_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.ENTITY_VEX_DEATH; }
    @Override public float getSoundPitch() { return 0.5f; }
}
