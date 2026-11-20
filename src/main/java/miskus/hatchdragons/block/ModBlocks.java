package miskus.hatchdragons.block;

import miskus.hatchdragons.HatchDragons;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class ModBlocks {

    public static final Block ANCIENT_CARVED_STONE = registerBlock("ancient_carved_stone",
        new Block(AbstractBlock.Settings.create().strength(4f)
                .requiresTool().sounds(BlockSoundGroup.STONE)));

    public static final Block DRAGON_IRON_ORE = registerBlock("dragon_iron_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(1,3),AbstractBlock.Settings.create().strength(3f)
                    .requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block DRAGON_BRONZE_ORE = registerBlock("dragon_bronze_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(2,5),AbstractBlock.Settings.create().strength(4f)
                    .requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block DRAGON_SILVER_ORE = registerBlock("dragon_silver_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(4,7),AbstractBlock.Settings.create().strength(5f)
                    .requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block DRAGON_GOLD_ORE = registerBlock("dragon_gold_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(6,10),AbstractBlock.Settings.create().strength(6f)
                    .requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block DRAGON_BISMUTH_ORE = registerBlock("dragon_bismuth_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(10,15),AbstractBlock.Settings.create().strength(8f)
                    .requiresTool().sounds(BlockSoundGroup.STONE)));

    public static final Block DRAGON_IRON_DEEPSLATE_ORE = registerBlock("dragon_iron_deepslate_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(1,3),AbstractBlock.Settings.create().strength(4.5f)
                    .requiresTool().sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block DRAGON_BRONZE_DEEPSLATE_ORE = registerBlock("dragon_bronze_deepslate_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(2,5),AbstractBlock.Settings.create().strength(5.5f)
                    .requiresTool().sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block DRAGON_SILVER_DEEPSLATE_ORE = registerBlock("dragon_silver_deepslate_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(4,7),AbstractBlock.Settings.create().strength(6.5f)
                    .requiresTool().sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block DRAGON_GOLD_DEEPSLATE_ORE = registerBlock("dragon_gold_deepslate_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(6,10),AbstractBlock.Settings.create().strength(7.5f)
                    .requiresTool().sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block DRAGON_BISMUTH_DEEPSLATE_ORE = registerBlock("dragon_bismuth_deepslate_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(10,15),AbstractBlock.Settings.create().strength(9.5f)
                    .requiresTool().sounds(BlockSoundGroup.DEEPSLATE)));

    public static final Block DRAGON_IRON_BLOCK = registerBlock("dragon_iron_block",
            new Block(AbstractBlock.Settings.create().strength(3f)
                    .requiresTool().sounds(BlockSoundGroup.METAL)));
    public static final Block DRAGON_BRONZE_BLOCK = registerBlock("dragon_bronze_block",
            new Block(AbstractBlock.Settings.create().strength(4f)
                    .requiresTool().sounds(BlockSoundGroup.METAL)));
    public static final Block DRAGON_SILVER_BLOCK = registerBlock("dragon_silver_block",
            new Block(AbstractBlock.Settings.create().strength(5f)
                    .requiresTool().sounds(BlockSoundGroup.METAL)));
    public static final Block DRAGON_GOLD_BLOCK = registerBlock("dragon_gold_block",
            new Block(AbstractBlock.Settings.create().strength(6f)
                    .requiresTool().sounds(BlockSoundGroup.METAL)));
    public static final Block DRAGON_BISMUTH_BLOCK = registerBlock("dragon_bismuth_block",
            new Block(AbstractBlock.Settings.create().strength(8f)
                    .requiresTool().sounds(BlockSoundGroup.AMETHYST_BLOCK)));

    private static Block registerBlock(String name, Block block){
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(HatchDragons.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block){
        Registry.register(Registries.ITEM, Identifier.of(HatchDragons.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        HatchDragons.LOGGER.info("Registering Mod Blocks for" + HatchDragons.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(ModBlocks.ANCIENT_CARVED_STONE);
            entries.add(ModBlocks.DRAGON_IRON_ORE);
            entries.add(ModBlocks.DRAGON_BRONZE_ORE);
            entries.add(ModBlocks.DRAGON_SILVER_ORE);
            entries.add(ModBlocks.DRAGON_GOLD_ORE);
            entries.add(ModBlocks.DRAGON_BISMUTH_ORE);
            entries.add(ModBlocks.DRAGON_IRON_DEEPSLATE_ORE);
            entries.add(ModBlocks.DRAGON_BRONZE_DEEPSLATE_ORE);
            entries.add(ModBlocks.DRAGON_SILVER_DEEPSLATE_ORE);
            entries.add(ModBlocks.DRAGON_GOLD_DEEPSLATE_ORE);
            entries.add(ModBlocks.DRAGON_BISMUTH_DEEPSLATE_ORE);
            entries.add(ModBlocks.DRAGON_BISMUTH_BLOCK);

        });
    }
}
