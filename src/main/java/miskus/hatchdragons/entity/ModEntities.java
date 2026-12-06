package miskus.hatchdragons.entity;

import miskus.hatchdragons.HatchDragons;
import miskus.hatchdragons.entity.custom.CommonRocktailEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final EntityType<CommonRocktailEntity> COMMON_ROCKTAIL = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(HatchDragons.MOD_ID, "common_rocktail"),
            EntityType.Builder.create(CommonRocktailEntity::new, SpawnGroup.CREATURE)
                    .dimensions(1.6f,1.8f).build());


    public static void registerModEntities() {

        FabricDefaultAttributeRegistry.register(
                COMMON_ROCKTAIL,
                CommonRocktailEntity.createAttributes()
        );





        HatchDragons.LOGGER.info("Registering Mod Entities for " + HatchDragons.MOD_ID);
    }
}
