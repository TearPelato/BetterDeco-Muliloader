package net.tearpelato.better_deco.registries;

import net.minecraft.client.Minecraft;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.tearpelato.better_deco.block.ToiletBlock;
import net.tearpelato.better_deco.network.message.CraftRecipePayload;
import net.tearpelato.better_deco.network.message.SeatKeyPayload;
import net.tearpelato.better_deco.network.message.SelectRecipePayload;
import net.tearpelato.better_deco.network.message.SyncCraftableRecipesPayload;
import net.tearpelato.better_deco.recipe.WorkbenchRecipe;
import net.tearpelato.better_deco.screen.custom.WorkbenchMenu;
import net.tearpelato.better_deco.screen.custom.WorkbenchScreen;
import net.tearpelato.craftcorelib.api.network.NetworkBuilder;

import java.util.List;

public class ModNetworking {
    public static void init() {
        NetworkBuilder.create(CraftRecipePayload.TYPE,CraftRecipePayload.STREAM_CODEC)
                .handleServer((packet,ctx)-> ctx.enqueue(()->{
                    ServerPlayer serverPlayer = ctx.serverPlayer();
                    if(serverPlayer.containerMenu instanceof WorkbenchMenu menu && menu.containerId == packet.containerId()) {
                        List<RecipeHolder<WorkbenchRecipe>> recipes = menu.recipes;
                        menu.craft(recipes.get(packet.recipeIndex()));
                    }
                }))
                .register();
        NetworkBuilder.create(SelectRecipePayload.TYPE,SelectRecipePayload.STREAM_CODEC)
                .handleServer((packet,ctx)-> ctx.enqueue(()->{
                    ServerPlayer serverPlayer = ctx.serverPlayer();
                    if (serverPlayer.containerMenu instanceof WorkbenchMenu menu && menu.containerId == packet.containerId()) {
                        menu.selectRecipe(packet.recipeIndex());
                    }
                }))
                .register();

        NetworkBuilder.create(SyncCraftableRecipesPayload.TYPE,SyncCraftableRecipesPayload.STREAM_CODEC)
                .handleClient((packet,ctx)-> ctx.enqueue(()->{
                    Minecraft mc = Minecraft.getInstance();
                    mc.execute(() -> {
                        if (mc.player == null) return;

                        if (mc.player.containerMenu instanceof WorkbenchMenu menu
                                && menu.containerId == packet.containerId()) {
                            menu.setCraftableRecipes(packet.craftable());

                            if (mc.screen instanceof WorkbenchScreen screen) {
                                screen.updateRecipeButtons();
                            }
                        }
                    });

                }))
                .register();

        NetworkBuilder.create(SeatKeyPayload.TYPE, SeatKeyPayload.CODEC)
                .handleServer((packet,ctx)-> ctx.enqueue(()->{
                    ServerPlayer player = ctx.serverPlayer();
                    Entity seat = player.getVehicle();
                    if (seat != null && player.level().getBlockState(seat.blockPosition()).getBlock() instanceof ToiletBlock) {
                        ModTriggers.SIT_KEY.get().trigger(player);
                    }
                }))
                .register();

    }
}
