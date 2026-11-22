package miskus.hatchdragons.world;

import miskus.hatchdragons.HatchDragons;
import miskus.hatchdragons.world.ModOrePlacement;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.placementmodifier.*;

import java.util.List;

public class ModPlacedFeatures {

    public static final RegistryKey<PlacedFeature>
            DRAGON_IRON_ORE_PLACED_KEY = registerKey("dragon_iron_ore_placed");
    public static final RegistryKey<PlacedFeature>
            DRAGON_BRONZE_ORE_PLACED_KEY = registerKey("dragon_bronze_ore_placed");
    public static final RegistryKey<PlacedFeature>
            DRAGON_SILVER_ORE_PLACED_KEY = registerKey("dragon_silver_ore_placed");
    public static final RegistryKey<PlacedFeature>
            DRAGON_GOLD_ORE_PLACED_KEY = registerKey("dragon_gold_ore_placed");
    public static final RegistryKey<PlacedFeature>
            DRAGON_BISMUTH_ORE_PLACED_KEY = registerKey("dragon_bismuth_ore_placed");
    public static final RegistryKey<PlacedFeature>
            DRAGON_FRUIT_TREE_PLACED_KEY = registerKey("dragon_fruit_tree_placed");

    public static void bootstrap(Registerable<PlacedFeature> context) {
        var configuredFeatures = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
        register(context, DRAGON_IRON_ORE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.DRAGON_IRON_ORE_KEY),
                ModOrePlacement.modifiersWithCount(14,
                        HeightRangePlacementModifier.trapezoid(
                                YOffset.fixed(-64),
                                YOffset.fixed(64))));
        register(context, DRAGON_BRONZE_ORE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.DRAGON_BRONZE_ORE_KEY),
                ModOrePlacement.modifiersWithCount(10,
                        HeightRangePlacementModifier.trapezoid(
                                YOffset.fixed(-32),
                                YOffset.fixed(96))));
        register(context, DRAGON_SILVER_ORE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.DRAGON_SILVER_ORE_KEY),
                ModOrePlacement.modifiersWithCount(8,
                        HeightRangePlacementModifier.trapezoid(
                                YOffset.fixed(-64),
                                YOffset.fixed(16))));
        register(context, DRAGON_GOLD_ORE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.DRAGON_GOLD_ORE_KEY),
                ModOrePlacement.modifiersWithCount(6,
                        HeightRangePlacementModifier.trapezoid(
                                YOffset.fixed(-64),
                                YOffset.fixed(0))));
        register(context, DRAGON_BISMUTH_ORE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.DRAGON_BISMUTH_ORE_KEY),
                ModOrePlacement.modifiersWithCount(4,
                        HeightRangePlacementModifier.trapezoid(
                                YOffset.fixed(-64),
                                YOffset.fixed(-32))));
        register(context, DRAGON_FRUIT_TREE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.DRAGON_FRUIT_TREE_KEY),
                        RarityFilterPlacementModifier.of(22),
                        SquarePlacementModifier.of(),
                        PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP,
                        BiomePlacementModifier.of());
    }

    public static RegistryKey<PlacedFeature> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(HatchDragons.MOD_ID, name));
    }

    private static void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key,
                                                                                   RegistryEntry<ConfiguredFeature<?, ?>> configuration,
                                                                                   PlacementModifier... modifiers) {
        register(context, key, configuration, List.of(modifiers));
    }
}