package org.exodusstudio.frostbite.common.network;

import dev.architectury.networking.NetworkManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.weather.WeatherInfo;

public record WeatherPayload(WeatherInfo weatherInfo) implements CustomPacketPayload {
    public static final Type<WeatherPayload> TYPE = new Type<>(
            Identifier.fromNamespaceAndPath(Frostbite.MOD_ID, "weather_info"));

    public static final StreamCodec<FriendlyByteBuf, WeatherPayload> STREAM_CODEC = StreamCodec.of(
            (buffer, payload) -> payload.write(buffer),
            WeatherPayload::new
    );

    private WeatherPayload(FriendlyByteBuf buffer) {
        this(WeatherInfo.fromBuffer(buffer));
    }

    private void write(FriendlyByteBuf buffer) {
        WeatherInfo.toBuffer(buffer, weatherInfo);
    }

    public static void send(ServerLevel level, WeatherInfo weatherInfo) {
        NetworkManager.sendToPlayers(level.players(), new WeatherPayload(weatherInfo.copy()));
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
