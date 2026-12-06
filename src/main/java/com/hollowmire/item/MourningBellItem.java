package com.hollowmire.item;

import com.hollowmire.HollowEntities;
import com.hollowmire.HollowItems;
import com.hollowmire.HollowMod;
import com.hollowmire.entity.MotherEntity;
import com.hollowmire.net.JumpscarePayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class MourningBellItem extends Item {
    public MourningBellItem(Settings s) { super(s); }

    @Override public TypedActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        if (world.isClient || !(player instanceof ServerPlayerEntity sp) || !(world instanceof ServerWorld sw))
            return TypedActionResult.success(stack);
        if (world.getRegistryKey() != HollowMod.HOLLOW) {
            sp.sendMessage(Text.literal("ระฆังเงียบสนิท... มันตอบสนองต่อเสียงร้องในมิติ Hollow เท่านั้น").formatted(Formatting.GRAY), false);
            return TypedActionResult.fail(stack);
        }
        if (sp.getInventory().count(HollowItems.MEMORY_SHARD) < 3) {
            sp.sendMessage(Text.literal("ระฆังสั่นเบา ๆ แต่ยังไม่มีเสียง... (ต้องใช้ชิ้นส่วนความทรงจำ 3 ชิ้น)").formatted(Formatting.GRAY), false);
            return TypedActionResult.fail(stack);
        }
        sp.getInventory().remove(s -> s.isOf(HollowItems.MEMORY_SHARD), 3, sp.getInventory());
        player.getItemCooldownManager().set(this, 200);
        world.playSound(null, sp.getBlockPos(), SoundEvents.BLOCK_BELL_USE, SoundCategory.PLAYERS, 3f, 0.4f);

        MotherEntity m = HollowEntities.MOTHER.create(sw);
        Vec3d pos = sp.getPos().add(sp.getRotationVec(1f).multiply(1, 0, 1).normalize().multiply(7));
        m.refreshPositionAndAngles(pos.x, sp.getY(), pos.z, sp.getYaw() + 180, 0);
        sw.spawnEntity(m);
        ServerPlayNetworking.send(sp, new JumpscarePayload(1));
        sp.sendMessage(Text.literal("ระฆังดังก้อง... และมีบางสิ่งตอบกลับมาจากในหมอก").formatted(Formatting.DARK_PURPLE, Formatting.ITALIC), false);
        sp.sendMessage(Text.literal("“ลีน่า...? ใช่เธอหรือเปล่า... ลีน่า...!”").formatted(Formatting.DARK_RED), false);
        return TypedActionResult.success(stack);
    }
}
