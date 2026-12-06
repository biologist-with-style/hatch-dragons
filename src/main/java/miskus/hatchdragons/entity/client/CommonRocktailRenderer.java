package miskus.hatchdragons.entity.client;

import miskus.hatchdragons.entity.custom.CommonRocktailEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class CommonRocktailRenderer extends GeoEntityRenderer<CommonRocktailEntity> {

    public CommonRocktailRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new CommonRocktailModel());
    }

    @Override
    public void renderRecursively(
            MatrixStack poseStack,
            CommonRocktailEntity animatable,
            GeoBone bone,
            RenderLayer renderType,
            VertexConsumerProvider bufferSource,
            VertexConsumer buffer,
            boolean isReRender,
            float partialTick,
            int packedLight,
            int packedOverlay,
            int colour
    ) {
        super.renderRecursively(
                poseStack,
                animatable,
                bone,
                renderType,
                bufferSource,
                buffer,
                isReRender,
                partialTick,
                packedLight,
                packedOverlay,
                colour
        );

        if ("Riderseat".equals(bone.getName())) {
            var worldPos = bone.getWorldPosition();
            Vec3d worldVec = new Vec3d(worldPos.x, worldPos.y, worldPos.z);
            Vec3d worldOffset = worldVec.subtract(animatable.getPos());
            Vec3d localOffset = worldOffset.rotateY((float) Math.toRadians(animatable.bodyYaw));
            double safeY = Math.max(localOffset.y, animatable.getHeight() * 0.75D);
            animatable.setRiderSeatOffset(new Vec3d(localOffset.x, safeY, localOffset.z));
        }
    }
}
