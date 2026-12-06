package miskus.hatchdragons;

import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.entity.ModEntities;
import miskus.hatchdragons.entity.client.CommonRocktailRenderer;
import miskus.hatchdragons.network.DragonRiderInputClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;

public class HatchDragonsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        BlockRenderLayerMap.INSTANCE.putBlock(
                ModBlocks.DRAGON_FRUIT_TREE_BLOCK,
                RenderLayer.getCutout()
        );
        DragonRiderInputClient.register();
        EntityRendererRegistry.register(
                ModEntities.COMMON_ROCKTAIL,
                CommonRocktailRenderer::new
        );
    }
}
