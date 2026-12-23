package dev.robott11.networking.payload;

import dev.robott11.ProperPingfabric;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record PongC2SPayload(long originalTime) implements CustomPacketPayload {
    public static final ResourceLocation PONG_PAYLOAD_ID = ResourceLocation.fromNamespaceAndPath(ProperPingfabric.MOD_ID, "pong");
    public static final CustomPacketPayload.Type<PongC2SPayload> ID = new CustomPacketPayload.Type<>(PongC2SPayload.PONG_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, PongC2SPayload> CODEC = StreamCodec.ofMember(
            (value, buf) -> buf.writeLong(value.originalTime()),
            buf -> new PongC2SPayload(buf.readLong())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return PongC2SPayload.ID;
    }
}
