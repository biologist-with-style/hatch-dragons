package miskus.hatchdragons.network;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record DragonRiderInputPayload(
        boolean jumpPressed,
        boolean sprintHeld
) implements CustomPayload {

    public static final Id<DragonRiderInputPayload> ID =
            new Id<>(Identifier.of(
                    "hatchdragons",
                    "dragon_rider_input"
            ));

    public static final PacketCodec<PacketByteBuf, DragonRiderInputPayload> CODEC =
            PacketCodec.of(
                    DragonRiderInputPayload::write,
                    DragonRiderInputPayload::read
            );

    private static DragonRiderInputPayload read(PacketByteBuf buf) {
        return new DragonRiderInputPayload(
                buf.readBoolean(),
                buf.readBoolean()
        );
    }

    private void write(PacketByteBuf buf) {
        buf.writeBoolean(this.jumpPressed);
        buf.writeBoolean(this.sprintHeld);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
