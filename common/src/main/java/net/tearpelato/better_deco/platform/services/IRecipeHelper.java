package net.tearpelato.better_deco.platform.services;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.tearpelato.better_deco.recipe.WorkbenchRecipe;

import java.util.Collection;

public interface IRecipeHelper {
    Collection<RecipeHolder<WorkbenchRecipe>> getWorkbenchRecipes(ServerLevel level);

    Collection<RecipeHolder<WorkbenchRecipe>> getClientWorkbenchRecipes();
}
