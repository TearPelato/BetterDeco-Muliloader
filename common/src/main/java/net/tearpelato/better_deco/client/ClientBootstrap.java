package net.tearpelato.better_deco.client;

import net.tearpelato.better_deco.creative_tabs.BundledTabSelector;
import net.tearpelato.better_deco.registries.ModBlockEntityRenderer;
import net.tearpelato.better_deco.registries.ModEntityRenderer;
import net.tearpelato.better_deco.registries.ModMenuScreens;

public class ClientBootstrap {

    public static void init() {
        BundledTabSelector.bootstrap();

    }

    public static void registerClientEntries() {
        ModBlockEntityRenderer.init();
        ModMenuScreens.init();
        ModEntityRenderer.init();
    }
}
