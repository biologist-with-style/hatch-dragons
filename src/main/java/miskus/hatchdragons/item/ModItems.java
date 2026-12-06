package miskus.hatchdragons.item;

import miskus.hatchdragons.HatchDragons;
import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.entity.ModEntities;
import miskus.hatchdragons.item.custom.DragonFruitSeedsItem;
import miskus.hatchdragons.sound.ModSounds;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item COMMON_SCALE = registerItem("common_scale", new Item(new Item.Settings()));
    public static final Item RADIANT_SCALE = registerItem("radiant_scale", new Item(new Item.Settings()));
    public static final Item DRAGON_IRON = registerItem("dragon_iron", new Item(new Item.Settings()));
    public static final Item DRAGON_BRONZE = registerItem("dragon_bronze", new Item(new Item.Settings()));
    public static final Item DRAGON_SILVER = registerItem("dragon_silver", new Item(new Item.Settings()));
    public static final Item DRAGON_GOLD = registerItem("dragon_gold", new Item(new Item.Settings()));
    public static final Item DRAGON_BISMUTH = registerItem("dragon_bismuth", new Item(new Item.Settings()));

    public static final Item DRAGON_FRUIT = registerItem("dragon_fruit", new Item(new Item.Settings().food(ModFoodComponents.DRAGON_FRUIT)));
    public static final Item DRAGON_FRUIT_SEEDS =
            registerItem("dragon_fruit_seeds",
                    new DragonFruitSeedsItem(
                            new Item.Settings()));

    public static final Item COMMON_SCALE_SWORD = registerItem("common_scale_sword",
            new SwordItem(ModToolMaterials.COMMON_SCALE, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.COMMON_SCALE,3, -2.4f))));
    public static final Item COMMON_SCALE_PICKAXE = registerItem("common_scale_pickaxe",
            new PickaxeItem(ModToolMaterials.COMMON_SCALE, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.COMMON_SCALE,1, -2.8f))));
    public static final Item COMMON_SCALE_SHOVEL = registerItem("common_scale_shovel",
            new ShovelItem(ModToolMaterials.COMMON_SCALE, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.COMMON_SCALE,1.5f, -3.0f))));
    public static final Item COMMON_SCALE_AXE = registerItem("common_scale_axe",
            new AxeItem(ModToolMaterials.COMMON_SCALE, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.COMMON_SCALE,6, -3.2f))));
    public static final Item COMMON_SCALE_HOE = registerItem("common_scale_hoe",
            new HoeItem(ModToolMaterials.COMMON_SCALE, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.COMMON_SCALE,0, -3f))));

    public static final Item RADIANT_SCALE_SWORD = registerItem("radiant_scale_sword",
            new SwordItem(ModToolMaterials.RADIANT_SCALE, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.RADIANT_SCALE,3, -2.4f))));
    public static final Item RADIANT_SCALE_PICKAXE = registerItem("radiant_scale_pickaxe",
            new PickaxeItem(ModToolMaterials.RADIANT_SCALE, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.RADIANT_SCALE,1, -2.8f))));
    public static final Item RADIANT_SCALE_SHOVEL = registerItem("radiant_scale_shovel",
            new ShovelItem(ModToolMaterials.RADIANT_SCALE, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.RADIANT_SCALE,1.5f, -3.0f))));
    public static final Item RADIANT_SCALE_AXE = registerItem("radiant_scale_axe",
            new AxeItem(ModToolMaterials.RADIANT_SCALE, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.RADIANT_SCALE,6, -3.2f))));
    public static final Item RADIANT_SCALE_HOE = registerItem("radiant_scale_hoe",
            new HoeItem(ModToolMaterials.RADIANT_SCALE, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.RADIANT_SCALE,0, -3f))));

    public static final Item DRAGON_IRON_SWORD = registerItem("dragon_iron_sword",
            new SwordItem(ModToolMaterials.DRAGON_IRON, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.DRAGON_IRON,3, -2.4f))));
    public static final Item DRAGON_IRON_PICKAXE = registerItem("dragon_iron_pickaxe",
            new PickaxeItem(ModToolMaterials.DRAGON_IRON, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.DRAGON_IRON,1, -2.8f))));
    public static final Item DRAGON_IRON_SHOVEL = registerItem("dragon_iron_shovel",
            new ShovelItem(ModToolMaterials.DRAGON_IRON, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.DRAGON_IRON,1.5f, -3.0f))));
    public static final Item DRAGON_IRON_AXE = registerItem("dragon_iron_axe",
            new AxeItem(ModToolMaterials.DRAGON_IRON, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.DRAGON_IRON,6, -3.2f))));
    public static final Item DRAGON_IRON_HOE = registerItem("dragon_iron_hoe",
            new HoeItem(ModToolMaterials.DRAGON_IRON, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.DRAGON_IRON,0, -3f))));

    public static final Item DRAGON_BRONZE_SWORD = registerItem("dragon_bronze_sword",
            new SwordItem(ModToolMaterials.DRAGON_BRONZE, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.DRAGON_BRONZE,3, -2.4f))));
    public static final Item DRAGON_BRONZE_PICKAXE = registerItem("dragon_bronze_pickaxe",
            new PickaxeItem(ModToolMaterials.DRAGON_BRONZE, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.DRAGON_BRONZE,1, -2.8f))));
    public static final Item DRAGON_BRONZE_SHOVEL = registerItem("dragon_bronze_shovel",
            new ShovelItem(ModToolMaterials.DRAGON_BRONZE, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.DRAGON_BRONZE,1.5f, -3.0f))));
    public static final Item DRAGON_BRONZE_AXE = registerItem("dragon_bronze_axe",
            new AxeItem(ModToolMaterials.DRAGON_BRONZE, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.DRAGON_BRONZE,6, -3.2f))));
    public static final Item DRAGON_BRONZE_HOE = registerItem("dragon_bronze_hoe",
            new HoeItem(ModToolMaterials.DRAGON_BRONZE, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.DRAGON_BRONZE,0, -3f))));

    public static final Item DRAGON_SILVER_SWORD = registerItem("dragon_silver_sword",
            new SwordItem(ModToolMaterials.DRAGON_SILVER, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.DRAGON_SILVER,3, -2.4f))));
    public static final Item DRAGON_SILVER_PICKAXE = registerItem("dragon_silver_pickaxe",
            new PickaxeItem(ModToolMaterials.DRAGON_SILVER, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.DRAGON_SILVER,1, -2.8f))));
    public static final Item DRAGON_SILVER_SHOVEL = registerItem("dragon_silver_shovel",
            new ShovelItem(ModToolMaterials.DRAGON_SILVER, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.DRAGON_SILVER,1.5f, -3.0f))));
    public static final Item DRAGON_SILVER_AXE = registerItem("dragon_silver_axe",
            new AxeItem(ModToolMaterials.DRAGON_SILVER, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.DRAGON_SILVER,6, -3.2f))));
    public static final Item DRAGON_SILVER_HOE = registerItem("dragon_silver_hoe",
            new HoeItem(ModToolMaterials.DRAGON_SILVER, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.DRAGON_SILVER,0, -3f))));

    public static final Item DRAGON_GOLD_SWORD = registerItem("dragon_gold_sword",
            new SwordItem(ModToolMaterials.DRAGON_GOLD, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.DRAGON_GOLD,3, -2.4f))));
    public static final Item DRAGON_GOLD_PICKAXE = registerItem("dragon_gold_pickaxe",
            new PickaxeItem(ModToolMaterials.DRAGON_GOLD, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.DRAGON_GOLD,1, -2.8f))));
    public static final Item DRAGON_GOLD_SHOVEL = registerItem("dragon_gold_shovel",
            new ShovelItem(ModToolMaterials.DRAGON_GOLD, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.DRAGON_GOLD,1.5f, -3.0f))));
    public static final Item DRAGON_GOLD_AXE = registerItem("dragon_gold_axe",
            new AxeItem(ModToolMaterials.DRAGON_GOLD, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.DRAGON_GOLD,6, -3.2f))));
    public static final Item DRAGON_GOLD_HOE = registerItem("dragon_gold_hoe",
            new HoeItem(ModToolMaterials.DRAGON_GOLD, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.DRAGON_GOLD,0, -3f))));

    public static final Item DRAGON_BISMUTH_SWORD = registerItem("dragon_bismuth_sword",
            new SwordItem(ModToolMaterials.DRAGON_BISMUTH, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.DRAGON_BISMUTH,3, -2.4f))));
    public static final Item DRAGON_BISMUTH_PICKAXE = registerItem("dragon_bismuth_pickaxe",
            new PickaxeItem(ModToolMaterials.DRAGON_BISMUTH, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.DRAGON_BISMUTH,1, -2.8f))));
    public static final Item DRAGON_BISMUTH_SHOVEL = registerItem("dragon_bismuth_shovel",
            new ShovelItem(ModToolMaterials.DRAGON_BISMUTH, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.DRAGON_BISMUTH,1.5f, -3.0f))));
    public static final Item DRAGON_BISMUTH_AXE = registerItem("dragon_bismuth_axe",
            new AxeItem(ModToolMaterials.DRAGON_BISMUTH, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.DRAGON_BISMUTH,6, -3.2f))));
    public static final Item DRAGON_BISMUTH_HOE = registerItem("dragon_bismuth_hoe",
            new HoeItem(ModToolMaterials.DRAGON_BISMUTH, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.DRAGON_BISMUTH,0, -3f))));

    public static final Item DRAGON_WORLD_MUSIC_DISC = registerItem("dragon_world_music_disc",
            new Item(new Item.Settings().jukeboxPlayable(ModSounds.DRAGON_WORLD_MUSIC_DISC_KEY).maxCount(1)));







    public static final Item COMMON_ROCKTAIL_SPAWN_EGG =
            registerItem("common_rocktail_spawn_egg",
                    new SpawnEggItem(
                            ModEntities.COMMON_ROCKTAIL,
                            0x4E4538,
                            0xC2B454,
                            new Item.Settings()
                    ));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(HatchDragons.MOD_ID, name), item);
    }
    public static void registerModItems() {
        HatchDragons.LOGGER.info("Registering Mod Items for " + HatchDragons.MOD_ID);
    }
}
