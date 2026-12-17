package net.tearpelato.better_deco;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.tearpelato.better_deco.client.ClientBootstrap;
import net.tearpelato.better_deco.network.FabricNetworkHandler;
import net.tearpelato.better_deco.network.ModPackets;
import net.tearpelato.better_deco.network.message.SyncRecipesPayload;
import net.tearpelato.better_deco.network.message.SyncWorkbenchRecipesPayload;
import net.tearpelato.better_deco.recipe.WorkbenchRecipe;
import net.tearpelato.better_deco.registries.*;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;

import java.util.ArrayList;
import java.util.List;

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

        if(FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            ClientBootstrap.registerClientEntries();
        }

        ObjectRegistries.createAll(Constants.MOD_ID);
        
        FabricNetworkHandler.registerPayloads();
        FabricNetworkHandler.registerServer();

        ServerLifecycleEvents.SYNC_DATA_PACK_CONTENTS.register((player,joined)-> {
            List<RecipeHolder<WorkbenchRecipe>> recipes = List.copyOf(player.level().getServer().getRecipeManager().recipes
                    .byType(ModRecipes.WORKBENCH_TYPE.get()));

            List<ItemStack> results = recipes.stream()
                    .map(holder -> holder.value().getResultItem(player.level().registryAccess()))
                    .toList();

            var rm = player.level().getServer().getRecipeManager();
            List<RecipeHolder<?>> all = new ArrayList<>();
            all.addAll(rm.recipes.byType(ModRecipes.OVEN_TYPE.get()));
            all.addAll(rm.recipes.byType(ModRecipes.MICROWAVE_TYPE.get()));
            all.addAll(rm.recipes.byType(ModRecipes.FREEZER_TYPE.get()));
            all.addAll(rm.recipes.byType(ModRecipes.CUTTING_BOARD_TYPE.get()));
            all.addAll(rm.recipes.byType(ModRecipes.TOASTER_TYPE.get()));
            ModPackets.sendToClient(player, new SyncRecipesPayload(all));

            ModPackets.sendToClient(player, new SyncWorkbenchRecipesPayload(recipes.size(),results,recipes));

        });

    }

}
