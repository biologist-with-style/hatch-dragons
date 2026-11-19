package miskus.hatchdragons.util;

import miskus.hatchdragons.HatchDragons;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> DRAGON_ORE_BLOCKS = createTag("dragon_ore_blocks");

        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(HatchDragons.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> DRAGON_ORE_ITEMS = createTag("dragon_ore_items");

        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(HatchDragons.MOD_ID, name));
        }
    }
}
