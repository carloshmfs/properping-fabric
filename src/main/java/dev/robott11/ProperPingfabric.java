package dev.robott11;

import dev.robott11.networking.PingPongHandler;
import dev.robott11.networking.payload.PingS2CPayload;
import dev.robott11.networking.payload.PongC2SPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProperPingfabric implements ModInitializer {
	public static final String MOD_ID = "properping-fabric";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		PayloadTypeRegistry.playS2C().register(PingS2CPayload.TYPE, PingS2CPayload.CODEC);
		PayloadTypeRegistry.playC2S().register(PongC2SPayload.TYPE, PongC2SPayload.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(PongC2SPayload.TYPE, (payload, context) ->
			PingPongHandler.handlePong(context.player(), payload.originalTime())
		);
	}
}
