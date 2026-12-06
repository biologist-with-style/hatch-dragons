package miskus.hatchdragons.network;

import miskus.hatchdragons.entity.custom.DragonEntity;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;

public final class DragonRiderInputClient {

    private static boolean previousJumpHeld = false;

    private DragonRiderInputClient() {
    }

    public static void register() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (client.player == null) {
                return;
            }

            if (!(client.player.getVehicle() instanceof DragonEntity)) {
                previousJumpHeld = false;
                return;
            }

            boolean jumpHeld =
                    client.options.jumpKey.isPressed();

            boolean jumpPressed =
                    jumpHeld && !previousJumpHeld;

            previousJumpHeld = jumpHeld;

            boolean sprintHeld =
                    client.options.sprintKey.isPressed();

            ClientPlayNetworking.send(
                    new DragonRiderInputPayload(
                            jumpPressed,
                            sprintHeld
                    )
            );
        });
    }
}