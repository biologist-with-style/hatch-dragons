package miskus.hatchdragons.datagen;

import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import miskus.hatchdragons.block.custom.DragonFruitTreeBlock;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        //===================================================
        // Normal block models
        //===================================================
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ANCIENT_STONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.POLISHED_ANCIENT_STONE);
        BlockStateModelGenerator.BlockTexturePool ancientStoneBricksPool =
                blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.ANCIENT_STONE_BRICKS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_ANCIENT_STONE);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_IRON_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_BRONZE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_SILVER_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_GOLD_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_BISMUTH_ORE);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_IRON_DEEPSLATE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_BRONZE_DEEPSLATE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_SILVER_DEEPSLATE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_GOLD_DEEPSLATE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_BISMUTH_DEEPSLATE_ORE);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_IRON_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_BRONZE_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_SILVER_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_GOLD_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DRAGON_BISMUTH_BLOCK);

        //===================================================
        // Non-block models
        //===================================================
        ancientStoneBricksPool.stairs(ModBlocks.ANCIENT_STONE_STAIRS);
        ancientStoneBricksPool.slab(ModBlocks.ANCIENT_STONE_SLAB);
        ancientStoneBricksPool.wall(ModBlocks.ANCIENT_STONE_WALL);
        ancientStoneBricksPool.pressurePlate(ModBlocks.ANCIENT_STONE_PRESSURE_PLATE);
        ancientStoneBricksPool.button(ModBlocks.ANCIENT_STONE_BUTTON);
        //===================================================
        // Vegetation "cross" models
        //===================================================
        blockStateModelGenerator.registerTintableCrossBlockStateWithStages(
                ModBlocks.DRAGON_FRUIT_TREE_BLOCK,
                BlockStateModelGenerator.TintType.NOT_TINTED,
                DragonFruitTreeBlock.AGE,
                0, 1, 2, 3
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        //===================================================
        // Item models
        //===================================================
        itemModelGenerator.register(ModItems.COMMON_SCALE, Models.GENERATED);
        itemModelGenerator.register(ModItems.RADIANT_SCALE, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_FRUIT, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_FRUIT_SEEDS, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_WORLD_MUSIC_DISC, Models.GENERATED);

        itemModelGenerator.register(ModItems.DRAGON_IRON, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_BRONZE, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_SILVER, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_GOLD, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_BISMUTH, Models.GENERATED);

        itemModelGenerator.register(ModItems.COMMON_SCALE_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RADIANT_SCALE_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_IRON_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_BRONZE_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_SILVER_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_GOLD_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_BISMUTH_SWORD, Models.HANDHELD);

        itemModelGenerator.register(ModItems.COMMON_SCALE_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RADIANT_SCALE_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_IRON_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_BRONZE_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_SILVER_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_GOLD_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_BISMUTH_PICKAXE, Models.HANDHELD);

        itemModelGenerator.register(ModItems.COMMON_SCALE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RADIANT_SCALE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_IRON_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_BRONZE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_SILVER_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_GOLD_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_BISMUTH_SHOVEL, Models.HANDHELD);

        itemModelGenerator.register(ModItems.COMMON_SCALE_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RADIANT_SCALE_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_IRON_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_BRONZE_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_SILVER_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_GOLD_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_BISMUTH_AXE, Models.HANDHELD);

        itemModelGenerator.register(ModItems.COMMON_SCALE_HOE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RADIANT_SCALE_HOE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_IRON_HOE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_BRONZE_HOE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_SILVER_HOE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_GOLD_HOE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DRAGON_BISMUTH_HOE, Models.HANDHELD);

    }
}
