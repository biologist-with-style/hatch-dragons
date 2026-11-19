package miskus.hatchdragons.datagen;

import miskus.hatchdragons.item.ModItems;
import miskus.hatchdragons.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;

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

    }
}
