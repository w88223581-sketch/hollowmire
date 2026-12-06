package com.hollowmire;

import com.hollowmire.item.*;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Rarity;

public class HollowItems {
    public static final Item MUSIC_BOX = reg("music_box", new MusicBoxItem(new Item.Settings().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static final Item MEMORY_SHARD = reg("memory_shard", new MemoryShardItem(new Item.Settings().maxCount(16)));
    public static final Item MOURNING_BELL = reg("mourning_bell", new MourningBellItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE)));
    public static final Item SOUL_BLADE = reg("soul_blade", new SwordItem(ToolMaterials.NETHERITE,
        new Item.Settings().rarity(Rarity.RARE).attributeModifiers(SwordItem.createAttributeModifiers(ToolMaterials.NETHERITE, 4, -2.4f))));
    public static final Item FINAL_MEMORY = reg("final_memory", new Item(new Item.Settings().maxCount(1).rarity(Rarity.EPIC)) {
        @Override public boolean hasGlint(ItemStack s) { return true; }
    });
    public static final Item WRAITH_EGG = reg("wraith_spawn_egg", new SpawnEggItem(HollowEntities.WRAITH, 0x9AA5B1, 0x000000, new Item.Settings()));
    public static final Item MOTHER_EGG = reg("mother_spawn_egg", new SpawnEggItem(HollowEntities.MOTHER, 0x28141E, 0xCC0000, new Item.Settings()));

    public static final ItemGroup GROUP = Registry.register(Registries.ITEM_GROUP, HollowMod.id("main"),
        FabricItemGroup.builder().icon(() -> new ItemStack(MUSIC_BOX))
            .displayName(Text.translatable("itemGroup.hollowmire.main"))
            .entries((ctx, e) -> { e.add(MUSIC_BOX); e.add(MEMORY_SHARD); e.add(MOURNING_BELL); e.add(SOUL_BLADE);
                e.add(FINAL_MEMORY); e.add(WRAITH_EGG); e.add(MOTHER_EGG); }).build());

    private static Item reg(String n, Item i) { return Registry.register(Registries.ITEM, HollowMod.id(n), i); }
    public static void init() {}
}
