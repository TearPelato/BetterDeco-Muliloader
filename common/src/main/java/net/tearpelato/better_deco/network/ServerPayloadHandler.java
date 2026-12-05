package net.tearpelato.better_deco.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.tearpelato.better_deco.network.message.CraftRecipePayload;
import net.tearpelato.better_deco.network.message.SelectRecipePayload;
import net.tearpelato.better_deco.recipe.WorkbenchRecipe;
import net.tearpelato.better_deco.screen.custom.WorkbenchMenu;

import java.util.List;

public class ServerPayloadHandler {
    public static void handleCraftRecipe(CraftRecipePayload payload, ServerPlayer serverPlayer) {
        if (serverPlayer.containerMenu instanceof WorkbenchMenu menu && menu.containerId == payload.containerId()) {
            List<RecipeHolder<WorkbenchRecipe>> recipes = menu.recipes;
            menu.craft(recipes.get(payload.recipeIndex()));
        }
    }

    public static void handleSelectRecipe(SelectRecipePayload payload, ServerPlayer serverPlayer) {
        if (serverPlayer.containerMenu instanceof WorkbenchMenu menu &&
                menu.containerId == payload.containerId()) {
            menu.selectRecipe(payload.recipeIndex());
        }
    }

}