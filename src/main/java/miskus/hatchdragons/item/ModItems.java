package miskus.hatchdragons.item;

import miskus.hatchdragons.HatchDragons;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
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

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(HatchDragons.MOD_ID, name), item);
    }
    public static void registerModItems() {
        HatchDragons.LOGGER.info("Registering Mod Items for " + HatchDragons.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(COMMON_SCALE);
            entries.add(RADIANT_SCALE);
            entries.add(DRAGON_IRON);
            entries.add(DRAGON_BRONZE);
            entries.add(DRAGON_SILVER);
            entries.add(DRAGON_GOLD);
            entries.add(DRAGON_BISMUTH);
        });
    }
}
