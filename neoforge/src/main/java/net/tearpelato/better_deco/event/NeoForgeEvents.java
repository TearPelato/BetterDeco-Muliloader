package net.tearpelato.better_deco.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.blockentity.JarBlockEntity;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class NeoForgeEvents {

    @SubscribeEvent
    public static void onLeftClick(PlayerInteractEvent.LeftClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        Player player = event.getEntity();

        if(player.isCrouching()) {
            return;
        }

        if(level.getBlockEntity(pos) instanceof JarBlockEntity jar && !jar.isEmpty() ) {
            if(!level.isClientSide) {
                for(int i = 0; i < jar.getContainerSize(); i++) {
                    jar.extractItem(player);
                }

            }
            event.setCanceled(true);
        }
    }
}
