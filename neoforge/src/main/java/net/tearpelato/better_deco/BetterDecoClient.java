package net.tearpelato.better_deco;

import net.liukrast.blocknet.api.client.BlockNetIcon;
import net.liukrast.blocknet.api.client.BlockNetIcons;
import net.liukrast.blocknet.api.client.RegisterBlockNetVisualsEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.tearpelato.better_deco.registries.ModCategories;
import net.tearpelato.deco_lib.core.registries.helper.ScreenRegister;
import net.tearpelato.better_deco.block.ToiletBlock;
import net.tearpelato.better_deco.client.ClientBootstrap;
import net.tearpelato.better_deco.compat.jei.category.SyncedRecipes;
import net.tearpelato.better_deco.entity.custom.SeatEntity;
import net.tearpelato.better_deco.network.ModPackets;
import net.tearpelato.better_deco.registries.ModKeybinds;
import net.tearpelato.better_deco.registries.ModRecipes;
import net.tearpelato.better_deco.registries.ModSounds;
import org.apache.commons.lang3.function.TriFunction;

@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public class BetterDecoClient {


    @SubscribeEvent
    private static void onClientSetupEvent(FMLClientSetupEvent event) {
        event.enqueueWork(ClientBootstrap::init);
        ModPackets.init(payload -> ClientPacketDistributor.sendToServer(payload));
    }



    /**@author MrCrayfish */
    @SubscribeEvent
    private static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        ClientBootstrap.registerEntityRenderers(event::registerEntityRenderer);
        ClientBootstrap.registerBlockEntityRenderers(event::registerBlockEntityRenderer);
    }


    @SubscribeEvent
    private static void onRegisterMenuScreens(RegisterMenuScreensEvent event)
    {
        ClientBootstrap.registerScreens(new ScreenRegister() {
            @Override
            public <T extends AbstractContainerMenu, U extends Screen & MenuAccess<T>> void apply(MenuType<T> type, TriFunction<T, Inventory, Component, U> factory) {
                event.register(type, factory::apply);
            }
        });
    }


    @SubscribeEvent
    public static void registerKeybinding(RegisterKeyMappingsEvent event){
        event.register(ModKeybinds.PRESS_G.get());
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
                }
            }
        }
    }

    @SubscribeEvent
    public static void onRecipesSynced(RecipesReceivedEvent event)
    {
        if(ModList.get().isLoaded("jei"))
        {
            SyncedRecipes.setMap(event.getRecipeMap());
        }
    }

    @SubscribeEvent
    public static void onClientLogout(ClientPlayerNetworkEvent.LoggingOut event)
    {
        SyncedRecipes.reset();
    }

    @SubscribeEvent
    public static void onDatapackSync(OnDatapackSyncEvent event)
    {
        if(ModList.get().isLoaded("jei"))
        {
            event.sendRecipes(
                    ModRecipes.OVEN_TYPE.get(),
                    ModRecipes.MICROWAVE_TYPE.get(),
                    ModRecipes.WORKBENCH_TYPE.get(),
                    ModRecipes.TOASTER_TYPE.get(),
                    ModRecipes.CUTTING_BOARD_TYPE.get(),
                    ModRecipes.FREEZER_TYPE.get()
            );
        }
    }

    @SubscribeEvent
    public static void registerBlockNetVisuals(RegisterBlockNetVisualsEvent event) {
        event.registerIcon(ModCategories.BEHAVIOUR, BlockNetIcons.WRENCH);
        event.registerIcon(ModCategories.VISUALS, BlockNetIcons.EYE);
    }
}
