package net.tearpelato.better_deco.registries;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.tearpelato.better_deco.entity.client.SeatRender;
import net.tearpelato.better_deco.entity.custom.SeatEntity;
import net.tearpelato.craftcorelib.api.registry.ClientObjectRegistries;

public class ModEntityRenderer {

    public static final ClientObjectRegistries<EntityRendererProvider<SeatEntity>> SEAT_ENTITY =
            ClientObjectRegistries.registerEntityRenderer(ModEntities.SEAT_ENTITY, SeatRender::new);


    public static void init() {}
}
