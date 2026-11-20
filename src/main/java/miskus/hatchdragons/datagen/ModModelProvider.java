package miskus.hatchdragons.datagen;

import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ANCIENT_STONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.POLISHED_ANCIENT_STONE);
        BlockStateModelGenerator.BlockTexturePool ancientStoneBricksPool =
                blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.ANCIENT_STONE_BRICKS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_ANCIENT_STONE);

        ancientStoneBricksPool.stairs(ModBlocks.ANCIENT_STONE_STAIRS);
        ancientStoneBricksPool.slab(ModBlocks.ANCIENT_STONE_SLAB);
        ancientStoneBricksPool.wall(ModBlocks.ANCIENT_STONE_WALL);
        ancientStoneBricksPool.pressurePlate(ModBlocks.ANCIENT_STONE_PRESSURE_PLATE);
        ancientStoneBricksPool.button(ModBlocks.ANCIENT_STONE_BUTTON);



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
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {

        itemModelGenerator.register(ModItems.COMMON_SCALE, Models.GENERATED);
        itemModelGenerator.register(ModItems.RADIANT_SCALE, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_FRUIT, Models.GENERATED);

        itemModelGenerator.register(ModItems.DRAGON_IRON, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_BRONZE, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_SILVER, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_GOLD, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRAGON_BISMUTH, Models.GENERATED);
    }
}
