package org.exodusstudio.frostbite.common.network;

import dev.architectury.networking.NetworkManager;
import org.exodusstudio.frostbite.common.util.helpers.DataHelper;

public class NetworkRegistry {
    public static void init() {
        NetworkManager.registerReceiver(NetworkManager.c2s(), StaffPayload.TYPE, StaffPayload.STREAM_CODEC, ServerPayloadHandler::handleDataOnMain);
        NetworkManager.registerReceiver(NetworkManager.c2s(), ParryPayload.TYPE, ParryPayload.STREAM_CODEC, ServerPayloadHandler::handleParry);
        NetworkManager.registerReceiver(NetworkManager.s2c(), WeatherPayload.TYPE, WeatherPayload.STREAM_CODEC,
                (data, context) -> context.queue(() -> {
                    if (context.getPlayer() != null && context.getPlayer().level().isClientSide()) {
                        DataHelper.setWeatherInfo(context.getPlayer().level(), data.weatherInfo().copy());
                    }
                }));
    }
}
