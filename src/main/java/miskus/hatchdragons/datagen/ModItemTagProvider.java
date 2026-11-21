package miskus.hatchdragons.datagen;

import miskus.hatchdragons.item.ModItems;
import miskus.hatchdragons.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(ModTags.Items.DRAGON_ORE_ITEMS)
                .add(ModItems.DRAGON_IRON)
                .add(ModItems.DRAGON_BRONZE)
                .add(ModItems.DRAGON_SILVER)
                .add(ModItems.DRAGON_GOLD)
                .add(ModItems.DRAGON_BISMUTH);

        getOrCreateTagBuilder(ItemTags.SWORDS)
                .add(ModItems.COMMON_SCALE_SWORD)
                .add(ModItems.RADIANT_SCALE_SWORD)
                .add(ModItems.DRAGON_IRON_SWORD)
                .add(ModItems.DRAGON_BRONZE_SWORD)
                .add(ModItems.DRAGON_SILVER_SWORD)
                .add(ModItems.DRAGON_GOLD_SWORD)
                .add(ModItems.DRAGON_BISMUTH_SWORD);

        getOrCreateTagBuilder(ItemTags.PICKAXES)
                .add(ModItems.COMMON_SCALE_PICKAXE)
                .add(ModItems.RADIANT_SCALE_PICKAXE)
                .add(ModItems.DRAGON_IRON_PICKAXE)
                .add(ModItems.DRAGON_BRONZE_PICKAXE)
                .add(ModItems.DRAGON_SILVER_PICKAXE)
                .add(ModItems.DRAGON_GOLD_PICKAXE)
                .add(ModItems.DRAGON_BISMUTH_PICKAXE);

        getOrCreateTagBuilder(ItemTags.SHOVELS)
                .add(ModItems.COMMON_SCALE_SHOVEL)
                .add(ModItems.RADIANT_SCALE_SHOVEL)
                .add(ModItems.DRAGON_IRON_SHOVEL)
                .add(ModItems.DRAGON_BRONZE_SHOVEL)
                .add(ModItems.DRAGON_SILVER_SHOVEL)
                .add(ModItems.DRAGON_GOLD_SHOVEL)
                .add(ModItems.DRAGON_BISMUTH_SHOVEL);

        getOrCreateTagBuilder(ItemTags.AXES)
                .add(ModItems.COMMON_SCALE_AXE)
                .add(ModItems.RADIANT_SCALE_AXE)
                .add(ModItems.DRAGON_IRON_AXE)
                .add(ModItems.DRAGON_BRONZE_AXE)
                .add(ModItems.DRAGON_SILVER_AXE)
                .add(ModItems.DRAGON_GOLD_AXE)
                .add(ModItems.DRAGON_BISMUTH_AXE);

        getOrCreateTagBuilder(ItemTags.HOES)
                .add(ModItems.COMMON_SCALE_HOE)
                .add(ModItems.RADIANT_SCALE_HOE)
                .add(ModItems.DRAGON_IRON_HOE)
                .add(ModItems.DRAGON_BRONZE_HOE)
                .add(ModItems.DRAGON_SILVER_HOE)
                .add(ModItems.DRAGON_GOLD_HOE)
                .add(ModItems.DRAGON_BISMUTH_HOE);

    }
}
