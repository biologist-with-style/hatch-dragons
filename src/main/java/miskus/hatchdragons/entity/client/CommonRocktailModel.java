package miskus.hatchdragons.entity.client;

import miskus.hatchdragons.HatchDragons;
import miskus.hatchdragons.entity.custom.CommonRocktailEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class CommonRocktailModel extends GeoModel<CommonRocktailEntity> {

    @Override
    public Identifier getModelResource(CommonRocktailEntity animatable) {
        return Identifier.of(
                HatchDragons.MOD_ID,
                "geo/common_rocktail.geo.json"
        );
    }

    @Override
    public Identifier getTextureResource(CommonRocktailEntity animatable) {
        return Identifier.of(
                HatchDragons.MOD_ID,
                "textures/entity/common_rocktail.png"
        );
    }

    @Override
    public Identifier getAnimationResource(CommonRocktailEntity animatable) {
        return Identifier.of(
                HatchDragons.MOD_ID,
                "animations/shorttail_wyvern.animation.json"
        );
    }

}