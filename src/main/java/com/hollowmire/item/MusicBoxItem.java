package com.hollowmire.item;

import com.hollowmire.HollowMod;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

public class MusicBoxItem extends Item {
    public MusicBoxItem(Settings s) { super(s); }

    @Override public TypedActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        if (world.isClient || !(player instanceof ServerPlayerEntity sp)) return TypedActionResult.success(stack);
        MinecraftServer server = world.getServer();
        ServerWorld hollow = server.getWorld(HollowMod.HOLLOW);
        if (hollow == null) { sp.sendMessage(Text.literal("มิติ Hollow ไม่พร้อมใช้งาน"), false); return TypedActionResult.fail(stack); }
        player.getItemCooldownManager().set(this, 100);
        world.playSound(null, sp.getBlockPos(), SoundEvents.BLOCK_NOTE_BLOCK_CHIME.value(), SoundCategory.PLAYERS, 1f, 0.5f);

        boolean inHollow = world.getRegistryKey() == HollowMod.HOLLOW;
        ServerWorld target = inHollow ? server.getOverworld() : hollow;
        int x = inHollow ? server.getOverworld().getSpawnPos().getX() : sp.getBlockX();
        int z = inHollow ? server.getOverworld().getSpawnPos().getZ() : sp.getBlockZ();
        target.getChunk(x >> 4, z >> 4);
        int y = target.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, x, z);
        sp.teleport(target, x + 0.5, y + 1, z + 0.5, sp.getYaw(), sp.getPitch());

        if (!inHollow) {
            sp.sendMessage(Text.literal("กล่องดนตรีเริ่มบรรเลงเพลงกล่อมเด็กที่เพี้ยนผิดเพี้ยนไป... โลกรอบตัวมืดลงทันที").formatted(Formatting.GRAY, Formatting.ITALIC), false);
            sp.sendMessage(Text.literal("[ภารกิจ] เก็บ \"ชิ้นส่วนความทรงจำ\" 3 ชิ้นจากวิญญาณ แล้วใช้ \"ระฆังไว้อาลัย\" เรียกเจ้าของเสียงร้อง").formatted(Formatting.YELLOW), false);
        } else {
            sp.sendMessage(Text.literal("หมอกจางลง... แต่เสียงกระซิบยังตามมาข้างหลังคุณ").formatted(Formatting.GRAY, Formatting.ITALIC), false);
        }
        return TypedActionResult.success(stack);
    }
}
