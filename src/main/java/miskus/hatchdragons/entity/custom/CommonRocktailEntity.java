package miskus.hatchdragons.entity.custom;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class CommonRocktailEntity extends DragonEntity {

    private static final DragonCharacteristics.AnimationSet ANIMATIONS =
            DragonCharacteristics.AnimationSet.fromPrefix("shorttail_wyvern", 1.55D);

    @Override
    protected int getBaseTameFruitCount() {
        return 8;
    }

    public CommonRocktailEntity(EntityType<? extends TameableEntity> entityType, World world) {
        super(entityType, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return DragonEntity.baseDragonAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.18D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 4.0D);
    }

    @Override
    protected DragonCharacteristics.ActivityType getActivityType() {
        return DragonCharacteristics.ActivityType.DIURNAL;
    }

    @Override
    protected DragonCharacteristics.Temperament getTemperament() {
        return DragonCharacteristics.Temperament.NEUTRAL;
    }

    @Override
    protected DragonCharacteristics.HabitatType getHabitatType() {
        return DragonCharacteristics.HabitatType.TERRESTRIAL;
    }

    @Override
    protected DragonCharacteristics.DietType getDietType() {
        return DragonCharacteristics.DietType.OMNIVORE;
    }

    @Override
    protected DragonCharacteristics.SocialType getSocialType() {
        return DragonCharacteristics.SocialType.PAIR;
    }

    @Override
    protected DragonCharacteristics.SizeCategory getSizeCategory() {
        return DragonCharacteristics.SizeCategory.BIG;
    }

    @Override
    public boolean isTameFood(ItemStack stack) {
        return false;
    }

    @Override
    protected boolean canFly() {
        return true;
    }

    @Override
    protected DragonCharacteristics.AnimationSet getAnimations() {
        return ANIMATIONS;
    }
    @Override
    protected int getRoarDurationTicks() {
        return 55;
    }
}
