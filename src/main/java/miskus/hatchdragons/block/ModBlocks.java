package miskus.hatchdragons.block;

import miskus.hatchdragons.HatchDragons;
import miskus.hatchdragons.block.custom.DragonFruitTreeBlock;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class ModBlocks {
    //===================================================
    // Mod Stone Blocks and Variations Registrations
    //===================================================
    public static final Block ANCIENT_STONE = registerBlock("ancient_stone",
            new Block(AbstractBlock.Settings.create().strength(4f)
                    .requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block POLISHED_ANCIENT_STONE = registerBlock("polished_ancient_stone",
            new Block(AbstractBlock.Settings.create().strength(4f)
                    .requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block ANCIENT_STONE_BRICKS = registerBlock("ancient_stone_bricks",
            new Block(AbstractBlock.Settings.create().strength(4f)
                    .requiresTool().sounds(BlockSoundGroup.STONE)));
    public static final Block CHISELED_ANCIENT_STONE = registerBlock("chiseled_ancient_stone",
        new Block(AbstractBlock.Settings.create().strength(4f)
                .requiresTool().sounds(BlockSoundGroup.STONE)));

    //===================================================
    // Mod Stone Non-blocks Registrations
    //===================================================
    public static final Block ANCIENT_STONE_STAIRS = registerBlock("ancient_stone_stairs",
            new StairsBlock(ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState(),
                    AbstractBlock.Settings.create().strength(3f).requiresTool()));
    public static final Block ANCIENT_STONE_SLAB = registerBlock("ancient_stone_slab",
            new SlabBlock(AbstractBlock.Settings.create().strength(3f).requiresTool()));
    public static final Block ANCIENT_STONE_BUTTON = registerBlock("ancient_stone_button",
            new ButtonBlock(BlockSetType.IRON,10, AbstractBlock.Settings.create().strength(2f).requiresTool().noCollision()));
    public static final Block ANCIENT_STONE_PRESSURE_PLATE = registerBlock("ancient_stone_pressure_plate",
            new PressurePlateBlock(BlockSetType.IRON, AbstractBlock.Settings.create().strength(3f).requiresTool()));
    public static final Block ANCIENT_STONE_WALL = registerBlock("ancient_stone_wall",
            new WallBlock(AbstractBlock.Settings.create().strength(3f).requiresTool()));

    //===================================================
    // Mod Stone Ores Registrations
    //===================================================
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

    //===================================================
    // Mod Deepslate Ores Registrations
    //===================================================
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

    //===================================================
    // Mod Ore "Storage" Blocks Registrations
    //===================================================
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

    //===================================================
    // Plants and Vegetation Registrations
    //===================================================
    public static final Block DRAGON_FRUIT_TREE_BLOCK =
            registerBlock(
                    "dragon_fruit_tree_block",
                    new DragonFruitTreeBlock(
                            AbstractBlock.Settings.create()
                                    .noCollision()
                                    .ticksRandomly()
                                    .breakInstantly()
                                    .nonOpaque()
                    )
            );

    //===================================================
    // Registration Methods
    //===================================================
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

    }
}
