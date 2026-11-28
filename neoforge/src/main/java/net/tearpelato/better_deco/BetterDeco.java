package net.tearpelato.better_deco;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;
import net.tearpelato.better_deco.compat.everycomp.CommonEveryCompatModule;
import net.tearpelato.better_deco.network.NeoForgeNetworkHandler;

@Mod(Constants.MOD_ID)
public class BetterDeco {
    public BetterDeco(IEventBus eventBus) {
        eventBus.addListener(NeoForgeNetworkHandler::registerPayloads);
        net.tearpelato.better_deco.registries.ModBlocks.init();
        net.tearpelato.better_deco.registries.ModItems.init();
        net.tearpelato.better_deco.registries.ModCreativeTabs.init();

        ModBlockEntities.init();
        net.tearpelato.better_deco.registries.ModEntities.init();
        net.tearpelato.better_deco.registries.ModMenuTypes.init();
        net.tearpelato.better_deco.registries.ModSounds.init();
        net.tearpelato.better_deco.registries.ModRecipes.init();
        ModConfigs.init();

        eventBus.addListener(this::register);

        if(ModList.get().isLoaded("everycomp")) {
            CommonEveryCompatModule commonEveryCompatModule = new CommonEveryCompatModule();
        }

    }


    public void register(RegisterEvent event) {
        ObjectRegistries.createAll(Constants.MOD_ID,event.getRegistry());
    }
}
