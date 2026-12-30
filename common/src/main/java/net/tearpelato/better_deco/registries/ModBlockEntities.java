package net.tearpelato.better_deco.registries;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.blockentity.*;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;


public class ModBlockEntities {
    public static final ObjectRegistries<BlockEntityType<KitchenDrawerBlockEntity>> CUSTOM_KITCHEN_DRAWER_BE =
            ObjectRegistries.registerBlockEntity(Constants.id("kitchen_drawer"), KitchenDrawerBlockEntity::new, () -> new Block[]{

                    ModBlocks.OAK_KITCHEN_DRAWER.get(),
                    ModBlocks.SPRUCE_KITCHEN_DRAWER.get(),
                    ModBlocks.BIRCH_KITCHEN_DRAWER.get(),
                    ModBlocks.JUNGLE_KITCHEN_DRAWER.get(),
                    ModBlocks.ACACIA_KITCHEN_DRAWER.get(),
                    ModBlocks.DARK_OAK_KITCHEN_DRAWER.get(),
                    ModBlocks.MANGROVE_KITCHEN_DRAWER.get(),
                    ModBlocks.CHERRY_KITCHEN_DRAWER.get(),
                    ModBlocks.BAMBOO_KITCHEN_DRAWER.get(),
                    ModBlocks.CRIMSON_KITCHEN_DRAWER.get(),
                    ModBlocks.WARPED_KITCHEN_DRAWER.get(),


                    ModBlocks.WHITE_KITCHEN_DRAWER.get(),
                    ModBlocks.LIGHT_GRAY_KITCHEN_DRAWER.get(),
                    ModBlocks.GRAY_KITCHEN_DRAWER.get(),
                    ModBlocks.BLACK_KITCHEN_DRAWER.get(),
                    ModBlocks.RED_KITCHEN_DRAWER.get(),
                    ModBlocks.ORANGE_KITCHEN_DRAWER.get(),
                    ModBlocks.YELLOW_KITCHEN_DRAWER.get(),
                    ModBlocks.LIME_KITCHEN_DRAWER.get(),
                    ModBlocks.GREEN_KITCHEN_DRAWER.get(),
                    ModBlocks.CYAN_KITCHEN_DRAWER.get(),
                    ModBlocks.LIGHT_BLUE_KITCHEN_DRAWER.get(),
                    ModBlocks.BLUE_KITCHEN_DRAWER.get(),
                    ModBlocks.PURPLE_KITCHEN_DRAWER.get(),
                    ModBlocks.MAGENTA_KITCHEN_DRAWER.get(),
                    ModBlocks.PINK_KITCHEN_DRAWER.get(),
                    ModBlocks.BROWN_KITCHEN_DRAWER.get()
            });





    public static final ObjectRegistries<BlockEntityType<CabinetBlockEntity>> CUSTOM_CABINET_BE =
            ObjectRegistries.registerBlockEntity(Constants.id("cabinet"), CabinetBlockEntity::new, ()-> new Block[]
                                            {
                                                    ModBlocks.OAK_CABINET.get(),
                                                    ModBlocks.SPRUCE_CABINET.get(),
                                                    ModBlocks.BIRCH_CABINET.get(),
                                                    ModBlocks.JUNGLE_CABINET.get(),
                                                    ModBlocks.ACACIA_CABINET.get(),
                                                    ModBlocks.DARK_OAK_CABINET.get(),
                                                    ModBlocks.MANGROVE_CABINET.get(),
                                                    ModBlocks.CHERRY_CABINET.get(),
                                                    ModBlocks.BAMBOO_CABINET.get(),
                                                    ModBlocks.CRIMSON_CABINET.get(),
                                                    ModBlocks.WARPED_CABINET.get(),


                                                    ModBlocks.RED_CABINET.get(),
                                                    ModBlocks.ORANGE_CABINET.get(),
                                                    ModBlocks.YELLOW_CABINET.get(),
                                                    ModBlocks.GREEN_CABINET.get(),
                                                    ModBlocks.LIME_CABINET.get(),
                                                    ModBlocks.GRAY_CABINET.get(),
                                                    ModBlocks.LIGHT_GRAY_CABINET.get(),
                                                    ModBlocks.BLUE_CABINET.get(),
                                                    ModBlocks.CYAN_CABINET.get(),
                                                    ModBlocks.LIGHT_BLUE_CABINET.get(),
                                                    ModBlocks.MAGENTA_CABINET.get(),
                                                    ModBlocks.PURPLE_CABINET.get(),
                                                    ModBlocks.BROWN_CABINET.get(),
                                                    ModBlocks.BLACK_CABINET.get(),
                                                    ModBlocks.WHITE_CABINET.get(),
                                                    ModBlocks.PINK_CABINET.get()
                                            }


            );


    public static final ObjectRegistries<BlockEntityType<BedsideCabinetBlockEntity>> BEDSIDE_CABINET =
            ObjectRegistries.registerBlockEntity(Constants.id("bedside_cabinet"), BedsideCabinetBlockEntity::new, ()-> new Block[]
                    {
                            ModBlocks.OAK_BEDSIDE.get(),
                            ModBlocks.SPRUCE_BEDSIDE.get(),
                            ModBlocks.BIRCH_BEDSIDE.get(),
                            ModBlocks.JUNGLE_BEDSIDE.get(),
                            ModBlocks.ACACIA_BEDSIDE.get(),
                            ModBlocks.MANGROVE_BEDSIDE.get(),
                            ModBlocks.DARK_OAK_BEDSIDE.get(),
                            ModBlocks.CHERRY_BEDSIDE.get(),
                            ModBlocks.BAMBOO_BEDSIDE.get(),
                            ModBlocks.CRIMSON_BEDSIDE.get(),
                            ModBlocks.WARPED_BEDSIDE.get()}

            );




    public static final ObjectRegistries<BlockEntityType<KitchenSinkBlockEntity>> KITCHEN_SINK =
            ObjectRegistries.registerBlockEntity(Constants.id("kitchen_sink"), KitchenSinkBlockEntity::new, ()-> new Block[]
                    {
                            ModBlocks.OAK_SINK.get(),
                            ModBlocks.SPRUCE_SINK.get(),
                            ModBlocks.BIRCH_SINK.get(),
                            ModBlocks.JUNGLE_SINK.get(),
                            ModBlocks.ACACIA_SINK.get(),
                            ModBlocks.MANGROVE_SINK.get(),
                            ModBlocks.DARK_OAK_SINK.get(),
                            ModBlocks.CHERRY_SINK.get(),
                            ModBlocks.BAMBOO_SINK.get(),
                            ModBlocks.CRIMSON_SINK.get(),
                            ModBlocks.WARPED_SINK.get(),

                            ModBlocks.RED_SINK.get(),
                            ModBlocks.ORANGE_SINK.get(),
                            ModBlocks.YELLOW_SINK.get(),
                            ModBlocks.GREEN_SINK.get(),
                            ModBlocks.LIME_SINK.get(),
                            ModBlocks.GRAY_SINK.get(),
                            ModBlocks.LIGHT_GRAY_SINK.get(),
                            ModBlocks.BLUE_SINK.get(),
                            ModBlocks.CYAN_SINK.get(),
                            ModBlocks.LIGHT_BLUE_SINK.get(),
                            ModBlocks.MAGENTA_SINK.get(),
                            ModBlocks.PURPLE_SINK.get(),
                            ModBlocks.BROWN_SINK.get(),
                            ModBlocks.BLACK_SINK.get(),
                            ModBlocks.WHITE_SINK.get(),
                            ModBlocks.PINK_SINK.get()}

            );

    public static final ObjectRegistries<BlockEntityType<TecqueBlockEntity>> GLASS_TECQUE =
            ObjectRegistries.registerBlockEntity(Constants.id("glass_tecque"), TecqueBlockEntity::new, ()-> new Block[]
                            {
                                    ModBlocks.SPRUCE_GLASS_TECQUE.get(),
                                    ModBlocks.ACACIA_GLASS_TECQUE.get(),
                                    ModBlocks.OAK_GLASS_TECQUE.get(),
                                    ModBlocks.BIRCH_GLASS_TECQUE.get(),
                                    ModBlocks.JUNGLE_GLASS_TECQUE.get(),
                                    ModBlocks.MANGROVE_GLASS_TECQUE.get(),
                                    ModBlocks.DARK_OAK_GLASS_TECQUE.get(),
                                    ModBlocks.CHERRY_GLASS_TECQUE.get(),
                                    ModBlocks.BAMBOO_GLASS_TECQUE.get(),
                                    ModBlocks.CRIMSON_GLASS_TECQUE.get(),
                                    ModBlocks.WARPED_GLASS_TECQUE.get()}


            );


    public static final ObjectRegistries<BlockEntityType<CrateBlockEntity>> STORAGE_CRATE =
            ObjectRegistries.registerBlockEntity(Constants.id("crate"), CrateBlockEntity::new, ()-> new Block[]
                    {
                            ModBlocks.OAK_CRATE.get(),
                            ModBlocks.SPRUCE_CRATE.get(),
                            ModBlocks.BIRCH_CRATE.get(),
                            ModBlocks.JUNGLE_CRATE.get(),
                            ModBlocks.ACACIA_CRATE.get(),
                            ModBlocks.MANGROVE_CRATE.get(),
                            ModBlocks.DARK_OAK_CRATE.get(),
                            ModBlocks.CHERRY_CRATE.get(),
                            ModBlocks.BAMBOO_CRATE.get(),
                            ModBlocks.CRIMSON_CRATE.get(),
                            ModBlocks.WARPED_CRATE.get()}


            );


    public static final ObjectRegistries<BlockEntityType<ShelfBlockEntity>> SHELF_BE =
            ObjectRegistries.registerBlockEntity(Constants.id("shelf"), ShelfBlockEntity::new, ()-> new Block[]
                    {
                            ModBlocks.ACACIA_SHELF.get(),
                            ModBlocks.OAK_SHELF.get(),
                            ModBlocks.SPRUCE_SHELF.get(),
                            ModBlocks.BIRCH_SHELF.get(),
                            ModBlocks.JUNGLE_SHELF.get(),
                            ModBlocks.MANGROVE_SHELF.get(),
                            ModBlocks.DARK_OAK_SHELF.get(),
                            ModBlocks.CHERRY_SHELF.get(),
                            ModBlocks.CRIMSON_SHELF.get(),
                            ModBlocks.BAMBOO_SHELF.get(),
                            ModBlocks.WARPED_SHELF.get()
                    }
            );

    public static final ObjectRegistries<BlockEntityType<DigitalClockBlockEntity>> DIGITAL_CLOCK =
            ObjectRegistries.registerBlockEntity(Constants.id("digital_clock"), DigitalClockBlockEntity::new, ()-> new Block[]
                    {
                            ModBlocks.RED_DIGITAL_CLOCK.get(),
                            ModBlocks.ORANGE_DIGITAL_CLOCK.get(),
                            ModBlocks.YELLOW_DIGITAL_CLOCK.get(),
                            ModBlocks.GREEN_DIGITAL_CLOCK.get(),
                            ModBlocks.LIME_DIGITAL_CLOCK.get(),
                            ModBlocks.GRAY_DIGITAL_CLOCK.get(),
                            ModBlocks.LIGHT_GRAY_DIGITAL_CLOCK.get(),
                            ModBlocks.BLUE_DIGITAL_CLOCK.get(),
                            ModBlocks.CYAN_DIGITAL_CLOCK.get(),
                            ModBlocks.LIGHT_BLUE_DIGITAL_CLOCK.get(),
                            ModBlocks.MAGENTA_DIGITAL_CLOCK.get(),
                            ModBlocks.PURPLE_DIGITAL_CLOCK.get(),
                            ModBlocks.BROWN_DIGITAL_CLOCK.get(),
                            ModBlocks.BLACK_DIGITAL_CLOCK.get(),
                            ModBlocks.WHITE_DIGITAL_CLOCK.get(),
                            ModBlocks.PINK_DIGITAL_CLOCK.get()}


            );


    public static final ObjectRegistries<BlockEntityType<OvenBlockEntity>> OVEN =
            ObjectRegistries.registerBlockEntity(Constants.id("oven"), OvenBlockEntity::new, ()-> new Block[]
                    {       ModBlocks.OAK_OVEN.get(),
                            ModBlocks.SPRUCE_OVEN.get(),
                            ModBlocks.BIRCH_OVEN.get(),
                            ModBlocks.JUNGLE_OVEN.get(),
                            ModBlocks.ACACIA_OVEN.get(),
                            ModBlocks.DARK_OAK_OVEN.get(),
                            ModBlocks.MANGROVE_OVEN.get(),
                            ModBlocks.CHERRY_OVEN.get(),
                            ModBlocks.BAMBOO_OVEN.get(),
                            ModBlocks.CRIMSON_OVEN.get(),
                            ModBlocks.WARPED_OVEN.get(),

                            ModBlocks.WHITE_OVEN.get(),
                            ModBlocks.LIGHT_GRAY_OVEN.get(),
                            ModBlocks.GRAY_OVEN.get(),
                            ModBlocks.BLACK_OVEN.get(),
                            ModBlocks.RED_OVEN.get(),
                            ModBlocks.ORANGE_OVEN.get(),
                            ModBlocks.YELLOW_OVEN.get(),
                            ModBlocks.LIME_OVEN.get(),
                            ModBlocks.GREEN_OVEN.get(),
                            ModBlocks.CYAN_OVEN.get(),
                            ModBlocks.LIGHT_BLUE_OVEN.get(),
                            ModBlocks.BLUE_OVEN.get(),
                            ModBlocks.PURPLE_OVEN.get(),
                            ModBlocks.MAGENTA_OVEN.get(),
                            ModBlocks.PINK_OVEN.get(),
                            ModBlocks.BROWN_OVEN.get()}




            );

    public static final ObjectRegistries<BlockEntityType<MicrowaveBlockEntity>> MICROWAVE =
            ObjectRegistries.registerBlockEntity(Constants.id("microwave"),MicrowaveBlockEntity::new, ()-> new Block[]
                    {
                            ModBlocks.LIGHT_MICROWAVE.get(),
                            ModBlocks.DARK_MICROWAVE.get()}


            );

    public static final ObjectRegistries<BlockEntityType<DeskCabinetBlockEntity>> DESK_CABINET =
            ObjectRegistries.registerBlockEntity(Constants.id("desk_cabinet"),DeskCabinetBlockEntity::new, ()-> new Block[]
                    {
                            ModBlocks.OAK_DESK_CABINET.get(),
                            ModBlocks.SPRUCE_DESK_CABINET.get(),
                            ModBlocks.BIRCH_DESK_CABINET.get(),
                            ModBlocks.JUNGLE_DESK_CABINET.get(),
                            ModBlocks.ACACIA_DESK_CABINET.get(),
                            ModBlocks.DARK_OAK_DESK_CABINET.get(),
                            ModBlocks.MANGROVE_DESK_CABINET.get(),
                            ModBlocks.CHERRY_DESK_CABINET.get(),
                            ModBlocks.BAMBOO_DESK_CABINET.get(),
                            ModBlocks.CRIMSON_DESK_CABINET.get(),
                            ModBlocks.WARPED_DESK_CABINET.get()}

            );

    public static final ObjectRegistries<BlockEntityType<FridgeBlockEntity>> FRIDGE =
            ObjectRegistries.registerBlockEntity(Constants.id("fridge"), FridgeBlockEntity::new, ()-> new Block[]
                    {
                            ModBlocks.FRIDGE_LIGHT.get(),
                            ModBlocks.FRIDGE_DARK.get()}
            );



    public static final ObjectRegistries<BlockEntityType<FreezerBlockEntity>> FREEZER =
            ObjectRegistries.registerBlockEntity(Constants.id("freezer"), FreezerBlockEntity::new, ()-> new Block[]{
                    ModBlocks.FRIDGE_LIGHT.get(),
                    ModBlocks.FRIDGE_DARK.get()}
            );

    public static final ObjectRegistries<BlockEntityType<WorkbenchBlockEntity>> FURNI_WORKBENCH =
            ObjectRegistries.registerBlockEntity(Constants.id("workbench"), WorkbenchBlockEntity::new, ()-> new Block[]{
                   ModBlocks.WORKBENCH.get()
                    });

    public static final ObjectRegistries<BlockEntityType<CuttingBoardBlockEntity>> CUTTING_BOARD =
            ObjectRegistries.registerBlockEntity(Constants.id("cutting_board"), CuttingBoardBlockEntity::new, ()-> new Block[]{
                    ModBlocks.OAK_CUTTING_BOARD.get(),
                    ModBlocks.SPRUCE_CUTTING_BOARD.get(),
                    ModBlocks.BIRCH_CUTTING_BOARD.get(),
                    ModBlocks.JUNGLE_CUTTING_BOARD.get(),
                    ModBlocks.ACACIA_CUTTING_BOARD.get(),
                    ModBlocks.DARK_OAK_CUTTING_BOARD.get(),
                    ModBlocks.MANGROVE_CUTTING_BOARD.get(),
                    ModBlocks.CHERRY_CUTTING_BOARD.get(),
                    ModBlocks.BAMBOO_CUTTING_BOARD.get(),
                    ModBlocks.CRIMSON_CUTTING_BOARD.get(),
                    ModBlocks.WARPED_CUTTING_BOARD.get()
            });

    public static final ObjectRegistries<BlockEntityType<JarBlockEntity>> JAR =
            ObjectRegistries.registerBlockEntity(Constants.id("jar"), JarBlockEntity::new, ()-> new Block[]{
                    ModBlocks.OAK_JAR.get(),
                    ModBlocks.SPRUCE_JAR.get(),
                    ModBlocks.BIRCH_JAR.get(),
                    ModBlocks.JUNGLE_JAR.get(),
                    ModBlocks.ACACIA_JAR.get(),
                    ModBlocks.DARK_OAK_JAR.get(),
                    ModBlocks.MANGROVE_JAR.get(),
                    ModBlocks.CHERRY_JAR.get(),
                    ModBlocks.BAMBOO_JAR.get(),
                    ModBlocks.CRIMSON_JAR.get(),
                    ModBlocks.WARPED_JAR.get()
            });

    public static final ObjectRegistries<BlockEntityType<BasinBlockEntity>> BASIN =
            ObjectRegistries.registerBlockEntity(Constants.id("basin"), BasinBlockEntity::new, ()-> new Block[]{
                    ModBlocks.OAK_BASIN.get(),
                    ModBlocks.SPRUCE_BASIN.get(),
                    ModBlocks.BIRCH_BASIN.get(),
                    ModBlocks.JUNGLE_BASIN.get(),
                    ModBlocks.ACACIA_BASIN.get(),
                    ModBlocks.DARK_OAK_BASIN.get(),
                    ModBlocks.MANGROVE_BASIN.get(),
                    ModBlocks.CHERRY_BASIN.get(),
                    ModBlocks.BAMBOO_BASIN.get(),
                    ModBlocks.CRIMSON_BASIN.get(),
                    ModBlocks.WARPED_BASIN.get()

            });

    public static final ObjectRegistries<BlockEntityType<ToiletBlockEntity>> TOILET =
            ObjectRegistries.registerBlockEntity(Constants.id("toilet"), ToiletBlockEntity::new, ()-> new Block[]{
                    ModBlocks.OAK_TOILET.get(),
                    ModBlocks.SPRUCE_TOILET.get(),
                    ModBlocks.BIRCH_TOILET.get(),
                    ModBlocks.JUNGLE_TOILET.get(),
                    ModBlocks.ACACIA_TOILET.get(),
                    ModBlocks.DARK_OAK_TOILET.get(),
                    ModBlocks.MANGROVE_TOILET.get(),
                    ModBlocks.CHERRY_TOILET.get(),
                    ModBlocks.BAMBOO_TOILET.get(),
                    ModBlocks.CRIMSON_TOILET.get(),
                    ModBlocks.WARPED_TOILET.get()

            });

    public static final ObjectRegistries<BlockEntityType<BathBlockEntity>> BATH =
            ObjectRegistries.registerBlockEntity(Constants.id("bath"), BathBlockEntity::new, ()-> new Block[]{
                    ModBlocks.OAK_BATH.get(),
                    ModBlocks.SPRUCE_BATH.get(),
                    ModBlocks.BIRCH_BATH.get(),
                    ModBlocks.JUNGLE_BATH.get(),
                    ModBlocks.ACACIA_BATH.get(),
                    ModBlocks.DARK_OAK_BATH.get(),
                    ModBlocks.MANGROVE_BATH.get(),
                    ModBlocks.CHERRY_BATH.get(),
                    ModBlocks.BAMBOO_BATH.get(),
                    ModBlocks.CRIMSON_BATH.get(),
                    ModBlocks.WARPED_BATH.get()

            });


    public static final ObjectRegistries<BlockEntityType<WoodenClockBlockEntity>> WOODEN_CLOCK =
            ObjectRegistries.registerBlockEntity(Constants.id("wooden_clock"), WoodenClockBlockEntity::new, ()-> new Block[]{
                    ModBlocks.OAK_CLOCK.get(),
                    ModBlocks.SPRUCE_CLOCK.get(),
                    ModBlocks.BIRCH_CLOCK.get(),
                    ModBlocks.JUNGLE_CLOCK.get(),
                    ModBlocks.ACACIA_CLOCK.get(),
                    ModBlocks.DARK_OAK_CLOCK.get(),
                    ModBlocks.MANGROVE_CLOCK.get(),
                    ModBlocks.CHERRY_CLOCK.get(),
                    ModBlocks.BAMBOO_CLOCK.get(),
                    ModBlocks.CRIMSON_CLOCK.get(),
                    ModBlocks.WARPED_CLOCK.get()

            });

    public static final ObjectRegistries<BlockEntityType<ToasterBlockEntity>> TOASTER =
            ObjectRegistries.registerBlockEntity(Constants.id("toaster"), ToasterBlockEntity::new, ()-> new Block[]{
                    ModBlocks.TOASTER_LIGHT.get(),
                    ModBlocks.TOASTER_DARK.get()


            });

    public static final ObjectRegistries<BlockEntityType<OfficeChairBlockEntity>> OFFICE_CHAIR = ObjectRegistries.registerBlockEntity(Constants.id("office_chair"),
            OfficeChairBlockEntity::new, ()-> new Block[]{
                    ModBlocks.WHITE_OFFICE_CHAIR.get(),
                    ModBlocks.LIGHT_GRAY_OFFICE_CHAIR.get(),
                    ModBlocks.GRAY_OFFICE_CHAIR.get(),
                    ModBlocks.BLACK_OFFICE_CHAIR.get(),
                    ModBlocks.RED_OFFICE_CHAIR.get(),
                    ModBlocks.ORANGE_OFFICE_CHAIR.get(),
                    ModBlocks.YELLOW_OFFICE_CHAIR.get(),
                    ModBlocks.LIME_OFFICE_CHAIR.get(),
                    ModBlocks.GREEN_OFFICE_CHAIR.get(),
                    ModBlocks.CYAN_OFFICE_CHAIR.get(),
                    ModBlocks.LIGHT_BLUE_OFFICE_CHAIR.get(),
                    ModBlocks.BLUE_OFFICE_CHAIR.get(),
                    ModBlocks.PURPLE_OFFICE_CHAIR.get(),
                    ModBlocks.MAGENTA_OFFICE_CHAIR.get(),
                    ModBlocks.PINK_OFFICE_CHAIR.get(),
                    ModBlocks.BROWN_OFFICE_CHAIR.get()
            });

    public static final ObjectRegistries<BlockEntityType<TrashCanBlockEntity>> TRASH_CAN = ObjectRegistries.registerBlockEntity(Constants.id("trash_can"),
            TrashCanBlockEntity::new, ()-> new Block[]{
                    ModBlocks.LIGHT_TRASH_CAN.get(),
                    ModBlocks.DARK_TRASH_CAN.get()



            });

    public static final ObjectRegistries<BlockEntityType<PanBlockEntity>> PAN = ObjectRegistries.registerBlockEntity(Constants.id("pan"),
            PanBlockEntity::new, ()-> new Block[] {
                    ModBlocks.PAN.get()
            });

    public static final ObjectRegistries<BlockEntityType<CalendarBlockEntity>> CALENDAR = ObjectRegistries.registerBlockEntity(Constants.id("calendar"),
            CalendarBlockEntity::new, ()-> new Block[] {
                    ModBlocks.WHITE_CALENDAR.get(),
                    ModBlocks.LIGHT_GRAY_CALENDAR.get(),
                    ModBlocks.GRAY_CALENDAR.get(),
                    ModBlocks.BLACK_CALENDAR.get(),
                    ModBlocks.RED_CALENDAR.get(),
                    ModBlocks.ORANGE_CALENDAR.get(),
                    ModBlocks.YELLOW_CALENDAR.get(),
                    ModBlocks.LIME_CALENDAR.get(),
                    ModBlocks.GREEN_CALENDAR.get(),
                    ModBlocks.CYAN_CALENDAR.get(),
                    ModBlocks.LIGHT_BLUE_CALENDAR.get(),
                    ModBlocks.BLUE_CALENDAR.get(),
                    ModBlocks.PURPLE_CALENDAR.get(),
                    ModBlocks.MAGENTA_CALENDAR.get(),
                    ModBlocks.PINK_CALENDAR.get(),
                    ModBlocks.BROWN_CALENDAR.get()
            });

    public static void init(){}
}
