package net.tearpelato.better_deco.compat;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.mehvahdjukaar.every_compat.api.EveryCompatPlugin;
import net.mehvahdjukaar.every_compat.api.PluginEvent;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.compat.everycomp.CommonEveryCompatModule;

public class EveryCompImpl implements EveryCompatPlugin {
    @Override
    public void register(PluginEvent event) {
        event.addModule(Constants.MOD_ID,()-> CommonEveryCompatModule.class);
    }

    public static void init() {
        CommonEveryCompatModule.EveryCompatCreativeTabRegister.register();
        CreativeModeTabEvents.MODIFY_OUTPUT_ALL.register((helper,event)-> {
            CommonEveryCompatModule.EveryCompatCreativeTabRegister.register();
        });
    }
}
