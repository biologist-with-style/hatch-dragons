package miskus.hatchdragons.datagen;

import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(ModBlocks.ANCIENT_STONE)
                .add(ModBlocks.POLISHED_ANCIENT_STONE)
                .add(ModBlocks.ANCIENT_STONE_BRICKS)
                .add(ModBlocks.CHISELED_ANCIENT_STONE)
                .add(ModBlocks.ANCIENT_STONE_STAIRS)
                .add(ModBlocks.ANCIENT_STONE_SLAB)
                .add(ModBlocks.ANCIENT_STONE_WALL)
                .add(ModBlocks.ANCIENT_STONE_BUTTON)
                .add(ModBlocks.ANCIENT_STONE_PRESSURE_PLATE)
                .add(ModBlocks.DRAGON_IRON_ORE)
                .add(ModBlocks.DRAGON_BRONZE_ORE)
                .add(ModBlocks.DRAGON_SILVER_ORE)
                .add(ModBlocks.DRAGON_GOLD_ORE)
                .add(ModBlocks.DRAGON_BISMUTH_ORE)
                .add(ModBlocks.DRAGON_IRON_DEEPSLATE_ORE)
                .add(ModBlocks.DRAGON_BRONZE_DEEPSLATE_ORE)
                .add(ModBlocks.DRAGON_SILVER_DEEPSLATE_ORE)
                .add(ModBlocks.DRAGON_GOLD_DEEPSLATE_ORE)
                .add(ModBlocks.DRAGON_BISMUTH_DEEPSLATE_ORE)
                .add(ModBlocks.DRAGON_IRON_BLOCK)
                .add(ModBlocks.DRAGON_BRONZE_BLOCK)
                .add(ModBlocks.DRAGON_SILVER_BLOCK)
                .add(ModBlocks.DRAGON_GOLD_BLOCK)
                .add(ModBlocks.DRAGON_BISMUTH_BLOCK);

        getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.ANCIENT_STONE)
                .add(ModBlocks.POLISHED_ANCIENT_STONE)
                .add(ModBlocks.ANCIENT_STONE_BRICKS)
                .add(ModBlocks.CHISELED_ANCIENT_STONE)
                .add(ModBlocks.ANCIENT_STONE_STAIRS)
                .add(ModBlocks.ANCIENT_STONE_SLAB)
                .add(ModBlocks.ANCIENT_STONE_WALL)
                .add(ModBlocks.ANCIENT_STONE_BUTTON)
                .add(ModBlocks.ANCIENT_STONE_PRESSURE_PLATE)
                .add(ModBlocks.DRAGON_IRON_ORE)
                .add(ModBlocks.DRAGON_BRONZE_ORE)
                .add(ModBlocks.DRAGON_IRON_DEEPSLATE_ORE)
                .add(ModBlocks.DRAGON_BRONZE_DEEPSLATE_ORE)
                .add(ModBlocks.DRAGON_IRON_BLOCK)
                .add(ModBlocks.DRAGON_BRONZE_BLOCK);

        getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.DRAGON_SILVER_ORE)
                .add(ModBlocks.DRAGON_GOLD_ORE)
                .add(ModBlocks.DRAGON_SILVER_DEEPSLATE_ORE)
                .add(ModBlocks.DRAGON_GOLD_DEEPSLATE_ORE)
                .add(ModBlocks.DRAGON_SILVER_BLOCK)
                .add(ModBlocks.DRAGON_GOLD_BLOCK);

        getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.DRAGON_BISMUTH_ORE)
                .add(ModBlocks.DRAGON_BISMUTH_DEEPSLATE_ORE)
                .add(ModBlocks.DRAGON_BISMUTH_BLOCK);

        getOrCreateTagBuilder(BlockTags.WALLS)
                .add(ModBlocks.ANCIENT_STONE_WALL);

        getOrCreateTagBuilder(ModTags.Blocks.NEEDS_DRAGON_IRON_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL);
        getOrCreateTagBuilder(ModTags.Blocks.NEEDS_DRAGON_BRONZE_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL);
        getOrCreateTagBuilder(ModTags.Blocks.NEEDS_COMMON_SCALE_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL);
        getOrCreateTagBuilder(ModTags.Blocks.NEEDS_RADIANT_SCALE_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);
        getOrCreateTagBuilder(ModTags.Blocks.NEEDS_DRAGON_SILVER_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);
        getOrCreateTagBuilder(ModTags.Blocks.NEEDS_DRAGON_GOLD_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);
        getOrCreateTagBuilder(ModTags.Blocks.NEEDS_DRAGON_BISMUTH_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);
    }
}
