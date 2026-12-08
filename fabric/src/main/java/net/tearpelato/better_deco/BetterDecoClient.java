package net.tearpelato.better_deco;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.tearpelato.better_deco.block.ToiletBlock;
import net.tearpelato.better_deco.blockentity.renderer.camera.OfficeChairCamera;
import net.tearpelato.better_deco.client.ClientBootstrap;
import net.tearpelato.better_deco.client.model.ModModels;
import net.tearpelato.better_deco.client.model.impl.ClientModelAccess;
import net.tearpelato.better_deco.entity.custom.SeatEntity;
import net.tearpelato.better_deco.network.FabricNetworkHandler;
import net.tearpelato.better_deco.network.ModPackets;
import net.tearpelato.better_deco.registries.ModKeybinds;
import net.tearpelato.better_deco.registries.ModSounds;
import net.tearpelato.better_deco.util.CutoutRenderLayerBlocks;
import net.tearpelato.deco_lib.core.registries.helper.ScreenRegister;
import org.apache.commons.lang3.function.TriFunction;

public class BetterDecoClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientBootstrap.init();
        ClientBootstrap.registerEntityRenderers(EntityRendererRegistry::register);
        ClientBootstrap.registerBlockEntityRenderers(BlockEntityRenderers::register);
        ClientBootstrap.registerScreens(new ScreenRegister() {
            @Override
            public <T extends AbstractContainerMenu, U extends Screen & MenuAccess<T>> void apply(MenuType<T> type, TriFunction<T, Inventory, Component, U> factory) {
                MenuScreens.register(type, factory::apply);
            }
        });

        ModelLoadingPlugin.register(ctx -> {
            for (DyeColor color : DyeColor.values()) {
                ctx.addModels(ModModels.officeChairTop(color));
            }
        });


        ModPackets.init(payload -> ClientPlayNetworking.send(payload));
        FabricNetworkHandler.registerClient();

        KeyBindingHelper.registerKeyBinding(ModKeybinds.KEY_MAPPING_G);
        ClientTickEvents.END_CLIENT_TICK.register(BetterDecoClient::onClientTick);
        ClientLifecycleEvents.CLIENT_STARTED.register(client-> registerCutout());
        ClientModelAccess.init(id -> Minecraft.getInstance().getModelManager().getModel(id));
        WorldRenderEvents.START.register(ctx -> OfficeChairCamera.frame(Minecraft.getInstance()));
    }


    private static void onClientTick(Minecraft mc) {
        LocalPlayer player = mc.player;

        if (player != null && ModKeybinds.KEY_MAPPING_G.consumeClick()) {
            Entity vehicle = player.getVehicle();
            if (vehicle instanceof SeatEntity seat) {
                BlockPos seatPos = seat.blockPosition();
                Level level = player.level();

                if (level.getBlockState(seatPos).getBlock() instanceof ToiletBlock) {
                    player.playSound(ModSounds.FART.get(), 0.5f, 1.0f);
                }
            }
        }
        OfficeChairCamera.tick(mc);
    }

    public static void registerCutout() {
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(), CutoutRenderLayerBlocks.getBlocks());
    }
}
