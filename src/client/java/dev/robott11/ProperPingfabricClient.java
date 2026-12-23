package dev.robott11;

import dev.robott11.networking.payload.PingS2CPayload;
import dev.robott11.networking.payload.PongC2SPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class ProperPingfabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(PingS2CPayload.TYPE, (payload, context) -> {
			PingOverlay.getInstance().averageLatency = payload.averageLatency();
			context.responseSender().sendPacket(new PongC2SPayload(payload.originalTime()));
		});
	}
}
