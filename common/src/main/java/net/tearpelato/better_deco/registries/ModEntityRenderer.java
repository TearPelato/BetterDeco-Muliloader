package net.tearpelato.better_deco.registries;

import net.tearpelato.better_deco.entity.client.SeatRender;
import net.tearpelato.craftcorelib.api.registry.ClientObjectRegistries;

public class ModEntityRenderer {

   static {
       ClientObjectRegistries.registerEntityRenderer(ModEntities.SEAT_ENTITY, SeatRender::new);
   }

    public static void init() {}
}
