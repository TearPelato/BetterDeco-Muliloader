package net.tearpelato.better_deco.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.tearpelato.better_deco.network.message.*;
import net.tearpelato.better_deco.util.ClientRecipes;

public class FabricNetworkHandler {

    public static void registerPayloads() {
        PayloadTypeRegistry.clientboundPlay().register(SyncCraftableRecipesPayload.TYPE, SyncCraftableRecipesPayload.STREAM_CODEC);
        PayloadTypeRegistry.clientboundPlay().register(SyncWorkbenchRecipesPayload.TYPE, SyncWorkbenchRecipesPayload.STREAM_CODEC);
        PayloadTypeRegistry.clientboundPlay().register(SyncRecipesPayload.TYPE, SyncRecipesPayload.STREAM_CODEC);

        PayloadTypeRegistry.serverboundPlay().register(CraftRecipePayload.TYPE, CraftRecipePayload.STREAM_CODEC);
        PayloadTypeRegistry.serverboundPlay().register(SelectRecipePayload.TYPE, SelectRecipePayload.STREAM_CODEC);
    }

    public static void registerClient() {
        ClientPlayNetworking.registerGlobalReceiver(
                SyncCraftableRecipesPayload.TYPE,
                (payload, context) -> context.client().execute(
                        () -> ClientPayloadHandler.handleSyncCraftableRecipes(payload)));

        ClientPlayNetworking.registerGlobalReceiver(
                SyncWorkbenchRecipesPayload.TYPE,
                (payload, context) -> context.client().execute(
                        () -> ClientPayloadHandler.handleSyncWorkbenchRecipes(payload)));
        ClientPlayNetworking.registerGlobalReceiver(
                SyncRecipesPayload.TYPE,
                (payload,context)-> context.client().execute(
                        ()-> ClientRecipes.get().ifPresent(cr-> cr.acceptRecipes(payload.recipes()))));

    }

    public static void registerServer() {
        ServerPlayNetworking.registerGlobalReceiver(
                CraftRecipePayload.TYPE,
                (payload, context) -> context.server().execute(
                        () -> ServerPayloadHandler.handleCraftRecipe(payload, context.player())));

        ServerPlayNetworking.registerGlobalReceiver(
                SelectRecipePayload.TYPE,
                (payload, context) -> context.server().execute(
                        () -> ServerPayloadHandler.handleSelectRecipe(payload, context.player())));
    }
}