package miskus.hatchdragons.datagen;

import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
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


        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DRAGON_IRON_BLOCK)
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModItems.DRAGON_IRON)
                .criterion(hasItem(ModItems.DRAGON_IRON), conditionsFromItem(ModItems.DRAGON_IRON))
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DRAGON_IRON, 9)
                .input(ModBlocks.DRAGON_IRON_BLOCK)
                .criterion(hasItem(ModBlocks.DRAGON_IRON_BLOCK), conditionsFromItem(ModBlocks.DRAGON_IRON_BLOCK))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DRAGON_BRONZE_BLOCK)
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModItems.DRAGON_BRONZE)
                .criterion(hasItem(ModItems.DRAGON_BRONZE), conditionsFromItem(ModItems.DRAGON_BRONZE))
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DRAGON_BRONZE, 9)
                .input(ModBlocks.DRAGON_BRONZE_BLOCK)
                .criterion(hasItem(ModBlocks.DRAGON_BRONZE_BLOCK), conditionsFromItem(ModBlocks.DRAGON_BRONZE_BLOCK))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DRAGON_SILVER_BLOCK)
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModItems.DRAGON_SILVER)
                .criterion(hasItem(ModItems.DRAGON_SILVER), conditionsFromItem(ModItems.DRAGON_SILVER))
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DRAGON_SILVER, 9)
                .input(ModBlocks.DRAGON_SILVER_BLOCK)
                .criterion(hasItem(ModBlocks.DRAGON_SILVER_BLOCK), conditionsFromItem(ModBlocks.DRAGON_SILVER_BLOCK))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DRAGON_GOLD_BLOCK)
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModItems.DRAGON_GOLD)
                .criterion(hasItem(ModItems.DRAGON_GOLD), conditionsFromItem(ModItems.DRAGON_GOLD))
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DRAGON_GOLD, 9)
                .input(ModBlocks.DRAGON_GOLD_BLOCK)
                .criterion(hasItem(ModBlocks.DRAGON_GOLD_BLOCK), conditionsFromItem(ModBlocks.DRAGON_GOLD_BLOCK))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DRAGON_BISMUTH_BLOCK)
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModItems.DRAGON_BISMUTH)
                .criterion(hasItem(ModItems.DRAGON_BISMUTH), conditionsFromItem(ModItems.DRAGON_BISMUTH))
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DRAGON_BISMUTH, 9)
                .input(ModBlocks.DRAGON_BISMUTH_BLOCK)
                .criterion(hasItem(ModBlocks.DRAGON_BISMUTH_BLOCK), conditionsFromItem(ModBlocks.DRAGON_BISMUTH_BLOCK))
                .offerTo(exporter);
    }
}
