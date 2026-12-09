package net.tearpelato.better_deco;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.tearpelato.better_deco.client.ClientBootstrap;
import net.tearpelato.better_deco.network.NeoForgeNetworkHandler;
import net.tearpelato.better_deco.registries.*;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;

@Mod(Constants.MOD_ID)
public class BetterDeco {
    public BetterDeco(IEventBus eventBus) {
        eventBus.addListener(NeoForgeNetworkHandler::registerPayloads);
        ModBlocks.init();
        ModItems.init();
        ModCreativeTabs.init();

        ModBlockEntities.init();
        ModEntities.init();
        ModMenuTypes.init();
        ModSounds.init();
        ModRecipes.init();
        ModConfigs.init();

        if(FMLEnvironment.getDist().isClient()) {
            ClientBootstrap.registerClientEntries();
        }

        eventBus.addListener(this::register);


    }


    public void register(RegisterEvent event) {
        ObjectRegistries.createAll(Constants.MOD_ID,event.getRegistry());
    }
}
