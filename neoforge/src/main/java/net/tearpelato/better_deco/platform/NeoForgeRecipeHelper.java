package net.tearpelato.better_deco.platform;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.tearpelato.better_deco.platform.services.IRecipeHelper;
import net.tearpelato.better_deco.recipe.WorkbenchRecipe;
import net.tearpelato.better_deco.registries.ModRecipes;
import net.tearpelato.better_deco.util.ClientRecipes;

import java.util.Collection;
import java.util.Collections;

public class NeoForgeRecipeHelper implements IRecipeHelper {
    @Override
    public Collection<RecipeHolder<WorkbenchRecipe>> getWorkbenchRecipes(ServerLevel level) {
        return level.getServer().getRecipeManager().recipeMap().byType(ModRecipes.WORKBENCH_TYPE.get());
    }

    @Override
    public Collection<RecipeHolder<WorkbenchRecipe>> getClientWorkbenchRecipes() {
         return ClientRecipes.get()
                .map(ClientRecipes::workbenchRecipes)
                .orElse(Collections.emptyList());
    }
}
