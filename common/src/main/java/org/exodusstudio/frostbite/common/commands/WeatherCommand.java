package org.exodusstudio.frostbite.common.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.TimeArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.permissions.Permissions;
import org.exodusstudio.frostbite.common.network.WeatherPayload;
import org.exodusstudio.frostbite.common.util.helpers.DataHelper;
import org.exodusstudio.frostbite.common.weather.WeatherInfo;

public class WeatherCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("fweather")
                        .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
                        .then(
                                Commands.literal("snow")
                                        .executes(context -> setSnow(context.getSource(), -1))
                                        .then(
                                                Commands.argument("duration", TimeArgument.time(1))
                                                        .executes(context -> setSnow(context.getSource(), IntegerArgumentType.getInteger(context, "duration")))
                                        )
                        )
                        .then(
                                Commands.literal("blizzard")
                                        .executes(context -> setBlizzard(context.getSource(), -1))
                                        .then(
                                                Commands.argument("duration", TimeArgument.time(1))
                                                        .executes(context -> setBlizzard(context.getSource(), IntegerArgumentType.getInteger(context, "duration")))
                                        )
                        )
                        .then(
                                Commands.literal("whiteout")
                                        .executes(context -> setWhiteout(context.getSource(), -1))
                                        .then(
                                                Commands.argument("duration", TimeArgument.time(1))
                                                        .executes(context -> setWhiteout(context.getSource(), IntegerArgumentType.getInteger(context, "duration")))
                                        )
                        )
        );
    }

    private static int setSnow(CommandSourceStack source, int time) {
        WeatherInfo weatherInfo = DataHelper.getWeatherInfo(source.getLevel()).copy();
        weatherInfo.setSnowing(time);
        DataHelper.setWeatherInfo(source.getLevel(), weatherInfo);
        sendWeatherUpdate(source, weatherInfo);
        source.sendSuccess(() -> Component.literal("Set frostbite weather to snow"), true);
        return time;
    }

    private static int setBlizzard(CommandSourceStack source, int time) {
        WeatherInfo weatherInfo = DataHelper.getWeatherInfo(source.getLevel()).copy();
        weatherInfo.setBlizzarding();
        DataHelper.setWeatherInfo(source.getLevel(), weatherInfo);
        sendWeatherUpdate(source, weatherInfo);
        source.sendSuccess(() -> Component.literal("Set frostbite weather to blizzard"), true);
        return time;
    }

    private static int setWhiteout(CommandSourceStack source, int time) {
        WeatherInfo weatherInfo = DataHelper.getWeatherInfo(source.getLevel()).copy();
        weatherInfo.setWhiteouting();
        DataHelper.setWeatherInfo(source.getLevel(), weatherInfo);
        sendWeatherUpdate(source, weatherInfo);
        source.sendSuccess(() -> Component.literal("Set frostbite weather to whiteout"), true);
        return time;
    }

    private static void sendWeatherUpdate(CommandSourceStack source, WeatherInfo weatherInfo) {
        if (source.getLevel() instanceof ServerLevel level) {
            WeatherPayload.send(level, weatherInfo);
        }
    }
}
