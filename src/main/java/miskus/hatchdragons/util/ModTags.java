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
        public static final TagKey<Block> NEEDS_COMMON_SCALE_TOOL = createTag("needs_common_scale_tool");
        public static final TagKey<Block> INCORRECT_FOR_COMMON_SCALE_TOOL = createTag("incorrect_for_common_scale_tool");
        public static final TagKey<Block> NEEDS_DRAGON_IRON_TOOL = createTag("needs_dragon_iron_tool");
        public static final TagKey<Block> INCORRECT_FOR_DRAGON_IRON_TOOL = createTag("incorrect_for_dragon_iron_tool");
        public static final TagKey<Block> NEEDS_DRAGON_BRONZE_TOOL = createTag("needs_dragon_bronze_tool");
        public static final TagKey<Block> INCORRECT_FOR_DRAGON_BRONZE_TOOL = createTag("incorrect_for_dragon_bronze_tool");
        public static final TagKey<Block> NEEDS_DRAGON_SILVER_TOOL = createTag("needs_dragon_silver_tool");
        public static final TagKey<Block> INCORRECT_FOR_DRAGON_SILVER_TOOL = createTag("incorrect_for_dragon_silver_tool");
        public static final TagKey<Block> NEEDS_RADIANT_SCALE_TOOL = createTag("needs_radiant_scale_tool");
        public static final TagKey<Block> INCORRECT_FOR_RADIANT_SCALE_TOOL = createTag("incorrect_for_radiant_scale_tool");
        public static final TagKey<Block> NEEDS_DRAGON_GOLD_TOOL = createTag("needs_dragon_gold_tool");
        public static final TagKey<Block> INCORRECT_FOR_DRAGON_GOLD_TOOL = createTag("incorrect_for_dragon_gold_tool");
        public static final TagKey<Block> NEEDS_DRAGON_BISMUTH_TOOL = createTag("needs_dragon_bismuth_tool");
        public static final TagKey<Block> INCORRECT_FOR_DRAGON_BISMUTH_TOOL = createTag("incorrect_for_dragon_bismuth_tool");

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
