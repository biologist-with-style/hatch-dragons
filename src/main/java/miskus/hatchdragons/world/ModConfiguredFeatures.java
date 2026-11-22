package miskus.hatchdragons.world;

import miskus.hatchdragons.HatchDragons;
import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.block.custom.DragonFruitTreeBlock;
import net.minecraft.block.BlockState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.util.collection.DataPool;
import net.minecraft.world.gen.feature.*;

import java.util.List;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;

public class ModConfiguredFeatures {

    public static final RegistryKey<ConfiguredFeature<?, ?>> DRAGON_IRON_ORE_KEY = registerKey("dragon_iron_ore");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DRAGON_BRONZE_ORE_KEY = registerKey("dragon_bronze_ore");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DRAGON_SILVER_ORE_KEY = registerKey("dragon_silver_ore");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DRAGON_GOLD_ORE_KEY = registerKey("dragon_gold_ore");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DRAGON_BISMUTH_ORE_KEY = registerKey("dragon_bismuth_ore");
    public static final RegistryKey<ConfiguredFeature<? ,?>> DRAGON_FRUIT_TREE_KEY = registerKey("dragon_fruit_tree");


    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {

        RuleTest stoneReplaceables = new TagMatchRuleTest(
                BlockTags.STONE_ORE_REPLACEABLES);

        RuleTest deepslateReplaceables = new TagMatchRuleTest(
                BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        List<OreFeatureConfig.Target>
                overworldDragonIronOres = List.of(OreFeatureConfig.createTarget(stoneReplaceables, ModBlocks.DRAGON_IRON_ORE.getDefaultState()),
                OreFeatureConfig.createTarget(deepslateReplaceables, ModBlocks.DRAGON_IRON_DEEPSLATE_ORE.getDefaultState()));
        List<OreFeatureConfig.Target>
                overworldDragonBronzeOres = List.of(OreFeatureConfig.createTarget(stoneReplaceables, ModBlocks.DRAGON_BRONZE_ORE.getDefaultState()),
                OreFeatureConfig.createTarget(deepslateReplaceables, ModBlocks.DRAGON_BRONZE_DEEPSLATE_ORE.getDefaultState()));
        List<OreFeatureConfig.Target>
                overworldDragonSilverOres = List.of(OreFeatureConfig.createTarget(stoneReplaceables, ModBlocks.DRAGON_SILVER_ORE.getDefaultState()),
                OreFeatureConfig.createTarget(deepslateReplaceables, ModBlocks.DRAGON_SILVER_DEEPSLATE_ORE.getDefaultState()));
        List<OreFeatureConfig.Target>
                overworldDragonGoldOres = List.of(OreFeatureConfig.createTarget(stoneReplaceables, ModBlocks.DRAGON_GOLD_ORE.getDefaultState()),
                OreFeatureConfig.createTarget(deepslateReplaceables, ModBlocks.DRAGON_GOLD_DEEPSLATE_ORE.getDefaultState()));
        List<OreFeatureConfig.Target>
                overworldDragonBismuthOres = List.of(OreFeatureConfig.createTarget(stoneReplaceables, ModBlocks.DRAGON_BISMUTH_ORE.getDefaultState()),
                OreFeatureConfig.createTarget(deepslateReplaceables, ModBlocks.DRAGON_BISMUTH_DEEPSLATE_ORE.getDefaultState()));


        register(context, DRAGON_IRON_ORE_KEY, Feature.ORE, new OreFeatureConfig(overworldDragonIronOres, 9));
        register(context, DRAGON_BRONZE_ORE_KEY, Feature.ORE, new OreFeatureConfig(overworldDragonBronzeOres, 8));
        register(context, DRAGON_SILVER_ORE_KEY, Feature.ORE, new OreFeatureConfig(overworldDragonSilverOres, 7));
        register(context, DRAGON_GOLD_ORE_KEY, Feature.ORE, new OreFeatureConfig(overworldDragonGoldOres, 6));
        register(context, DRAGON_BISMUTH_ORE_KEY, Feature.ORE, new OreFeatureConfig(overworldDragonBismuthOres, 5));
        register(context, DRAGON_FRUIT_TREE_KEY, Feature.RANDOM_PATCH,
                ConfiguredFeatures.createRandomPatchFeatureConfig
                        (4,PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                                new SimpleBlockFeatureConfig(new WeightedBlockStateProvider(DataPool.<BlockState>builder()
                                        .add(ModBlocks.DRAGON_FRUIT_TREE_BLOCK.getDefaultState()
                                                .with(DragonFruitTreeBlock.AGE, 2),1)
                                        .add(ModBlocks.DRAGON_FRUIT_TREE_BLOCK.getDefaultState()
                                                .with(DragonFruitTreeBlock.AGE, 3),1).build())))));
    }

    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(HatchDragons.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}