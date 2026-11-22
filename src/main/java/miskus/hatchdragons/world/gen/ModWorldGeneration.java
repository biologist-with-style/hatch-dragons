package miskus.hatchdragons.world.gen;

public class ModWorldGeneration {

    public static void generateModWorldGen() {

        ModOreGeneration.generateOres();
        ModVegetationGeneration.generateVegetation();
    }
}
