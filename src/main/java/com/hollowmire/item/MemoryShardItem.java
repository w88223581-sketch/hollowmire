package com.hollowmire.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class MemoryShardItem extends Item {
    private static final String[] LINES = {
        "เสียงเพลงกล่อมเด็ก... แม่ร้องให้ลีน่าฟังทุกคืนก่อนนอน",
        "เปลวไฟสีส้มลุกท่วมหอคอยประภาคาร... เสียงเด็กหญิงเรียกหาแม่",
        "มือเล็ก ๆ ปล่อยจากมือแม่ในหมอก... และเธอไม่เคยได้ยินคำลาเลย"
    };
    public MemoryShardItem(Settings s) { super(s); }

    @Override public TypedActionResult<ItemStack> use(World w, PlayerEntity p, Hand h) {
        if (!w.isClient) p.sendMessage(Text.literal("[ความทรงจำ] " + LINES[w.random.nextInt(LINES.length)]).formatted(Formatting.AQUA, Formatting.ITALIC), false);
        return TypedActionResult.success(p.getStackInHand(h));
    }
}
