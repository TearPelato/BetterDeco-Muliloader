package net.tearpelato.better_deco.util;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.recipe.WorkbenchRecipe;

import java.util.*;

/**
 * Author: MrCrayfish
 * Edited by Me to fit this mod
 */
public class ClientRecipes {

    public static volatile Runnable onUpdate = ()-> {};

    private List<ItemStack> workbenchResults = List.of();
    private List<RecipeHolder<WorkbenchRecipe>> workbenchRecipes = List.of();
    private Map<RecipeType<?>, List<RecipeHolder<?>>> recipes = Map.of();

    public void accept(List<RecipeHolder<WorkbenchRecipe>> recipes) {
        Constants.LOGGER.info("ClientRecipes.accept size={}", recipes.size());
        this.workbenchRecipes = ImmutableList.copyOf(recipes);
        onUpdate.run();
    }

    public void acceptRecipes(List<RecipeHolder<?>> recipes) {
        Map<RecipeType<?>, List<RecipeHolder<?>>> m = new HashMap<>();
        for (RecipeHolder<?> h : recipes) {
            m.computeIfAbsent(h.value().getType(), k -> new ArrayList<>()).add(h);
        }
        this.recipes = m;
        onUpdate.run();
    }

    public List<ItemStack> workbenchResults() {
        return this.workbenchResults;
    }

    public List<RecipeHolder<WorkbenchRecipe>> workbenchRecipes() {
        return this.workbenchRecipes;
    }

    public interface Access {
        ClientRecipes clientRecipes();
    }

    @SuppressWarnings("unchecked")
    public <T extends Recipe<?>> List<RecipeHolder<T>> getByType(RecipeType<T> type) {
        return (List<RecipeHolder<T>>) (List<?>) this.recipes.getOrDefault(type, List.of());
    }

    public static Optional<ClientRecipes> get() {
        return Optional.ofNullable(Minecraft.getInstance().getConnection())
                .map(listener -> ((Access) listener).clientRecipes());
    }
}