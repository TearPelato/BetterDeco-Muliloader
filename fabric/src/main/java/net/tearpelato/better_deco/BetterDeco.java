package net.tearpelato.better_deco;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;
import net.tearpelato.better_deco.compat.EveryCompImpl;
import net.tearpelato.better_deco.network.FabricNetworkHandler;

public class BetterDeco implements ModInitializer {

    @Override
    public void onInitialize() {
        net.tearpelato.better_deco.registries.ModBlocks.init();
        net.tearpelato.better_deco.registries.ModItems.init();
        net.tearpelato.better_deco.registries.ModCreativeTabs.init();

        ModBlockEntities.init();
        net.tearpelato.better_deco.registries.ModEntities.init();
        net.tearpelato.better_deco.registries.ModMenuTypes.init();
        net.tearpelato.better_deco.registries.ModSounds.init();
        net.tearpelato.better_deco.registries.ModRecipes.init();
        ModConfigs.init();

        ObjectRegistries.createAll(Constants.MOD_ID);
        
        FabricNetworkHandler.registerPayloads();
        FabricNetworkHandler.registerServer();

        if(FabricLoader.getInstance().isModLoaded("everycomp")) {
            EveryCompImpl.init();
        }

    }

}
