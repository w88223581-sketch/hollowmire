package com.hollowmire.entity;

import com.hollowmire.HollowEntities;
import com.hollowmire.HollowItems;
import com.hollowmire.net.JumpscarePayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;

public class MotherEntity extends WraithEntity {
    private final ServerBossBar bar = new ServerBossBar(Text.literal("แม่ผู้โศกเศร้า"),
        BossBar.Color.PURPLE, BossBar.Style.NOTCHED_10);
    private boolean enraged = false;

    public MotherEntity(EntityType<? extends MotherEntity> type, World world) {
        super(type, world);
        experiencePoints = 100;
        setPersistent();
    }

    public static DefaultAttributeContainer.Builder createMotherAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.GENERIC_MAX_HEALTH, 300)
            .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.30)
            .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 12)
            .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 40)
            .add(EntityAttributes.GENERIC_ARMOR, 4)
            .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.8);
    }

    @Override protected int teleportInterval() { return 100; }

    @Override public void onStartedTrackingBy(ServerPlayerEntity p) { super.onStartedTrackingBy(p); bar.addPlayer(p); }
    @Override public void onStoppedTrackingBy(ServerPlayerEntity p) { super.onStoppedTrackingBy(p); bar.removePlayer(p); }

    @Override protected void mobTick() {
        super.mobTick();
        bar.setPercent(getHealth() / getMaxHealth());
        if (!enraged && getHealth() < getMaxHealth() / 2f && getWorld() instanceof ServerWorld sw) {
            enraged = true;
            getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED).setBaseValue(0.4);
            for (int i = 0; i < 3; i++) {
                WraithEntity w = HollowEntities.WRAITH.create(sw);
                if (w == null) continue;
                w.refreshPositionAndAngles(getX() + random.nextInt(7) - 3, getY(), getZ() + random.nextInt(7) - 3, 0, 0);
                sw.spawnEntity(w);
            }
            for (ServerPlayerEntity p : sw.getPlayers(p -> p.squaredDistanceTo(this) < 1024)) {
                ServerPlayNetworking.send(p, new JumpscarePayload(1));
                p.sendMessage(Text.literal("“ลูกของฉัน... อย่าพรากเธอไปอีก!!”").formatted(Formatting.DARK_RED, Formatting.BOLD), false);
            }
        }
    }

    @Override public void onDeath(DamageSource source) {
        super.onDeath(source);
        bar.clearPlayers();
        if (getWorld() instanceof ServerWorld sw) {
            dropStack(new ItemStack(HollowItems.FINAL_MEMORY));
            for (ServerPlayerEntity p : sw.getPlayers(p -> p.squaredDistanceTo(this) < 2500)) {
                p.sendMessage(Text.literal("เสียงกรีดร้องค่อย ๆ จางลง... เหลือเพียงเสียงกล่องดนตรีเบา ๆ").formatted(Formatting.GRAY, Formatting.ITALIC), false);
                p.sendMessage(Text.literal("“ขอบคุณ... ที่ทำให้ฉันหยุดตามหาเสียที ลีน่าไม่ได้อยู่ที่นี่หรอก... เธอรอฉันอยู่อีกฟากหนึ่งมาตลอด”").formatted(Formatting.WHITE), false);
                p.sendMessage(Text.literal("— จบเนื้อเรื่อง: หมอกสงบลงแล้ว —").formatted(Formatting.GOLD, Formatting.BOLD), false);
            }
        }
    }
}
