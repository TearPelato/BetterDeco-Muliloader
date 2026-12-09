package net.tearpelato.better_deco.registries;

import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.tearpelato.better_deco.blockentity.*;
import net.tearpelato.better_deco.blockentity.renderer.*;
import net.tearpelato.better_deco.blockentity.renderer.render_state.*;
import net.tearpelato.craftcorelib.api.registry.ClientObjectRegistries;
import net.tearpelato.deco_lib.api.fluid.renderer.FluidRenderState;

public class ModBlockEntityRenderer {

    public static final ClientObjectRegistries<BlockEntityRendererProvider<BasinBlockEntity, FluidRenderState>> BASIN_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.BASIN, BasinBlockEntityRenderer::new);

    public static final ClientObjectRegistries<BlockEntityRendererProvider<BathBlockEntity, FluidRenderState>> BATH_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.BATH, BathBlockEntityRenderer::new);

    public static final ClientObjectRegistries<BlockEntityRendererProvider<CuttingBoardBlockEntity, CuttingBoardRenderState>> CUTTING_BOARD_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.CUTTING_BOARD, CuttingBoardBlockEntityRenderer::new);

    public static final ClientObjectRegistries<BlockEntityRendererProvider<DigitalClockBlockEntity, DigitalClockRenderState>> DIGITAL_CLOCK_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.DIGITAL_CLOCK, DigitalClockBlockEntityRenderer::new);

    public static final ClientObjectRegistries<BlockEntityRendererProvider<JarBlockEntity, JarRenderState>> JAR_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.JAR, JarBlockEntityRenderer::new);

    public static final ClientObjectRegistries<BlockEntityRendererProvider<KitchenSinkBlockEntity, FluidRenderState>> KITCHEN_SINK_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.KITCHEN_SINK, KitchenSinkBlockEntityRenderer::new);

    public static final ClientObjectRegistries<BlockEntityRendererProvider<MicrowaveBlockEntity, MicrowaveRenderState>> MICROWAVE_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.MICROWAVE, MicrowaveBlockEntityRenderer::new);

    public static final ClientObjectRegistries<BlockEntityRendererProvider<ShelfBlockEntity, ShelfRenderState>> SHELF_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.SHELF_BE, ShelfBlockEntityRenderer::new);

    public static final ClientObjectRegistries<BlockEntityRendererProvider<TecqueBlockEntity, RotationRenderState>> TECQUE_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.GLASS_TECQUE, TecqueBlockEntityRenderer::new);

    public static final ClientObjectRegistries<BlockEntityRendererProvider<ToasterBlockEntity, ToasterRenderState>> TOASTER_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.TOASTER, ToasterBlockEntityRenderer::new);

    public static final ClientObjectRegistries<BlockEntityRendererProvider<ToiletBlockEntity, FluidRenderState>> TOILET_RENDERER =
            ClientObjectRegistries.registerBlockEntityRenderer(ModBlockEntities.TOILET, ToiletBlockEntityRenderer::new);



    public static void init() {}
}
