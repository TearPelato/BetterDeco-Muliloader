package net.tearpelato.better_deco.network;

import net.minecraft.client.Minecraft;
import net.tearpelato.better_deco.network.message.SyncCraftableRecipesPayload;
import net.tearpelato.better_deco.screen.custom.WorkbenchMenu;
import net.tearpelato.better_deco.screen.custom.WorkbenchScreen;

public class ClientPayloadHandler {

    public static void handleSyncCraftableRecipes(SyncCraftableRecipesPayload payload) {
        Minecraft mc = Minecraft.getInstance();
        mc.execute(() -> {
            if (mc.player == null) return;

            if (mc.player.containerMenu instanceof WorkbenchMenu menu
                    && menu.containerId == payload.containerId()) {
                menu.setCraftableRecipes(payload.craftable());

                if (mc.screen instanceof WorkbenchScreen screen) {
                    screen.updateRecipeButtons();
                }
            }
        });
    }
}