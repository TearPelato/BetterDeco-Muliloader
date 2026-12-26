package net.tearpelato.better_deco;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.tearpelato.better_deco.compat.EveryCompatImpl;
import net.tearpelato.better_deco.registries.*;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;
import net.tearpelato.craftcorelib.network.FabricNetwork;

public class BetterDeco implements ModInitializer {

    @Override
    public void onInitialize() {
        FabricNetwork.init();
        ModNetworking.init();

        ModBlocks.init();
        ModItems.init();
        ModCreativeTabs.init();

        ModBlockEntities.init();
        ModEntities.init();
        ModMenuTypes.init();
        ModSounds.init();
        ModRecipes.init();
        ModConfigs.init();
        ModTriggers.init();

        ObjectRegistries.createAll(Constants.MOD_ID);

        if (FabricLoader.getInstance().isModLoaded("everycomp")) {
           EveryCompatImpl.init();
        }
    }

}
