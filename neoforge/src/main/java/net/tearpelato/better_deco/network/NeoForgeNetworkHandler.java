package net.tearpelato.better_deco.network;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.network.message.SyncCraftableRecipesPayload;

public class NeoForgeNetworkHandler {

    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(Constants.MOD_ID);

        registrar.playToClient(
                net.tearpelato.better_deco.network.message.SyncCraftableRecipesPayload.TYPE,
                SyncCraftableRecipesPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(
                        () -> ClientPayloadHandler.handleSyncCraftableRecipes(payload)));

        registrar.playToClient(
                net.tearpelato.better_deco.network.message.SyncWorkbenchRecipesPayload.TYPE,
                net.tearpelato.better_deco.network.message.SyncWorkbenchRecipesPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(
                        () -> ClientPayloadHandler.handleSyncWorkbenchRecipes(payload)));


        registrar.playToServer(
                net.tearpelato.better_deco.network.message.CraftRecipePayload.TYPE,
                net.tearpelato.better_deco.network.message.CraftRecipePayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(
                        () -> ServerPayloadHandler.handleCraftRecipe(payload, (ServerPlayer) context.player())));

        registrar.playToServer(
                net.tearpelato.better_deco.network.message.SelectRecipePayload.TYPE,
                net.tearpelato.better_deco.network.message.SelectRecipePayload.STREAM_CODEC,
                (payload,context)-> context.enqueueWork(
                        () -> ServerPayloadHandler.handleSelectRecipe(payload, (ServerPlayer) context.player())));
    }
}