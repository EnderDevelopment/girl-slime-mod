package com.example.girlslime;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("girlslime").executes(context -> {
                    context.getSource().sendSuccess(() ->
                            Component.literal("Girl Slime mod is here! Squishy and pink <3"), false);
                    return Command.SINGLE_SUCCESS;
                })));
    }
}
