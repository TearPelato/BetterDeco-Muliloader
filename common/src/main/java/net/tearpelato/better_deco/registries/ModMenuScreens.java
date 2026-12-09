package net.tearpelato.better_deco.registries;

import net.minecraft.client.gui.screens.MenuScreens;
import net.tearpelato.better_deco.screen.custom.*;
import net.tearpelato.craftcorelib.api.registry.ClientObjectRegistries;

public class ModMenuScreens {

    public static final ClientObjectRegistries<MenuScreens.ScreenConstructor<FreezerMenu, FreezerScreen>> FREEZER_SCREEN =
            ClientObjectRegistries.registerMenuScreen(ModMenuTypes.FREEZER_MENU,FreezerScreen::new);

    public static final ClientObjectRegistries<MenuScreens.ScreenConstructor<MicrowaveMenu, MicrowaveScreen>> MICROWAVE_SCREEN =
            ClientObjectRegistries.registerMenuScreen(ModMenuTypes.MICROWAVE_MENU,MicrowaveScreen::new);

    public static final ClientObjectRegistries<MenuScreens.ScreenConstructor<OvenMenu, OvenScreen>> OVEN_SCREEN =
            ClientObjectRegistries.registerMenuScreen(ModMenuTypes.OVEN_MENU,OvenScreen::new);

    public static final ClientObjectRegistries<MenuScreens.ScreenConstructor<ShelfMenu, ShelfScreen>> SHELF_SCREEN =
            ClientObjectRegistries.registerMenuScreen(ModMenuTypes.SHELF_MENU,ShelfScreen::new);

    public static final ClientObjectRegistries<MenuScreens.ScreenConstructor<TecqueMenu, TecqueScreen>> TECQUE_SCREEN =
            ClientObjectRegistries.registerMenuScreen(ModMenuTypes.TECQUE_MENU,TecqueScreen::new);

    public static final ClientObjectRegistries<MenuScreens.ScreenConstructor<WorkbenchMenu, WorkbenchScreen>> WORKBENCH_SCREEN =
            ClientObjectRegistries.registerMenuScreen(ModMenuTypes.FURNI_WORKBENCH,WorkbenchScreen::new);


    public static void init() {}
}
