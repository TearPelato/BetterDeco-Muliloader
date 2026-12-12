package net.tearpelato.better_deco;

import net.mehvahdjukaar.every_compat.api.EveryCompatAPI;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.tearpelato.better_deco.compat.everycomp.CommonEveryCompatModule;
import net.tearpelato.better_deco.registries.*;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;
import net.tearpelato.craftcorelib.network.NeoForgeNetwork;

@Mod(Constants.MOD_ID)
public class BetterDeco {
    public BetterDeco(IEventBus eventBus) {
        NeoForgeNetwork.init(eventBus);
        ModNetworking.init();

        ModKeybinds.init();
        ModBlocks.init();
        ModItems.init();
        ModCreativeTabs.init();

        ModBlockEntities.init();
        ModEntities.init();
        ModMenuTypes.init();
        ModSounds.init();
        ModRecipes.init();
        ModConfigs.init();

        eventBus.addListener(this::register);

        if(ModList.get().isLoaded("everycomp")) {
            EveryCompatAPI.registerModule(new CommonEveryCompatModule());
        }

    }


    public void register(RegisterEvent event) {
        ObjectRegistries.createAll(Constants.MOD_ID,event.getRegistry());
    }
}
