package miskus.hatchdragons.datagen;

import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LeafEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        RegistryWrapper.Impl<Enchantment> impl = this.registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);
        //===================================================
        // Normal blocks that drop themselves
        //===================================================
        addDrop(ModBlocks.ANCIENT_STONE);
        addDrop(ModBlocks.POLISHED_ANCIENT_STONE);
        addDrop(ModBlocks.ANCIENT_STONE_BRICKS);
        addDrop(ModBlocks.CHISELED_ANCIENT_STONE);

        addDrop(ModBlocks.ANCIENT_STONE_STAIRS);
        addDrop(ModBlocks.ANCIENT_STONE_SLAB, slabDrops(ModBlocks.ANCIENT_STONE_SLAB));
        addDrop(ModBlocks.ANCIENT_STONE_WALL);
        addDrop(ModBlocks.ANCIENT_STONE_PRESSURE_PLATE);
        addDrop(ModBlocks.ANCIENT_STONE_BUTTON);

        addDrop(ModBlocks.DRAGON_IRON_BLOCK);
        addDrop(ModBlocks.DRAGON_BRONZE_BLOCK);
        addDrop(ModBlocks.DRAGON_SILVER_BLOCK);
        addDrop(ModBlocks.DRAGON_GOLD_BLOCK);
        addDrop(ModBlocks.DRAGON_BISMUTH_BLOCK);
        addDrop(ModBlocks.DRAGON_FRUIT_TREE_BLOCK,
                drops(ModBlocks.DRAGON_FRUIT_TREE_BLOCK, ModItems.DRAGON_FRUIT));
        //===================================================
        // Ore Drops
        //===================================================
        addDrop(ModBlocks.DRAGON_IRON_ORE, oreDrops(ModBlocks.DRAGON_IRON_ORE, ModItems.DRAGON_IRON));
        addDrop(ModBlocks.DRAGON_BRONZE_ORE, oreDrops(ModBlocks.DRAGON_BRONZE_ORE, ModItems.DRAGON_BRONZE));
        addDrop(ModBlocks.DRAGON_SILVER_ORE, oreDrops(ModBlocks.DRAGON_SILVER_ORE, ModItems.DRAGON_SILVER));
        addDrop(ModBlocks.DRAGON_GOLD_ORE, oreDrops(ModBlocks.DRAGON_GOLD_ORE, ModItems.DRAGON_GOLD));
        addDrop(ModBlocks.DRAGON_BISMUTH_ORE, oreDrops(ModBlocks.DRAGON_BISMUTH_ORE, ModItems.DRAGON_BISMUTH));

        addDrop(ModBlocks.DRAGON_IRON_DEEPSLATE_ORE,multipleOreDrops(ModBlocks.DRAGON_IRON_DEEPSLATE_ORE, ModItems.DRAGON_IRON, 3, 6));
        addDrop(ModBlocks.DRAGON_BRONZE_DEEPSLATE_ORE,multipleOreDrops(ModBlocks.DRAGON_BRONZE_DEEPSLATE_ORE, ModItems.DRAGON_BRONZE, 2, 6));
        addDrop(ModBlocks.DRAGON_SILVER_DEEPSLATE_ORE,multipleOreDrops(ModBlocks.DRAGON_SILVER_DEEPSLATE_ORE, ModItems.DRAGON_SILVER, 2, 5));
        addDrop(ModBlocks.DRAGON_GOLD_DEEPSLATE_ORE,multipleOreDrops(ModBlocks.DRAGON_GOLD_DEEPSLATE_ORE, ModItems.DRAGON_GOLD, 1, 5));
        addDrop(ModBlocks.DRAGON_BISMUTH_DEEPSLATE_ORE,multipleOreDrops(ModBlocks.DRAGON_BISMUTH_DEEPSLATE_ORE, ModItems.DRAGON_BISMUTH, 1, 4));

    }
    public LootTable.Builder multipleOreDrops(Block drop, Item item, float minDrops, float maxDrops){
    RegistryWrapper.Impl<Enchantment> impl = this.registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);
    return this.dropsWithSilkTouch(drop, this.applyExplosionDecay(drop, (LeafEntry.Builder<?>)
            ItemEntry.builder(item).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(minDrops, maxDrops))))
            .apply(ApplyBonusLootFunction.oreDrops(impl.getOrThrow(Enchantments.FORTUNE))));
    }
}