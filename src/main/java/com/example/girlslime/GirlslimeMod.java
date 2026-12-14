package com.example.girlslime;

import net.fabricmc.api.ModInitializer;

public final class GirlslimeMod implements ModInitializer {
    public static final String MOD_ID = "girlslime";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
    }
}
