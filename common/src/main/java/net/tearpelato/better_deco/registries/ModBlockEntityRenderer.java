package net.tearpelato.better_deco.registries;

import net.tearpelato.better_deco.blockentity.renderer.*;
import net.tearpelato.craftcorelib.api.registry.ClientObjectRegistries;

public class ModBlockEntityRenderer {

    static {
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.BASIN, BasinBlockEntityRenderer::new);
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.BATH, BathBlockEntityRenderer::new);
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.CUTTING_BOARD, CuttingBoardBlockEntityRenderer::new);
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.DIGITAL_CLOCK, DigitalClockBlockEntityRenderer::new);
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.TOILET, ToiletBlockEntityRenderer::new);
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.JAR, JarBlockEntityRenderer::new);
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.KITCHEN_SINK, KitchenSinkBlockEntityRenderer::new);
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.MICROWAVE, MicrowaveBlockEntityRenderer::new);
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.SHELF_BE, ShelfBlockEntityRenderer::new);
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.GLASS_TECQUE, TecqueBlockEntityRenderer::new);
        ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.TOASTER, ToasterBlockEntityRenderer::new);

    }





    public static void init() {}
}
