package dev.robott11.networking;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import dev.robott11.LatencyInfo;
import dev.robott11.ProperPingfabric;
import dev.robott11.networking.payload.PingS2CPayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.Util;
import java.time.Duration;
import java.util.UUID;

public class PingPongHandler {
    private static final Cache<UUID, LatencyInfo> latencyInfoCache = CacheBuilder.newBuilder().expireAfterWrite(Duration.ofSeconds(35)).build();

    public static void handlePing(final ServerPlayer player) {
        if (player == null) {
            return;
        }

        UUID playerUUID = player.getUUID();
        LatencyInfo latencyInfo = getPlayerLatencyInfo(playerUUID);

        long currentTime = Util.getMillis();
        if (currentTime - latencyInfo.pingTime >= 1000 && !latencyInfo.isPending) {
            latencyInfo.isPending = true;
            latencyInfo.pingTime = currentTime;
            latencyInfo.challenge = currentTime;

            ServerPlayNetworking.send(player, new PingS2CPayload(currentTime, latencyInfo.averageLatency));

            latencyInfoCache.put(playerUUID, latencyInfo);
        }
    }

    public static void handlePong(final ServerPlayer player, long originalTime) {
        int latency = (int) (Util.getMillis() - originalTime);
        UUID playerUUID = player.getUUID();
        LatencyInfo latencyInfo = getPlayerLatencyInfo(playerUUID);

        if (latencyInfo.isPending && latencyInfo.challenge == originalTime) {
            latencyInfo.isPending = false;
            latencyInfo.RTT_QUEUE.add(latency);
            latencyInfo.calculateAverageLatency();
        }
    }

    private static LatencyInfo getPlayerLatencyInfo(UUID playerUUID) {
        LatencyInfo lantencyInfo = latencyInfoCache.getIfPresent(playerUUID);
        return lantencyInfo != null ? lantencyInfo : new LatencyInfo();
    }
}
