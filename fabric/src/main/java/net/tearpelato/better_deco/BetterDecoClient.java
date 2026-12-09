package net.tearpelato.better_deco;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.tearpelato.better_deco.block.ToiletBlock;
import net.tearpelato.better_deco.client.ClientBootstrap;
import net.tearpelato.better_deco.entity.custom.SeatEntity;
import net.tearpelato.better_deco.network.FabricNetworkHandler;
import net.tearpelato.better_deco.network.ModPackets;
import net.tearpelato.better_deco.registries.ModKeybinds;
import net.tearpelato.better_deco.registries.ModSounds;
import net.tearpelato.craftcorelib.api.registry.ClientObjectRegistries;

public class BetterDecoClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientBootstrap.init();

        ModPackets.init(payload -> ClientPlayNetworking.send(payload));
        FabricNetworkHandler.registerClient();

        KeyMappingHelper.registerKeyMapping(ModKeybinds.KEY_MAPPING_G);
        ClientTickEvents.END_CLIENT_TICK.register(BetterDecoClient::onClientTick);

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
    }

}
