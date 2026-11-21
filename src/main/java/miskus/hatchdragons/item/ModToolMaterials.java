package miskus.hatchdragons.item;

import com.google.common.base.Suppliers;
import miskus.hatchdragons.util.ModTags;
import net.minecraft.block.Block;
import net.minecraft.item.Items;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;

import java.util.function.Supplier;

public enum ModToolMaterials implements ToolMaterial {
    DRAGON_IRON(ModTags.Blocks.INCORRECT_FOR_DRAGON_IRON_TOOL, 320, 6.5F, 2.0F, 16, () -> Ingredient.ofItems(ModItems.DRAGON_IRON)),
    COMMON_SCALE(ModTags.Blocks.INCORRECT_FOR_COMMON_SCALE_TOOL, 450, 7.0F, 2.5F, 18, () -> Ingredient.ofItems(ModItems.COMMON_SCALE)),
    DRAGON_BRONZE(ModTags.Blocks.INCORRECT_FOR_DRAGON_BRONZE_TOOL, 700, 7.5F, 3.0F, 20, () -> Ingredient.ofItems(ModItems.DRAGON_BRONZE)),
    RADIANT_SCALE(ModTags.Blocks.INCORRECT_FOR_RADIANT_SCALE_TOOL, 1000, 8.0F, 3.5F, 24, () -> Ingredient.ofItems(ModItems.RADIANT_SCALE)),
    DRAGON_SILVER(ModTags.Blocks.INCORRECT_FOR_DRAGON_SILVER_TOOL, 1200, 8.5F, 4.0F, 26, () -> Ingredient.ofItems(ModItems.DRAGON_SILVER)),
    DRAGON_GOLD(ModTags.Blocks.INCORRECT_FOR_DRAGON_GOLD_TOOL, 1500, 9.0F, 4.0F, 30, () -> Ingredient.ofItems(ModItems.DRAGON_GOLD)),
    DRAGON_BISMUTH(ModTags.Blocks.INCORRECT_FOR_DRAGON_BISMUTH_TOOL, 1900, 9.5F, 4.5F, 34, () -> Ingredient.ofItems(ModItems.DRAGON_BISMUTH));

    private final TagKey<Block> inverseTag;
    private final int itemDurability;
    private final float miningSpeed;
    private final float attackDamage;
    private final int enchantability;
    private final Supplier<Ingredient> repairIngredient;

    ModToolMaterials(final TagKey<Block> inverseTag, final int itemDurability, final float miningSpeed,
                     final float attackDamage, final int enchantability, final Supplier<Ingredient> repairIngredient) {
        this.inverseTag = inverseTag;
        this.itemDurability = itemDurability;
        this.miningSpeed = miningSpeed;
        this.attackDamage = attackDamage;
        this.enchantability = enchantability;
        this.repairIngredient = Suppliers.memoize(repairIngredient::get);
    }

    @Override
    public int getDurability() {
        return this.itemDurability;
    }

    @Override
    public float getMiningSpeedMultiplier() {
        return this.miningSpeed;
    }

    @Override
    public float getAttackDamage() {
        return this.attackDamage;
    }

    @Override
    public TagKey<Block> getInverseTag() {
        return this.inverseTag;
    }

    @Override
    public int getEnchantability() {
        return this.enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }
}
