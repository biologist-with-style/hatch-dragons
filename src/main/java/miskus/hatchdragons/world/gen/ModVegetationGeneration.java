package miskus.hatchdragons.world.gen;

import miskus.hatchdragons.world.ModPlacedFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.gen.GenerationStep;

public class ModVegetationGeneration {

    public static void generateVegetation(){
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.VEGETAL_DECORATION,
                ModPlacedFeatures.DRAGON_FRUIT_TREE_PLACED_KEY);
    }
}
