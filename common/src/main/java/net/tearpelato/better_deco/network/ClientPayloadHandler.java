package net.tearpelato.better_deco.network;

import net.minecraft.client.Minecraft;
import net.tearpelato.better_deco.network.message.SyncCraftableRecipesPayload;
import net.tearpelato.better_deco.network.message.SyncWorkbenchRecipesPayload;
import net.tearpelato.better_deco.screen.custom.WorkbenchMenu;
import net.tearpelato.better_deco.screen.custom.WorkbenchScreen;
import net.tearpelato.better_deco.util.ClientRecipes;

public class ClientPayloadHandler {

    public static void handleSyncCraftableRecipes(SyncCraftableRecipesPayload payload) {
        Minecraft mc = Minecraft.getInstance();
        mc.execute(() -> {
            if (mc.player != null
                    && mc.player.containerMenu instanceof WorkbenchMenu menu
                    && menu.containerId == payload.containerId()) {
                menu.setCraftableRecipes(payload.craftable());
                if (mc.gui.screen() instanceof WorkbenchScreen screen) {
                    screen.updateRecipeButtons();
                }
            } else {
                WorkbenchMenu.setCraftingPayload(payload);
            }
        });
    }

    public static void handleSyncWorkbenchRecipes(SyncWorkbenchRecipesPayload payload) {
        Minecraft mc = Minecraft.getInstance();
        mc.execute(() -> {
            if (mc.player == null) return;

            ClientRecipes.get().ifPresent(cr -> cr.accept(payload.recipes()));

            if (mc.player.containerMenu instanceof WorkbenchMenu menu
                    && menu.containerId == payload.containerId()) {
                menu.setClientRecipes(payload.results(), payload.recipes());
                if (mc.gui.screen() instanceof WorkbenchScreen screen) {
                    screen.updateRecipeButtons();
                }
            } else {
                WorkbenchMenu.setRecipesPayload(payload);
            }
        });
    }
}