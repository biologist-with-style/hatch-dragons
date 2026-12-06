package miskus.hatchdragons.item;

import miskus.hatchdragons.HatchDragons;
import miskus.hatchdragons.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup HATCH_DRAGONS_BLOCKS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(HatchDragons.MOD_ID, "hatch_dragons_blocks"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModBlocks.CHISELED_ANCIENT_STONE))
                    .displayName(Text.translatable("itemgroup.hatchdragons.hatch_dragons_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.DRAGON_IRON_ORE);
                        entries.add(ModBlocks.DRAGON_BRONZE_ORE);
                        entries.add(ModBlocks.DRAGON_SILVER_ORE);
                        entries.add(ModBlocks.DRAGON_GOLD_ORE);
                        entries.add(ModBlocks.DRAGON_BISMUTH_ORE);

                        entries.add(ModBlocks.DRAGON_IRON_DEEPSLATE_ORE);
                        entries.add(ModBlocks.DRAGON_BRONZE_DEEPSLATE_ORE);
                        entries.add(ModBlocks.DRAGON_SILVER_DEEPSLATE_ORE);
                        entries.add(ModBlocks.DRAGON_GOLD_DEEPSLATE_ORE);
                        entries.add(ModBlocks.DRAGON_BISMUTH_DEEPSLATE_ORE);

                        entries.add(ModBlocks.DRAGON_IRON_BLOCK);
                        entries.add(ModBlocks.DRAGON_BRONZE_BLOCK);
                        entries.add(ModBlocks.DRAGON_SILVER_BLOCK);
                        entries.add(ModBlocks.DRAGON_GOLD_BLOCK);
                        entries.add(ModBlocks.DRAGON_BISMUTH_BLOCK);

                        entries.add(ModBlocks.ANCIENT_STONE);
                        entries.add(ModBlocks.POLISHED_ANCIENT_STONE);
                        entries.add(ModBlocks.ANCIENT_STONE_BRICKS);
                        entries.add(ModBlocks.CHISELED_ANCIENT_STONE);
                        entries.add(ModBlocks.ANCIENT_STONE_STAIRS);
                        entries.add(ModBlocks.ANCIENT_STONE_SLAB);
                        entries.add(ModBlocks.ANCIENT_STONE_WALL);
                        entries.add(ModBlocks.ANCIENT_STONE_PRESSURE_PLATE);
                        entries.add(ModBlocks.ANCIENT_STONE_BUTTON);
                        entries.add(ModBlocks.DRAGON_FRUIT_TREE_BLOCK);

                      }).build());

    public static final ItemGroup HATCH_DRAGONS_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(HatchDragons.MOD_ID, "hatch_dragons_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.COMMON_SCALE))
                    .displayName(Text.translatable("itemgroup.hatchdragons.hatch_dragons_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.COMMON_SCALE);
                        entries.add(ModItems.RADIANT_SCALE);
                        entries.add(ModItems.DRAGON_IRON);
                        entries.add(ModItems.DRAGON_BRONZE);
                        entries.add(ModItems.DRAGON_SILVER);
                        entries.add(ModItems.DRAGON_GOLD);
                        entries.add(ModItems.DRAGON_BISMUTH);
                        entries.add(ModItems.DRAGON_FRUIT);
                        entries.add(ModItems.DRAGON_FRUIT_SEEDS);
                        entries.add(ModItems.DRAGON_WORLD_MUSIC_DISC);

                    }).build());

    public static final ItemGroup HATCH_DRAGONS_TOOLS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(HatchDragons.MOD_ID, "hatch_dragons_tools"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.RADIANT_SCALE_SWORD))
                    .displayName(Text.translatable("itemgroup.hatchdragons.hatch_dragons_tools"))
                    .entries((displayContext, entries) -> {

                        entries.add(ModItems.COMMON_SCALE_SWORD);
                        entries.add(ModItems.COMMON_SCALE_SHOVEL);
                        entries.add(ModItems.COMMON_SCALE_PICKAXE);
                        entries.add(ModItems.COMMON_SCALE_AXE);
                        entries.add(ModItems.COMMON_SCALE_HOE);

                        entries.add(ModItems.RADIANT_SCALE_SWORD);
                        entries.add(ModItems.RADIANT_SCALE_SHOVEL);
                        entries.add(ModItems.RADIANT_SCALE_PICKAXE);
                        entries.add(ModItems.RADIANT_SCALE_AXE);
                        entries.add(ModItems.RADIANT_SCALE_HOE);

                        entries.add(ModItems.DRAGON_IRON_SWORD);
                        entries.add(ModItems.DRAGON_IRON_SHOVEL);
                        entries.add(ModItems.DRAGON_IRON_PICKAXE);
                        entries.add(ModItems.DRAGON_IRON_AXE);
                        entries.add(ModItems.DRAGON_IRON_HOE);

                        entries.add(ModItems.DRAGON_BRONZE_SWORD);
                        entries.add(ModItems.DRAGON_BRONZE_SHOVEL);
                        entries.add(ModItems.DRAGON_BRONZE_PICKAXE);
                        entries.add(ModItems.DRAGON_BRONZE_AXE);
                        entries.add(ModItems.DRAGON_BRONZE_HOE);

                        entries.add(ModItems.DRAGON_SILVER_SWORD);
                        entries.add(ModItems.DRAGON_SILVER_SHOVEL);
                        entries.add(ModItems.DRAGON_SILVER_PICKAXE);
                        entries.add(ModItems.DRAGON_SILVER_AXE);
                        entries.add(ModItems.DRAGON_SILVER_HOE);

                        entries.add(ModItems.DRAGON_GOLD_SWORD);
                        entries.add(ModItems.DRAGON_GOLD_SHOVEL);
                        entries.add(ModItems.DRAGON_GOLD_PICKAXE);
                        entries.add(ModItems.DRAGON_GOLD_AXE);
                        entries.add(ModItems.DRAGON_GOLD_HOE);

                        entries.add(ModItems.DRAGON_BISMUTH_SWORD);
                        entries.add(ModItems.DRAGON_BISMUTH_SHOVEL);
                        entries.add(ModItems.DRAGON_BISMUTH_PICKAXE);
                        entries.add(ModItems.DRAGON_BISMUTH_AXE);
                        entries.add(ModItems.DRAGON_BISMUTH_HOE);

                    }).build());

    public static final ItemGroup HATCH_DRAGONS_SPAWN_EGGS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(HatchDragons.MOD_ID, "hatch_dragons_spawn_eggs"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.COMMON_ROCKTAIL_SPAWN_EGG))
                    .displayName(Text.translatable("itemgroup.hatchdragons.hatch_dragons_spawn_eggs"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.COMMON_ROCKTAIL_SPAWN_EGG);

                    }).build());

    public static void registerItemGroups(){
        HatchDragons.LOGGER.info("Registering Item Groups for" + HatchDragons.MOD_ID);
    }
}
