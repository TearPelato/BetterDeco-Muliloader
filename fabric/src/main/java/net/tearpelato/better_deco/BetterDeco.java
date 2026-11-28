package net.tearpelato.better_deco;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.tearpelato.better_deco.compat.EveryCompImpl;
import net.tearpelato.better_deco.network.FabricNetworkHandler;
import net.tearpelato.better_deco.registries.*;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;

public class BetterDeco implements ModInitializer {

    @Override
    public void onInitialize() {
        ModBlocks.init();
        ModItems.init();
        ModCreativeTabs.init();

        ModBlockEntities.init();
        ModEntities.init();
        ModMenuTypes.init();
        ModSounds.init();
        ModRecipes.init();
        ModConfigs.init();

        ObjectRegistries.createAll(Constants.MOD_ID);
        
        FabricNetworkHandler.registerPayloads();
        FabricNetworkHandler.registerServer();

        if(FabricLoader.getInstance().isModLoaded("everycomp")) {
            EveryCompImpl.init();
        }

    }

}
