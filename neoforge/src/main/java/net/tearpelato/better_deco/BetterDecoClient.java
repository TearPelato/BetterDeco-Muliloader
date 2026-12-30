package net.tearpelato.better_deco;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.tearpelato.better_deco.block.ToiletBlock;
import net.tearpelato.better_deco.blockentity.renderer.*;
import net.tearpelato.better_deco.blockentity.renderer.camera.OfficeChairCamera;
import net.tearpelato.better_deco.client.ClientBootstrap;
import net.tearpelato.better_deco.client.model.ModModels;
import net.tearpelato.better_deco.client.model.impl.ClientModelAccess;
import net.tearpelato.better_deco.compat.everycomp.CommonEveryCompatModule;
import net.tearpelato.better_deco.entity.client.SeatRender;
import net.tearpelato.better_deco.entity.custom.SeatEntity;
import net.tearpelato.better_deco.network.message.SeatKeyPayload;
import net.tearpelato.better_deco.registries.*;
import net.tearpelato.better_deco.screen.custom.*;

@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public class BetterDecoClient {


    @SubscribeEvent
    private static void onClientSetupEvent(FMLClientSetupEvent event) {
        event.enqueueWork(ClientBootstrap::init);
        ClientModelAccess.init(id-> Minecraft.getInstance().getModelManager()
                .getModel(ModelResourceLocation.standalone(id)));
    }


    @SubscribeEvent
    public static void registerModels(ModelEvent.RegisterAdditional event) {
        for (DyeColor color : DyeColor.values()){
            event.register(ModelResourceLocation.standalone(ModModels.officeChairTop(color)));
        }

    }

    /**@author MrCrayfish */
    @SubscribeEvent
    private static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerEntityRenderer(ModEntities.SEAT_ENTITY.get(), SeatRender::new);
        registerBlockEntityRenderer(event);
    }


    @SubscribeEvent
    private static void onRegisterMenuScreens(RegisterMenuScreensEvent event)
    {
        registerScreens(event);
    }

    @SubscribeEvent
    private static void register(RegisterEvent event){
        if(ModList.get().isLoaded("everycomp")) {
            event.register(BuiltInRegistries.CREATIVE_MODE_TAB.key(), helper-> CommonEveryCompatModule.EveryCompatCreativeTabRegister.register());
        }
    }

    @SubscribeEvent
    public static void registerKeybinding(RegisterKeyMappingsEvent event){
        event.register(ModKeybinds.KEY_MAPPING_G);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;

        if (player != null && ModKeybinds.KEY_MAPPING_G.consumeClick()) {
            Entity vehicle = player.getVehicle();
            if (vehicle instanceof SeatEntity seat) {
                BlockPos seatPos = seat.blockPosition();
                Level level = player.level();

                if (level.getBlockState(seatPos).getBlock() instanceof ToiletBlock) {
                    player.playSound(ModSounds.FART.get(), 0.5f, 1.0f);
                    PacketDistributor.sendToServer(SeatKeyPayload.INSTANCE);
                }

            }
        }
        OfficeChairCamera.tick(mc);
    }

    @SubscribeEvent
    public static void onFrame(RenderFrameEvent.Pre event) {
        OfficeChairCamera.frame(Minecraft.getInstance());
    }



    public static void registerBlockEntityRenderer(EntityRenderersEvent.RegisterRenderers event){
        event.registerBlockEntityRenderer(ModBlockEntities.GLASS_TECQUE.get(), TecqueBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.KITCHEN_SINK.get(), KitchenSinkBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.SHELF_BE.get(), ShelfBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.DIGITAL_CLOCK.get(), DigitalClockBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MICROWAVE.get(), MicrowaveBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.CUTTING_BOARD.get(), CuttingBoardBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.JAR.get(), JarBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.BASIN.get(), BasinBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.TOILET.get(), ToiletBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.BATH.get(), BathBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.TOASTER.get(), ToasterBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.OFFICE_CHAIR.get(), OfficeChairBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.WOODEN_CLOCK.get(), WoodenClockBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.PAN.get(), PanBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.CALENDAR.get(), CalendarBlockEntityRenderer::new);
    }
    
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.TECQUE_MENU.get(), TecqueScreen::new);
        event.register(ModMenuTypes.FURNI_WORKBENCH.get(), WorkbenchScreen::new);
        event.register(ModMenuTypes.SHELF_MENU.get(), ShelfScreen::new);
        event.register(ModMenuTypes.MICROWAVE_MENU.get(), MicrowaveScreen::new);
        event.register(ModMenuTypes.OVEN_MENU.get(), OvenScreen::new);
        event.register(ModMenuTypes.FREEZER_MENU.get(), FreezerScreen::new);
        event.register(ModMenuTypes.TRASH_CAN_MENU.get(), TrashCanScreen::new);
        
        
        
    }


}
