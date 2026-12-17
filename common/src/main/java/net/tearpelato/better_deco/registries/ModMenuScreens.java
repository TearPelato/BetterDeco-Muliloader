package net.tearpelato.better_deco.registries;

import net.tearpelato.better_deco.screen.custom.*;
import net.tearpelato.craftcorelib.api.registry.ClientObjectRegistries;

public class ModMenuScreens {

    static {
        ClientObjectRegistries.registerMenuScreen(ModMenuTypes.FREEZER_MENU, FreezerScreen::new);
        ClientObjectRegistries.registerMenuScreen(ModMenuTypes.MICROWAVE_MENU, MicrowaveScreen::new);
        ClientObjectRegistries.registerMenuScreen(ModMenuTypes.OVEN_MENU, OvenScreen::new);
        ClientObjectRegistries.registerMenuScreen(ModMenuTypes.SHELF_MENU, ShelfScreen::new);
        ClientObjectRegistries.registerMenuScreen(ModMenuTypes.TECQUE_MENU, TecqueScreen::new);
        ClientObjectRegistries.registerMenuScreen(ModMenuTypes.FURNI_WORKBENCH, WorkbenchScreen::new);
    }

    public static void init() {}
}
