package net.tearpelato.better_deco.compat;

import net.mehvahdjukaar.every_compat.api.ECPlugin;
import net.mehvahdjukaar.every_compat.api.EveryCompatPlugin;
import net.mehvahdjukaar.every_compat.api.PluginEvent;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.compat.everycomp.CommonEveryCompatModule;

@ECPlugin
public class NeoForgeEveryCompatPlugin implements EveryCompatPlugin {
    @Override
    public void register(PluginEvent event) {
        event.addModule(Constants.MOD_ID,()-> CommonEveryCompatModule.class);

    }
}
