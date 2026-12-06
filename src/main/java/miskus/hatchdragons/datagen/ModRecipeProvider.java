package miskus.hatchdragons.datagen;

import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.ShapedRecipe;
import net.minecraft.recipe.ShapelessRecipe;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        //===================================================
        // Furnace and Blast Furnace Recipes
        //===================================================
        List<ItemConvertible> DRAGON_IRON_SMELTABLES = List.of(ModBlocks.DRAGON_IRON_ORE, ModBlocks.DRAGON_IRON_DEEPSLATE_ORE);
        offerSmelting(exporter, DRAGON_IRON_SMELTABLES, RecipeCategory.MISC, ModItems.DRAGON_IRON, 0.25f, 200, "dragon_iron");
        offerBlasting(exporter, DRAGON_IRON_SMELTABLES, RecipeCategory.MISC, ModItems.DRAGON_IRON, 0.25f, 100, "dragon_iron");


        List<ItemConvertible> DRAGON_BRONZE_SMELTABLES = List.of(ModBlocks.DRAGON_BRONZE_ORE, ModBlocks.DRAGON_BRONZE_DEEPSLATE_ORE);
        offerSmelting(exporter, DRAGON_BRONZE_SMELTABLES, RecipeCategory.MISC, ModItems.DRAGON_BRONZE, 0.35f, 210, "dragon_bronze");
        offerBlasting(exporter, DRAGON_BRONZE_SMELTABLES, RecipeCategory.MISC, ModItems.DRAGON_BRONZE, 0.35f, 100, "dragon_bronze");

        List<ItemConvertible> DRAGON_SILVER_SMELTABLES = List.of(ModBlocks.DRAGON_SILVER_ORE, ModBlocks.DRAGON_SILVER_DEEPSLATE_ORE);
        offerSmelting(exporter, DRAGON_SILVER_SMELTABLES, RecipeCategory.MISC, ModItems.DRAGON_SILVER, 0.50f, 225, "dragon_silver");
        offerBlasting(exporter, DRAGON_SILVER_SMELTABLES, RecipeCategory.MISC, ModItems.DRAGON_SILVER, 0.50f, 110, "dragon_silver");

        List<ItemConvertible> DRAGON_GOLD_SMELTABLES = List.of(ModBlocks.DRAGON_GOLD_ORE, ModBlocks.DRAGON_GOLD_DEEPSLATE_ORE);
        offerSmelting(exporter, DRAGON_GOLD_SMELTABLES, RecipeCategory.MISC, ModItems.DRAGON_GOLD, 0.75f, 250, "dragon_gold");
        offerBlasting(exporter, DRAGON_GOLD_SMELTABLES, RecipeCategory.MISC, ModItems.DRAGON_GOLD, 0.75f, 125, "dragon_gold");

        List<ItemConvertible> DRAGON_BISMUTH_SMELTABLES = List.of(ModBlocks.DRAGON_BISMUTH_ORE, ModBlocks.DRAGON_BISMUTH_DEEPSLATE_ORE);
        offerSmelting(exporter, DRAGON_BISMUTH_SMELTABLES, RecipeCategory.MISC, ModItems.DRAGON_BISMUTH, 1.f, 275, "dragon_bismuth");
        offerBlasting(exporter, DRAGON_BISMUTH_SMELTABLES, RecipeCategory.MISC, ModItems.DRAGON_BISMUTH, 1.f, 150, "dragon_bismuth");
        //===================================================
        // Seed recipes
        //===================================================
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DRAGON_FRUIT_SEEDS, 2)
                        .input(ModItems.DRAGON_FRUIT)
                                .criterion(hasItem(ModItems.DRAGON_FRUIT), conditionsFromItem(ModItems.DRAGON_FRUIT))
                                        .offerTo(exporter);

        //===================================================
        // Ore "Storage" blocks recipes
        //===================================================
        offerStorageBlockRecipe(exporter, ModItems.DRAGON_IRON, ModBlocks.DRAGON_IRON_BLOCK);
        offerStorageBlockRecipe(exporter, ModItems.DRAGON_BRONZE, ModBlocks.DRAGON_BRONZE_BLOCK);
        offerStorageBlockRecipe(exporter, ModItems.DRAGON_SILVER, ModBlocks.DRAGON_SILVER_BLOCK);
        offerStorageBlockRecipe(exporter, ModItems.DRAGON_GOLD, ModBlocks.DRAGON_GOLD_BLOCK);
        offerStorageBlockRecipe(exporter, ModItems.DRAGON_BISMUTH, ModBlocks.DRAGON_BISMUTH_BLOCK);

        //===================================================
        // Sword recipes
        //===================================================
        offerSwordRecipe(exporter, ModItems.COMMON_SCALE, ModItems.COMMON_SCALE_SWORD);
        offerSwordRecipe(exporter, ModItems.RADIANT_SCALE, ModItems.RADIANT_SCALE_SWORD);
        offerSwordRecipe(exporter, ModItems.DRAGON_IRON, ModItems.DRAGON_IRON_SWORD);
        offerSwordRecipe(exporter, ModItems.DRAGON_BRONZE, ModItems.DRAGON_BRONZE_SWORD);
        offerSwordRecipe(exporter, ModItems.DRAGON_SILVER, ModItems.DRAGON_SILVER_SWORD);
        offerSwordRecipe(exporter, ModItems.DRAGON_GOLD, ModItems.DRAGON_GOLD_SWORD);
        offerSwordRecipe(exporter, ModItems.DRAGON_BISMUTH, ModItems.DRAGON_BISMUTH_SWORD);

        //===================================================
        // Pickaxe recipes
        //===================================================
        offerPickaxeRecipe(exporter, ModItems.COMMON_SCALE, ModItems.COMMON_SCALE_PICKAXE);
        offerPickaxeRecipe(exporter, ModItems.RADIANT_SCALE, ModItems.RADIANT_SCALE_PICKAXE);
        offerPickaxeRecipe(exporter, ModItems.DRAGON_IRON, ModItems.DRAGON_IRON_PICKAXE);
        offerPickaxeRecipe(exporter, ModItems.DRAGON_BRONZE, ModItems.DRAGON_BRONZE_PICKAXE);
        offerPickaxeRecipe(exporter, ModItems.DRAGON_SILVER, ModItems.DRAGON_SILVER_PICKAXE);
        offerPickaxeRecipe(exporter, ModItems.DRAGON_GOLD, ModItems.DRAGON_GOLD_PICKAXE);
        offerPickaxeRecipe(exporter, ModItems.DRAGON_BISMUTH, ModItems.DRAGON_BISMUTH_PICKAXE);

        //===================================================
        // Shovel recipes
        //===================================================
        offerShovelRecipe(exporter, ModItems.COMMON_SCALE, ModItems.COMMON_SCALE_SHOVEL);
        offerShovelRecipe(exporter, ModItems.RADIANT_SCALE, ModItems.RADIANT_SCALE_SHOVEL);
        offerShovelRecipe(exporter, ModItems.DRAGON_IRON, ModItems.DRAGON_IRON_SHOVEL);
        offerShovelRecipe(exporter, ModItems.DRAGON_BRONZE, ModItems.DRAGON_BRONZE_SHOVEL);
        offerShovelRecipe(exporter, ModItems.DRAGON_SILVER, ModItems.DRAGON_SILVER_SHOVEL);
        offerShovelRecipe(exporter, ModItems.DRAGON_GOLD, ModItems.DRAGON_GOLD_SHOVEL);
        offerShovelRecipe(exporter, ModItems.DRAGON_BISMUTH, ModItems.DRAGON_BISMUTH_SHOVEL);

        //===================================================
        // Axe recipes
        //===================================================
        offerAxeRecipe(exporter, ModItems.COMMON_SCALE, ModItems.COMMON_SCALE_AXE);
        offerAxeRecipe(exporter, ModItems.RADIANT_SCALE, ModItems.RADIANT_SCALE_AXE);
        offerAxeRecipe(exporter, ModItems.DRAGON_IRON, ModItems.DRAGON_IRON_AXE);
        offerAxeRecipe(exporter, ModItems.DRAGON_BRONZE, ModItems.DRAGON_BRONZE_AXE);
        offerAxeRecipe(exporter, ModItems.DRAGON_SILVER, ModItems.DRAGON_SILVER_AXE);
        offerAxeRecipe(exporter, ModItems.DRAGON_GOLD, ModItems.DRAGON_GOLD_AXE);
        offerAxeRecipe(exporter, ModItems.DRAGON_BISMUTH, ModItems.DRAGON_BISMUTH_AXE);

        //===================================================
        // Hoe recipes
        //===================================================
        offerHoeRecipe(exporter, ModItems.COMMON_SCALE, ModItems.COMMON_SCALE_HOE);
        offerHoeRecipe(exporter, ModItems.RADIANT_SCALE, ModItems.RADIANT_SCALE_HOE);
        offerHoeRecipe(exporter, ModItems.DRAGON_IRON, ModItems.DRAGON_IRON_HOE);
        offerHoeRecipe(exporter, ModItems.DRAGON_BRONZE, ModItems.DRAGON_BRONZE_HOE);
        offerHoeRecipe(exporter, ModItems.DRAGON_SILVER, ModItems.DRAGON_SILVER_HOE);
        offerHoeRecipe(exporter, ModItems.DRAGON_GOLD, ModItems.DRAGON_GOLD_HOE);
        offerHoeRecipe(exporter, ModItems.DRAGON_BISMUTH, ModItems.DRAGON_BISMUTH_HOE);

    }
    //===================================================
    //Recipe Templates
    //===================================================
    private void offerStorageBlockRecipe(
            RecipeExporter exporter,
            ItemConvertible material,
            ItemConvertible block){

                ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, block)
                        .pattern("MMM")
                        .pattern("MMM")
                        .pattern("MMM")
                        .input('M', material)
                        .criterion(hasItem(material),conditionsFromItem(material))
                        .offerTo(exporter);
                ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, material, 9)
                        .input(block)
                        .criterion(hasItem(block),conditionsFromItem(block))
                        .offerTo(exporter);
    }

    private void offerSwordRecipe(
            RecipeExporter exporter,
            ItemConvertible material,
            ItemConvertible result){

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, result)
                .pattern("M")
                .pattern("M")
                .pattern("S")
                .input('M', material)
                .input('S', Items.STICK)
                .criterion(hasItem(material), conditionsFromItem(material))
                .offerTo(exporter);
    }

    private void offerPickaxeRecipe(
            RecipeExporter exporter,
            ItemConvertible material,
            ItemConvertible result){

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, result)
                .pattern("MMM")
                .pattern(" S ")
                .pattern(" S ")
                .input('M', material)
                .input('S', Items.STICK)
                .criterion(hasItem(material), conditionsFromItem(material))
                .offerTo(exporter);
    }

    private void offerShovelRecipe(
            RecipeExporter exporter,
            ItemConvertible material,
            ItemConvertible result){

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, result)
                .pattern("M")
                .pattern("S")
                .pattern("S")
                .input('M', material)
                .input('S', Items.STICK)
                .criterion(hasItem(material), conditionsFromItem(material))
                .offerTo(exporter);
    }

    private void offerAxeRecipe(
            RecipeExporter exporter,
            ItemConvertible material,
            ItemConvertible result){

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, result)
                .pattern("MM")
                .pattern("MS")
                .pattern(" S")
                .input('M', material)
                .input('S', Items.STICK)
                .criterion(hasItem(material), conditionsFromItem(material))
                .offerTo(exporter);
    }

    private void offerHoeRecipe(
            RecipeExporter exporter,
            ItemConvertible material,
            ItemConvertible result){

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, result)
                .pattern("MM")
                .pattern(" S")
                .pattern(" S")
                .input('M', material)
                .input('S', Items.STICK)
                .criterion(hasItem(material), conditionsFromItem(material))
                .offerTo(exporter);
    }

}
