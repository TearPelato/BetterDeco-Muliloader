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
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.tearpelato.better_deco.block.ToiletBlock;
import net.tearpelato.better_deco.blockentity.renderer.*;
import net.tearpelato.better_deco.blockentity.renderer.camera.OfficeChairCamera;
import net.tearpelato.better_deco.client.ClientBootstrap;
import net.tearpelato.better_deco.client.model.ModModels;
import net.tearpelato.better_deco.client.model.impl.ClientModelAccess;
import net.tearpelato.better_deco.entity.client.SeatRender;
import net.tearpelato.better_deco.entity.custom.SeatEntity;
import net.tearpelato.better_deco.network.message.SeatKeyPayload;
import net.tearpelato.better_deco.registries.*;
import net.tearpelato.better_deco.screen.custom.*;
import net.tearpelato.better_deco.util.CutoutRenderLayerBlocks;

public class BetterDecoClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientBootstrap.init();
        EntityRendererRegistry.register(ModEntities.SEAT_ENTITY.get(), SeatRender::new);
        registerBlockEntityRenderer();
        registerScreens();

        ModelLoadingPlugin.register(ctx -> {
            for (DyeColor color : DyeColor.values()) {
                ctx.addModels(ModModels.officeChairTop(color));
            }
        });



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
                    ClientPlayNetworking.send(SeatKeyPayload.INSTANCE);
                }
            }
        }
        OfficeChairCamera.tick(mc);
    }

    public static void registerCutout() {
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(), CutoutRenderLayerBlocks.getBlocks());
    }

    public static void registerBlockEntityRenderer() {
        BlockEntityRenderers.register(ModBlockEntities.GLASS_TECQUE.get(), TecqueBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.KITCHEN_SINK.get(), KitchenSinkBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.SHELF_BE.get(), ShelfBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.DIGITAL_CLOCK.get(), DigitalClockBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.MICROWAVE.get(), MicrowaveBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.CUTTING_BOARD.get(), CuttingBoardBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.JAR.get(), JarBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.BASIN.get(), BasinBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.TOILET.get(), ToiletBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.BATH.get(), BathBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.TOASTER.get(), ToasterBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.OFFICE_CHAIR.get(), OfficeChairBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.WOODEN_CLOCK.get(), WoodenClockBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.PAN.get(), PanBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.CALENDAR.get(), CalendarBlockEntityRenderer::new);

    }

   public static void registerScreens() {
       MenuScreens.register(ModMenuTypes.TECQUE_MENU.get(), TecqueScreen::new);
       MenuScreens.register(ModMenuTypes.FURNI_WORKBENCH.get(), WorkbenchScreen::new);
       MenuScreens.register(ModMenuTypes.SHELF_MENU.get(), ShelfScreen::new);
       MenuScreens.register(ModMenuTypes.MICROWAVE_MENU.get(), MicrowaveScreen::new);
       MenuScreens.register(ModMenuTypes.OVEN_MENU.get(), OvenScreen::new);
       MenuScreens.register(ModMenuTypes.FREEZER_MENU.get(), FreezerScreen::new);
       MenuScreens.register(ModMenuTypes.TRASH_CAN_MENU.get(), TrashCanScreen::new);
   }

}
