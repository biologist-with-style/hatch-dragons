package miskus.hatchdragons.network;

import miskus.hatchdragons.entity.custom.DragonEntity;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.network.ServerPlayerEntity;

public final class DragonModNetworking {

    private DragonModNetworking() {
    }

    public static void registerServerPackets() {

        PayloadTypeRegistry.playC2S().register(
                DragonRiderInputPayload.ID,
                DragonRiderInputPayload.CODEC
        );

        ServerPlayNetworking.registerGlobalReceiver(
                DragonRiderInputPayload.ID,
                (payload, context) -> {

                    ServerPlayerEntity player = context.player();

                    context.server().execute(() -> {

                        if (player.getVehicle() instanceof DragonEntity dragon
                                && dragon.getControllingPassenger() == player) {

                            dragon.setRiderInput(
                                    payload.jumpPressed(),
                                    payload.sprintHeld()
                            );
                        }
                    });
                });
    }
}
