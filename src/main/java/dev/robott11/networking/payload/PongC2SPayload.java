package dev.robott11.networking.payload;

import dev.robott11.ProperPingfabric;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record PongC2SPayload(long originalTime) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<PongC2SPayload> TYPE = new CustomPacketPayload.Type<>(new ResourceLocation(ProperPingfabric.MOD_ID, "pong"));
    public static final StreamCodec<RegistryFriendlyByteBuf, PongC2SPayload> CODEC = StreamCodec.ofMember(
            (value, buf) -> buf.writeLong(value.originalTime()),
            buf -> new PongC2SPayload(buf.readLong())
    );

    @Override
    public CustomPacketPayload.Type<PongC2SPayload> type() {
        return TYPE;
    }
}
