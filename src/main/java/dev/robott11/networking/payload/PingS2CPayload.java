package dev.robott11.networking.payload;

import dev.robott11.ProperPingfabric;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record PingS2CPayload(long originalTime, int averageLatency) implements CustomPacketPayload {
    public static final ResourceLocation PING_PAYLOAD_ID = ResourceLocation.fromNamespaceAndPath(ProperPingfabric.MOD_ID, "ping");
    public static final CustomPacketPayload.Type<PingS2CPayload> ID = new CustomPacketPayload.Type<>(PING_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, PingS2CPayload> CODEC = StreamCodec.ofMember(
        (value, buf) -> {
            buf.writeLong(value.originalTime);
            buf.writeInt(value.averageLatency);
        },
        buf -> new PingS2CPayload(buf.readLong(), buf.readInt())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return PingS2CPayload.ID;
    }
}
