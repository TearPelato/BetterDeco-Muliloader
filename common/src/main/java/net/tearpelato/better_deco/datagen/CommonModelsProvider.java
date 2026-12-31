package net.tearpelato.better_deco.datagen;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.core.Direction;
import net.minecraft.data.models.blockstates.*;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.block.*;
import net.tearpelato.better_deco.block.type.MetalType;
import net.tearpelato.better_deco.block.type.StoneType;
import net.tearpelato.better_deco.registries.ModBlocks;
import net.tearpelato.better_deco.registries.ModItems;

import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static net.tearpelato.better_deco.block.BathBlock.BathPart.BOTTOM;
import static net.tearpelato.better_deco.block.BathBlock.BathPart.HEAD;
import static net.tearpelato.better_deco.block.FridgeBlock.FridgeModelType.FREEZER;
import static net.tearpelato.better_deco.block.FridgeBlock.FridgeModelType.FRIDGE;

public class CommonModelsProvider {

    private final Consumer<BlockStateGenerator> blockStateConsumer;
    private final BiConsumer<ResourceLocation, Supplier<JsonElement>> modelConsumer;

    protected CommonModelsProvider(Consumer<BlockStateGenerator> blockStateConsumer,
                                   BiConsumer<ResourceLocation, Supplier<JsonElement>> modelConsumer) {
        this.blockStateConsumer = blockStateConsumer;
        this.modelConsumer = modelConsumer;
    }


    public void run() {

        this.woodenKitchenCounter(ModBlocks.OAK_KITCHEN_COUNTER.get());
        this.woodenKitchenCounter(ModBlocks.SPRUCE_KITCHEN_COUNTER.get());
        this.woodenKitchenCounter(ModBlocks.BIRCH_KITCHEN_COUNTER.get());
        this.woodenKitchenCounter(ModBlocks.JUNGLE_KITCHEN_COUNTER.get());
        this.woodenKitchenCounter(ModBlocks.ACACIA_KITCHEN_COUNTER.get());
        this.woodenKitchenCounter(ModBlocks.DARK_OAK_KITCHEN_COUNTER.get());
        this.woodenKitchenCounter(ModBlocks.MANGROVE_KITCHEN_COUNTER.get());
        this.woodenKitchenCounter(ModBlocks.CHERRY_KITCHEN_COUNTER.get());
        this.woodenKitchenCounter(ModBlocks.BAMBOO_KITCHEN_COUNTER.get());
        this.woodenKitchenCounter(ModBlocks.CRIMSON_KITCHEN_COUNTER.get());
        this.woodenKitchenCounter(ModBlocks.WARPED_KITCHEN_COUNTER.get());


        //Kitchen Drawers
        this.woodenKitchenDrawer(ModBlocks.OAK_KITCHEN_DRAWER.get());
        this.woodenKitchenDrawer(ModBlocks.SPRUCE_KITCHEN_DRAWER.get());
        this.woodenKitchenDrawer(ModBlocks.BIRCH_KITCHEN_DRAWER.get());
        this.woodenKitchenDrawer(ModBlocks.JUNGLE_KITCHEN_DRAWER.get());
        this.woodenKitchenDrawer(ModBlocks.ACACIA_KITCHEN_DRAWER.get());
        this.woodenKitchenDrawer(ModBlocks.DARK_OAK_KITCHEN_DRAWER.get());
        this.woodenKitchenDrawer(ModBlocks.MANGROVE_KITCHEN_DRAWER.get());
        this.woodenKitchenDrawer(ModBlocks.CHERRY_KITCHEN_DRAWER.get());
        this.woodenKitchenDrawer(ModBlocks.BAMBOO_KITCHEN_DRAWER.get());
        this.woodenKitchenDrawer(ModBlocks.CRIMSON_KITCHEN_DRAWER.get());
        this.woodenKitchenDrawer(ModBlocks.WARPED_KITCHEN_DRAWER.get());


        //Sinks
        this.woodenKitchenSink(ModBlocks.OAK_SINK.get());
        this.woodenKitchenSink(ModBlocks.SPRUCE_SINK.get());
        this.woodenKitchenSink(ModBlocks.BIRCH_SINK.get());
        this.woodenKitchenSink(ModBlocks.JUNGLE_SINK.get());
        this.woodenKitchenSink(ModBlocks.ACACIA_SINK.get());
        this.woodenKitchenSink(ModBlocks.DARK_OAK_SINK.get());
        this.woodenKitchenSink(ModBlocks.MANGROVE_SINK.get());
        this.woodenKitchenSink(ModBlocks.CHERRY_SINK.get());
        this.woodenKitchenSink(ModBlocks.BAMBOO_SINK.get());
        this.woodenKitchenSink(ModBlocks.CRIMSON_SINK.get());
        this.woodenKitchenSink(ModBlocks.WARPED_SINK.get());

        this.woodenOven(ModBlocks.OAK_OVEN.get());
        this.woodenOven(ModBlocks.SPRUCE_OVEN.get());
        this.woodenOven(ModBlocks.BIRCH_OVEN.get());
        this.woodenOven(ModBlocks.JUNGLE_OVEN.get());
        this.woodenOven(ModBlocks.ACACIA_OVEN.get());
        this.woodenOven(ModBlocks.DARK_OAK_OVEN.get());
        this.woodenOven(ModBlocks.MANGROVE_OVEN.get());
        this.woodenOven(ModBlocks.CHERRY_OVEN.get());
        this.woodenOven(ModBlocks.BAMBOO_OVEN.get());
        this.woodenOven(ModBlocks.CRIMSON_OVEN.get());
        this.woodenOven(ModBlocks.WARPED_OVEN.get());

        this.woodenKitchenCabinet(ModBlocks.OAK_CABINET.get());
        this.woodenKitchenCabinet(ModBlocks.SPRUCE_CABINET.get());
        this.woodenKitchenCabinet(ModBlocks.BIRCH_CABINET.get());
        this.woodenKitchenCabinet(ModBlocks.JUNGLE_CABINET.get());
        this.woodenKitchenCabinet(ModBlocks.ACACIA_CABINET.get());
        this.woodenKitchenCabinet(ModBlocks.DARK_OAK_CABINET.get());
        this.woodenKitchenCabinet(ModBlocks.MANGROVE_CABINET.get());
        this.woodenKitchenCabinet(ModBlocks.CHERRY_CABINET.get());
        this.woodenKitchenCabinet(ModBlocks.BAMBOO_CABINET.get());
        this.woodenKitchenCabinet(ModBlocks.CRIMSON_CABINET.get());
        this.woodenKitchenCabinet(ModBlocks.WARPED_CABINET.get());

        microwave(ModBlocks.LIGHT_MICROWAVE.get());
        microwave(ModBlocks.DARK_MICROWAVE.get());
        fridge(ModBlocks.FRIDGE_LIGHT.get());
        fridge(ModBlocks.FRIDGE_DARK.get());
        toaster(ModBlocks.TOASTER_LIGHT.get());
        toaster(ModBlocks.TOASTER_DARK.get());

        this.trashCan(ModBlocks.LIGHT_TRASH_CAN.get());
        this.trashCan(ModBlocks.DARK_TRASH_CAN.get());

        this.stove(ModBlocks.LIGHT_STOVE.get());
        this.stove(ModBlocks.DARK_STOVE.get());

        this.pan(ModBlocks.PAN.get());

        cuttingBoard(ModBlocks.OAK_CUTTING_BOARD.get());
        cuttingBoard(ModBlocks.SPRUCE_CUTTING_BOARD.get());
        cuttingBoard(ModBlocks.BIRCH_CUTTING_BOARD.get());
        cuttingBoard(ModBlocks.JUNGLE_CUTTING_BOARD.get());
        cuttingBoard(ModBlocks.ACACIA_CUTTING_BOARD.get());
        cuttingBoard(ModBlocks.DARK_OAK_CUTTING_BOARD.get());
        cuttingBoard(ModBlocks.MANGROVE_CUTTING_BOARD.get());
        cuttingBoard(ModBlocks.CHERRY_CUTTING_BOARD.get());
        cuttingBoard(ModBlocks.BAMBOO_CUTTING_BOARD.get());
        cuttingBoard(ModBlocks.CRIMSON_CUTTING_BOARD.get());
        cuttingBoard(ModBlocks.WARPED_CUTTING_BOARD.get());

        registerItemModel(ModItems.KITCHEN_KNIFE.get(),ResourceLocation.withDefaultNamespace("item/handheld"),Constants.id("item/knife"));
        registerItemModel(ModItems.SLICED_BREAD.get(),ResourceLocation.withDefaultNamespace("item/generated"),Constants.id("item/sliced_bread"));
        registerItemModel(ModItems.COOKED_SLICED_BREAD.get(),ResourceLocation.withDefaultNamespace("item/generated"),Constants.id("item/cooked_sliced_bread"));

        jar(ModBlocks.OAK_JAR.get());
        jar(ModBlocks.SPRUCE_JAR.get());
        jar(ModBlocks.BIRCH_JAR.get());
        jar(ModBlocks.JUNGLE_JAR.get());
        jar(ModBlocks.ACACIA_JAR.get());
        jar(ModBlocks.DARK_OAK_JAR.get());
        jar(ModBlocks.MANGROVE_JAR.get());
        jar(ModBlocks.CHERRY_JAR.get());
        jar(ModBlocks.BAMBOO_JAR.get());
        jar(ModBlocks.CRIMSON_JAR.get());
        jar(ModBlocks.WARPED_JAR.get());

        this.coloredKitchenCounter(ModBlocks.WHITE_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.WHITE_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.WHITE_OVEN.get());
        this.coloredKitchenSink(ModBlocks.WHITE_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.WHITE_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.LIGHT_GRAY_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.LIGHT_GRAY_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.LIGHT_GRAY_OVEN.get());
        this.coloredKitchenSink(ModBlocks.LIGHT_GRAY_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.LIGHT_GRAY_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.GRAY_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.GRAY_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.GRAY_OVEN.get());
        this.coloredKitchenSink(ModBlocks.GRAY_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.GRAY_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.BLACK_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.BLACK_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.BLACK_OVEN.get());
        this.coloredKitchenSink(ModBlocks.BLACK_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.BLACK_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.BROWN_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.BROWN_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.BROWN_OVEN.get());
        this.coloredKitchenSink(ModBlocks.BROWN_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.BROWN_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.RED_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.RED_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.RED_OVEN.get());
        this.coloredKitchenSink(ModBlocks.RED_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.RED_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.ORANGE_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.ORANGE_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.ORANGE_OVEN.get());
        this.coloredKitchenSink(ModBlocks.ORANGE_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.ORANGE_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.YELLOW_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.YELLOW_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.YELLOW_OVEN.get());
        this.coloredKitchenSink(ModBlocks.YELLOW_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.YELLOW_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.LIME_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.LIME_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.LIME_OVEN.get());
        this.coloredKitchenSink(ModBlocks.LIME_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.LIME_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.GREEN_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.GREEN_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.GREEN_OVEN.get());
        this.coloredKitchenSink(ModBlocks.GREEN_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.GREEN_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.CYAN_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.CYAN_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.CYAN_OVEN.get());
        this.coloredKitchenSink(ModBlocks.CYAN_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.CYAN_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.LIGHT_BLUE_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.LIGHT_BLUE_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.LIGHT_BLUE_OVEN.get());
        this.coloredKitchenSink(ModBlocks.LIGHT_BLUE_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.LIGHT_BLUE_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.BLUE_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.BLUE_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.BLUE_OVEN.get());
        this.coloredKitchenSink(ModBlocks.BLUE_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.BLUE_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.PURPLE_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.PURPLE_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.PURPLE_OVEN.get());
        this.coloredKitchenSink(ModBlocks.PURPLE_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.PURPLE_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.MAGENTA_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.MAGENTA_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.MAGENTA_OVEN.get());
        this.coloredKitchenSink(ModBlocks.MAGENTA_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.MAGENTA_CABINET.get());

        this.coloredKitchenCounter(ModBlocks.PINK_KITCHEN_COUNTER.get());
        this.coloredKitchenDrawer(ModBlocks.PINK_KITCHEN_DRAWER.get());
        this.coloredOven(ModBlocks.PINK_OVEN.get());
        this.coloredKitchenSink(ModBlocks.PINK_SINK.get());
        this.coloredKitchenCabinet(ModBlocks.PINK_CABINET.get());

        this.workbench(ModBlocks.WORKBENCH.get());

        this.basin(ModBlocks.OAK_BASIN.get());
        this.basin(ModBlocks.SPRUCE_BASIN.get());
        this.basin(ModBlocks.BIRCH_BASIN.get());
        this.basin(ModBlocks.JUNGLE_BASIN.get());
        this.basin(ModBlocks.ACACIA_BASIN.get());
        this.basin(ModBlocks.DARK_OAK_BASIN.get());
        this.basin(ModBlocks.MANGROVE_BASIN.get());
        this.basin(ModBlocks.CHERRY_BASIN.get());
        this.basin(ModBlocks.BAMBOO_BASIN.get());
        this.basin(ModBlocks.CRIMSON_BASIN.get());
        this.basin(ModBlocks.WARPED_BASIN.get());

        this.toilet(ModBlocks.OAK_TOILET.get());
        this.toilet(ModBlocks.SPRUCE_TOILET.get());
        this.toilet(ModBlocks.BIRCH_TOILET.get());
        this.toilet(ModBlocks.JUNGLE_TOILET.get());
        this.toilet(ModBlocks.ACACIA_TOILET.get());
        this.toilet(ModBlocks.DARK_OAK_TOILET.get());
        this.toilet(ModBlocks.MANGROVE_TOILET.get());
        this.toilet(ModBlocks.CHERRY_TOILET.get());
        this.toilet(ModBlocks.BAMBOO_TOILET.get());
        this.toilet(ModBlocks.CRIMSON_TOILET.get());
        this.toilet(ModBlocks.WARPED_TOILET.get());

        this.bath(ModBlocks.OAK_BATH.get());
        this.bath(ModBlocks.SPRUCE_BATH.get());
        this.bath(ModBlocks.BIRCH_BATH.get());
        this.bath(ModBlocks.JUNGLE_BATH.get());
        this.bath(ModBlocks.ACACIA_BATH.get());
        this.bath(ModBlocks.DARK_OAK_BATH.get());
        this.bath(ModBlocks.MANGROVE_BATH.get());
        this.bath(ModBlocks.CHERRY_BATH.get());
        this.bath(ModBlocks.BAMBOO_BATH.get());
        this.bath(ModBlocks.CRIMSON_BATH.get());
        this.bath(ModBlocks.WARPED_BATH.get());

        this.sofa(ModBlocks.WHITE_SOFA.get());
        this.sofa(ModBlocks.LIGHT_GREY_SOFA.get());
        this.sofa(ModBlocks.GREY_SOFA.get());
        this.sofa(ModBlocks.BLACK_SOFA.get());
        this.sofa(ModBlocks.BROWN_SOFA.get());
        this.sofa(ModBlocks.RED_SOFA.get());
        this.sofa(ModBlocks.ORANGE_SOFA.get());
        this.sofa(ModBlocks.YELLOW_SOFA.get());
        this.sofa(ModBlocks.LIME_SOFA.get());
        this.sofa(ModBlocks.GREEN_SOFA.get());
        this.sofa(ModBlocks.CYAN_SOFA.get());
        this.sofa(ModBlocks.LIGHT_BLUE_SOFA.get());
        this.sofa(ModBlocks.BLUE_SOFA.get());
        this.sofa(ModBlocks.PURPLE_SOFA.get());
        this.sofa(ModBlocks.MAGENTA_SOFA.get());
        this.sofa(ModBlocks.PINK_SOFA.get());

        this.chair(ModBlocks.OAK_CHAIR.get());
        this.chair(ModBlocks.SPRUCE_CHAIR.get());
        this.chair(ModBlocks.BIRCH_CHAIR.get());
        this.chair(ModBlocks.JUNGLE_CHAIR.get());
        this.chair(ModBlocks.ACACIA_CHAIR.get());
        this.chair(ModBlocks.DARK_OAK_CHAIR.get());
        this.chair(ModBlocks.MANGROVE_CHAIR.get());
        this.chair(ModBlocks.CHERRY_CHAIR.get());
        this.chair(ModBlocks.BAMBOO_CHAIR.get());
        this.chair(ModBlocks.CRIMSON_CHAIR.get());
        this.chair(ModBlocks.WARPED_CHAIR.get());

        this.stool(ModBlocks.WHITE_STOOL.get());
        this.stool(ModBlocks.LIGHT_GREY_STOOL.get());
        this.stool(ModBlocks.GREY_STOOL.get());
        this.stool(ModBlocks.BLACK_STOOL.get());
        this.stool(ModBlocks.BROWN_STOOL.get());
        this.stool(ModBlocks.RED_STOOL.get());
        this.stool(ModBlocks.ORANGE_STOOL.get());
        this.stool(ModBlocks.YELLOW_STOOL.get());
        this.stool(ModBlocks.LIME_STOOL.get());
        this.stool(ModBlocks.GREEN_STOOL.get());
        this.stool(ModBlocks.CYAN_STOOL.get());
        this.stool(ModBlocks.LIGHT_BLUE_STOOL.get());
        this.stool(ModBlocks.BLUE_STOOL.get());
        this.stool(ModBlocks.PURPLE_STOOL.get());
        this.stool(ModBlocks.MAGENTA_STOOL.get());
        this.stool(ModBlocks.PINK_STOOL.get());

        this.table(ModBlocks.OAK_TABLE.get());
        this.table(ModBlocks.SPRUCE_TABLE.get());
        this.table(ModBlocks.BIRCH_TABLE.get());
        this.table(ModBlocks.JUNGLE_TABLE.get());
        this.table(ModBlocks.ACACIA_TABLE.get());
        this.table(ModBlocks.DARK_OAK_TABLE.get());
        this.table(ModBlocks.MANGROVE_TABLE.get());
        this.table(ModBlocks.CHERRY_TABLE.get());
        this.table(ModBlocks.BAMBOO_TABLE.get());
        this.table(ModBlocks.CRIMSON_TABLE.get());
        this.table(ModBlocks.WARPED_TABLE.get());


        this.desk(ModBlocks.OAK_DESK.get());
        this.desk(ModBlocks.SPRUCE_DESK.get());
        this.desk(ModBlocks.BIRCH_DESK.get());
        this.desk(ModBlocks.JUNGLE_DESK.get());
        this.desk(ModBlocks.ACACIA_DESK.get());
        this.desk(ModBlocks.DARK_OAK_DESK.get());
        this.desk(ModBlocks.MANGROVE_DESK.get());
        this.desk(ModBlocks.CHERRY_DESK.get());
        this.desk(ModBlocks.BAMBOO_DESK.get());
        this.desk(ModBlocks.CRIMSON_DESK.get());
        this.desk(ModBlocks.WARPED_DESK.get());

        this.deskCabinet(ModBlocks.OAK_DESK_CABINET.get());
        this.deskCabinet(ModBlocks.SPRUCE_DESK_CABINET.get());
        this.deskCabinet(ModBlocks.BIRCH_DESK_CABINET.get());
        this.deskCabinet(ModBlocks.JUNGLE_DESK_CABINET.get());
        this.deskCabinet(ModBlocks.ACACIA_DESK_CABINET.get());
        this.deskCabinet(ModBlocks.DARK_OAK_DESK_CABINET.get());
        this.deskCabinet(ModBlocks.MANGROVE_DESK_CABINET.get());
        this.deskCabinet(ModBlocks.CHERRY_DESK_CABINET.get());
        this.deskCabinet(ModBlocks.BAMBOO_DESK_CABINET.get());
        this.deskCabinet(ModBlocks.CRIMSON_DESK_CABINET.get());
        this.deskCabinet(ModBlocks.WARPED_DESK_CABINET.get() );



        this.coffeeTable(ModBlocks.OAK_COFFEE_TABLE.get());
        this.coffeeTable(ModBlocks.SPRUCE_COFFEE_TABLE.get());
        this.coffeeTable(ModBlocks.BIRCH_COFFEE_TABLE.get());
        this.coffeeTable(ModBlocks.JUNGLE_COFFEE_TABLE.get());
        this.coffeeTable(ModBlocks.ACACIA_COFFEE_TABLE.get());
        this.coffeeTable(ModBlocks.DARK_OAK_COFFEE_TABLE.get());
        this.coffeeTable(ModBlocks.MANGROVE_COFFEE_TABLE.get());
        this.coffeeTable(ModBlocks.CHERRY_COFFEE_TABLE.get());
        this.coffeeTable(ModBlocks.BAMBOO_COFFEE_TABLE.get());
        this.coffeeTable(ModBlocks.CRIMSON_COFFEE_TABLE.get());
        this.coffeeTable(ModBlocks.WARPED_COFFEE_TABLE.get());


        this.bedsideCabinet(ModBlocks.OAK_BEDSIDE.get());
        this.bedsideCabinet(ModBlocks.SPRUCE_BEDSIDE.get());
        this.bedsideCabinet(ModBlocks.BIRCH_BEDSIDE.get());
        this.bedsideCabinet(ModBlocks.JUNGLE_BEDSIDE.get());
        this.bedsideCabinet(ModBlocks.ACACIA_BEDSIDE.get());
        this.bedsideCabinet(ModBlocks.DARK_OAK_BEDSIDE.get());
        this.bedsideCabinet(ModBlocks.MANGROVE_BEDSIDE.get());
        this.bedsideCabinet(ModBlocks.CHERRY_BEDSIDE.get());
        this.bedsideCabinet(ModBlocks.BAMBOO_BEDSIDE.get());
        this.bedsideCabinet(ModBlocks.CRIMSON_BEDSIDE.get());
        this.bedsideCabinet(ModBlocks.WARPED_BEDSIDE.get());

        this.lamp(ModBlocks.WHITE_LAMP.get());
        this.lamp(ModBlocks.LIGHT_GRAY_LAMP.get());
        this.lamp(ModBlocks.GRAY_LAMP.get());
        this.lamp(ModBlocks.BLACK_LAMP.get());
        this.lamp(ModBlocks.BROWN_LAMP.get());
        this.lamp(ModBlocks.RED_LAMP.get());
        this.lamp(ModBlocks.ORANGE_LAMP.get());
        this.lamp(ModBlocks.YELLOW_LAMP.get());
        this.lamp(ModBlocks.LIME_LAMP.get());
        this.lamp(ModBlocks.GREEN_LAMP.get());
        this.lamp(ModBlocks.CYAN_LAMP.get());
        this.lamp(ModBlocks.LIGHT_BLUE_LAMP.get());
        this.lamp(ModBlocks.BLUE_LAMP.get());
        this.lamp(ModBlocks.PURPLE_LAMP.get());
        this.lamp(ModBlocks.MAGENTA_LAMP.get());
        this.lamp(ModBlocks.PINK_LAMP.get());

        this.digitalClock(ModBlocks.WHITE_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.LIGHT_GRAY_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.GRAY_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.BLACK_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.BROWN_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.RED_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.ORANGE_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.YELLOW_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.LIME_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.GREEN_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.CYAN_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.LIGHT_BLUE_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.BLUE_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.PURPLE_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.MAGENTA_DIGITAL_CLOCK.get());
        this.digitalClock(ModBlocks.PINK_DIGITAL_CLOCK.get());

        this.woodenClock(ModBlocks.OAK_CLOCK.get());
        this.woodenClock(ModBlocks.SPRUCE_CLOCK.get());
        this.woodenClock(ModBlocks.BIRCH_CLOCK.get());
        this.woodenClock(ModBlocks.JUNGLE_CLOCK.get());
        this.woodenClock(ModBlocks.ACACIA_CLOCK.get());
        this.woodenClock(ModBlocks.DARK_OAK_CLOCK.get());
        this.woodenClock(ModBlocks.MANGROVE_CLOCK.get());
        this.woodenClock(ModBlocks.CHERRY_CLOCK.get());
        this.woodenClock(ModBlocks.BAMBOO_CLOCK.get());
        this.woodenClock(ModBlocks.CRIMSON_CLOCK.get());
        this.woodenClock(ModBlocks.WARPED_CLOCK.get());

        this.shelf(ModBlocks.OAK_SHELF.get());
        this.shelf(ModBlocks.SPRUCE_SHELF.get());
        this.shelf(ModBlocks.BIRCH_SHELF.get());
        this.shelf(ModBlocks.JUNGLE_SHELF.get());
        this.shelf(ModBlocks.ACACIA_SHELF.get());
        this.shelf(ModBlocks.DARK_OAK_SHELF.get());
        this.shelf(ModBlocks.MANGROVE_SHELF.get());
        this.shelf(ModBlocks.CHERRY_SHELF.get());
        this.shelf(ModBlocks.BAMBOO_SHELF.get());
        this.shelf(ModBlocks.CRIMSON_SHELF.get());
        this.shelf(ModBlocks.WARPED_SHELF.get());

        this.bench(ModBlocks.OAK_PARK_BENCH.get());
        this.bench(ModBlocks.SPRUCE_PARK_BENCH.get());
        this.bench(ModBlocks.BIRCH_PARK_BENCH.get());
        this.bench(ModBlocks.JUNGLE_PARK_BENCH.get());
        this.bench(ModBlocks.ACACIA_PARK_BENCH.get());
        this.bench(ModBlocks.DARK_OAK_PARK_BENCH.get());
        this.bench(ModBlocks.MANGROVE_PARK_BENCH.get());
        this.bench(ModBlocks.CHERRY_PARK_BENCH.get());
        this.bench(ModBlocks.BAMBOO_PARK_BENCH.get());
        this.bench(ModBlocks.CRIMSON_PARK_BENCH.get());
        this.bench(ModBlocks.WARPED_PARK_BENCH.get());

        this.stonePath(ModBlocks.STONE_PATH.get());
        this.stonePath(ModBlocks.ANDESITE_PATH.get());
        this.stonePath(ModBlocks.GRANITE_PATH.get());
        this.stonePath(ModBlocks.DIORITE_PATH.get());
        this.stonePath(ModBlocks.DEEPSLATE_PATH.get());

        this.crate(ModBlocks.OAK_CRATE.get());
        this.crate(ModBlocks.SPRUCE_CRATE.get());
        this.crate(ModBlocks.BIRCH_CRATE.get());
        this.crate(ModBlocks.JUNGLE_CRATE.get());
        this.crate(ModBlocks.ACACIA_CRATE.get());
        this.crate(ModBlocks.DARK_OAK_CRATE.get());
        this.crate(ModBlocks.MANGROVE_CRATE.get());
        this.crate(ModBlocks.CHERRY_CRATE.get());
        this.crate(ModBlocks.BAMBOO_CRATE.get());
        this.crate(ModBlocks.CRIMSON_CRATE.get());
        this.crate(ModBlocks.WARPED_CRATE.get());

        this.glassTecque(ModBlocks.OAK_GLASS_TECQUE.get());
        this.glassTecque(ModBlocks.SPRUCE_GLASS_TECQUE.get());
        this.glassTecque(ModBlocks.BIRCH_GLASS_TECQUE.get());
        this.glassTecque(ModBlocks.JUNGLE_GLASS_TECQUE.get());
        this.glassTecque(ModBlocks.ACACIA_GLASS_TECQUE.get());
        this.glassTecque(ModBlocks.DARK_OAK_GLASS_TECQUE.get());
        this.glassTecque(ModBlocks.MANGROVE_GLASS_TECQUE.get());
        this.glassTecque(ModBlocks.CHERRY_GLASS_TECQUE.get());
        this.glassTecque(ModBlocks.BAMBOO_GLASS_TECQUE.get());
        this.glassTecque(ModBlocks.CRIMSON_GLASS_TECQUE.get());
        this.glassTecque(ModBlocks.WARPED_GLASS_TECQUE.get());

        this.officeChair(ModBlocks.WHITE_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.LIGHT_GRAY_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.GRAY_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.BLACK_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.BROWN_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.RED_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.ORANGE_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.YELLOW_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.LIME_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.GREEN_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.CYAN_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.LIGHT_BLUE_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.BLUE_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.PURPLE_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.MAGENTA_OFFICE_CHAIR.get());
        this.officeChair(ModBlocks.PINK_OFFICE_CHAIR.get());

        this.calendar(ModBlocks.WHITE_CALENDAR.get());
        this.calendar(ModBlocks.LIGHT_GRAY_CALENDAR.get());
        this.calendar(ModBlocks.GRAY_CALENDAR.get());
        this.calendar(ModBlocks.BLACK_CALENDAR.get());
        this.calendar(ModBlocks.BROWN_CALENDAR.get());
        this.calendar(ModBlocks.RED_CALENDAR.get());
        this.calendar(ModBlocks.ORANGE_CALENDAR.get());
        this.calendar(ModBlocks.YELLOW_CALENDAR.get());
        this.calendar(ModBlocks.LIME_CALENDAR.get());
        this.calendar(ModBlocks.GREEN_CALENDAR.get());
        this.calendar(ModBlocks.CYAN_CALENDAR.get());
        this.calendar(ModBlocks.LIGHT_BLUE_CALENDAR.get());
        this.calendar(ModBlocks.BLUE_CALENDAR.get());
        this.calendar(ModBlocks.PURPLE_CALENDAR.get());
        this.calendar(ModBlocks.MAGENTA_CALENDAR.get());
        this.calendar(ModBlocks.PINK_CALENDAR.get());

    }


    protected void woodenKitchenCounter(KitchenCounterBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"))
                .put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_kitchen_counter"));

        ResourceLocation defaultModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_counter_default")), Optional.of("_default"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation leftCornerModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_counter_left_corner")), Optional.of("_left_corner"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation rightCornerModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_counter_right_corner")), Optional.of("_right_corner"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation leftInvModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_counter_left_corner_inverted")), Optional.of("_left_corner_inverted"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation rightInvModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_counter_right_corner_inverted")), Optional.of("_right_corner_inverted"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, KitchenCounterBlock.TYPE)
                        .select(Direction.NORTH, KitchenCounterBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.SOUTH, KitchenCounterBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.EAST, KitchenCounterBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.WEST, KitchenCounterBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.NORTH, KitchenCounterBlock.Type.LEFT_CORNER, Variant.variant().with(VariantProperties.MODEL, leftCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, KitchenCounterBlock.Type.LEFT_CORNER, Variant.variant().with(VariantProperties.MODEL, leftCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, KitchenCounterBlock.Type.LEFT_CORNER, Variant.variant().with(VariantProperties.MODEL, leftCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, KitchenCounterBlock.Type.LEFT_CORNER, Variant.variant().with(VariantProperties.MODEL, leftCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, KitchenCounterBlock.Type.RIGHT_CORNER, Variant.variant().with(VariantProperties.MODEL, rightCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, KitchenCounterBlock.Type.RIGHT_CORNER, Variant.variant().with(VariantProperties.MODEL, rightCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, KitchenCounterBlock.Type.RIGHT_CORNER, Variant.variant().with(VariantProperties.MODEL, rightCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, KitchenCounterBlock.Type.RIGHT_CORNER, Variant.variant().with(VariantProperties.MODEL, rightCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, KitchenCounterBlock.Type.LEFT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, leftInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, KitchenCounterBlock.Type.LEFT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, leftInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, KitchenCounterBlock.Type.LEFT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, leftInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, KitchenCounterBlock.Type.LEFT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, leftInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, KitchenCounterBlock.Type.RIGHT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, rightInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, KitchenCounterBlock.Type.RIGHT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, rightInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, KitchenCounterBlock.Type.RIGHT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, rightInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, KitchenCounterBlock.Type.RIGHT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, rightInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));




        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, defaultModel);
    }

    protected void coloredKitchenCounter(KitchenCounterBlock block) {
        DyeColor color = block.getColor();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + color.getName() + "_concrete"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/" + color.getName() + "_kitchen_counter"));

        ResourceLocation defaultModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_counter_default")), Optional.of("_default"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation leftCornerModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_counter_left_corner")), Optional.of("_left_corner"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation rightCornerModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_counter_right_corner")), Optional.of("_right_corner"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation leftInvModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_counter_left_corner_inverted")), Optional.of("_left_corner_inverted"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation rightInvModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_counter_right_corner_inverted")), Optional.of("_right_corner_inverted"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, KitchenCounterBlock.TYPE)
                .select(Direction.NORTH, KitchenCounterBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, KitchenCounterBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, KitchenCounterBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, KitchenCounterBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, KitchenCounterBlock.Type.LEFT_CORNER, Variant.variant().with(VariantProperties.MODEL, leftCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, KitchenCounterBlock.Type.LEFT_CORNER, Variant.variant().with(VariantProperties.MODEL, leftCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, KitchenCounterBlock.Type.LEFT_CORNER, Variant.variant().with(VariantProperties.MODEL, leftCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, KitchenCounterBlock.Type.LEFT_CORNER, Variant.variant().with(VariantProperties.MODEL, leftCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, KitchenCounterBlock.Type.RIGHT_CORNER, Variant.variant().with(VariantProperties.MODEL, rightCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, KitchenCounterBlock.Type.RIGHT_CORNER, Variant.variant().with(VariantProperties.MODEL, rightCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, KitchenCounterBlock.Type.RIGHT_CORNER, Variant.variant().with(VariantProperties.MODEL, rightCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, KitchenCounterBlock.Type.RIGHT_CORNER, Variant.variant().with(VariantProperties.MODEL, rightCornerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, KitchenCounterBlock.Type.LEFT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, leftInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, KitchenCounterBlock.Type.LEFT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, leftInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, KitchenCounterBlock.Type.LEFT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, leftInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, KitchenCounterBlock.Type.LEFT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, leftInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, KitchenCounterBlock.Type.RIGHT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, rightInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, KitchenCounterBlock.Type.RIGHT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, rightInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, KitchenCounterBlock.Type.RIGHT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, rightInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, KitchenCounterBlock.Type.RIGHT_CORNER_INVERTED, Variant.variant().with(VariantProperties.MODEL, rightInvModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));


        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, defaultModel);

    }

    protected void woodenKitchenDrawer(KitchenDrawerBlock block){
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+type.name()+"_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+type.name()+"_kitchen_drawer"));
        ResourceLocation closedModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_drawer_closed")),
                Optional.of("_closed"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation openModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_drawer_open")),
                Optional.of("_open"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, KitchenDrawerBlock.OPEN)
                .select(Direction.NORTH, false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, closedModel);
    }

    protected void coloredKitchenDrawer(KitchenDrawerBlock block){
        DyeColor color = block.getColor();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+color.getName()+"_concrete"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+color.getName()+"_kitchen_drawer"));
        ResourceLocation closedModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_drawer_closed")),
                Optional.of("_closed"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation openModel = new ModelTemplate(Optional.of(Constants.id("block/kitchen_drawer_open")),
                Optional.of("_open"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, KitchenDrawerBlock.OPEN)
                .select(Direction.NORTH, false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, closedModel);
    }

    protected void woodenKitchenSink(KitchenSinkBlock block) {
       WoodType type = block.getWoodType();
       TextureMapping textures = new TextureMapping();
       textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+type.name()+"_planks"));
       textures.put(TextureSlot.TEXTURE, Constants.id("block/"+type.name()+"_kitchen_sink"));
       ModelTemplate template = getModel(Constants.id("block/kitchen_sink"));
       ResourceLocation model  = template.create(block, textures, modelConsumer);
       PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
               .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
               .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
               .select(Direction.EAST, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
               .select(Direction.WEST, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

       blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    protected void coloredKitchenSink(KitchenSinkBlock block) {
        DyeColor color = block.getColor();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+color.getName()+"_concrete"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+color.getName()+"_kitchen_sink"));
        ModelTemplate template = getModel(Constants.id("block/kitchen_sink"));
        ResourceLocation model  = template.create(block, textures, modelConsumer);
        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }


    protected void woodenOven(OvenBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+type.name()+"_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+type.name()+"_kitchen_oven"));
        ResourceLocation closedModel = new ModelTemplate(Optional.of(Constants.id("block/oven_closed")),
                Optional.of("_closed"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation openModel = new ModelTemplate(Optional.of(Constants.id("block/oven_open")),
                Optional.of("_open"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, OvenBlock.OPEN)
                .select(Direction.NORTH,false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH,false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH,true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH,true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, closedModel);
    }

    protected void coloredOven(OvenBlock block) {
        DyeColor color = block.getColor();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+color.getName()+"_concrete"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+color.getName()+"_kitchen_oven"));
        ResourceLocation closedModel = new ModelTemplate(Optional.of(Constants.id("block/oven_closed")),
                Optional.of("_closed"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation openModel = new ModelTemplate(Optional.of(Constants.id("block/oven_open")),
                Optional.of("_open"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, OvenBlock.OPEN)
                .select(Direction.NORTH,false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH,false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,false, Variant.variant().with(VariantProperties.MODEL, closedModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH,true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH,true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,true, Variant.variant().with(VariantProperties.MODEL, openModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, closedModel);
    }


    protected void woodenKitchenCabinet(CabinetBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+type.name()+"_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+type.name()+"_kitchen_cabinet"));

        ResourceLocation closedModelLeft = new ModelTemplate(Optional.of(Constants.id("block/cabinet_closed_left")),
                Optional.of("_closed_left"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation openModelLeft = new ModelTemplate(Optional.of(Constants.id("block/cabinet_open_left")),
                Optional.of("_open_left"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);

        ResourceLocation closedModelRight = new ModelTemplate(Optional.of(Constants.id("block/cabinet_closed_right")),
                Optional.of("_closed_right"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation openModelRight = new ModelTemplate(Optional.of(Constants.id("block/cabinet_open_right")),
                Optional.of("_open_right"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);


        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, CabinetBlock.OPEN, CabinetBlock.HANDLE)
                .select(Direction.NORTH, false, DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, closedModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, false,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, closedModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, false,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, closedModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, false,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, closedModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, true,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, openModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, true,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, openModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, true,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, openModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, true,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, openModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, false, DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, closedModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, false,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, closedModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, false,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, closedModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, false,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, closedModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, true,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, openModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, true,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, openModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, true,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, openModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, true,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, openModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, closedModelLeft);
    }

    protected void coloredKitchenCabinet(CabinetBlock block) {
        DyeColor color = block.getColor();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+color.getName()+"_concrete"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+color.getName()+"_kitchen_cabinet"));

        ResourceLocation closedModelLeft = new ModelTemplate(Optional.of(Constants.id("block/cabinet_closed_left")),
                Optional.of("_closed_left"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation openModelLeft = new ModelTemplate(Optional.of(Constants.id("block/cabinet_open_left")),
                Optional.of("_open_left"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);

        ResourceLocation closedModelRight = new ModelTemplate(Optional.of(Constants.id("block/cabinet_closed_right")),
                Optional.of("_closed_right"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation openModelRight = new ModelTemplate(Optional.of(Constants.id("block/cabinet_open_right")),
                Optional.of("_open_right"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);


        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, CabinetBlock.OPEN, CabinetBlock.HANDLE)
                .select(Direction.NORTH, false, DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, closedModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, false,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, closedModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, false,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, closedModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, false,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, closedModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, true,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, openModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, true,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, openModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, true,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, openModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, true,DoorHingeSide.LEFT, Variant.variant().with(VariantProperties.MODEL, openModelLeft).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, false, DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, closedModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, false,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, closedModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, false,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, closedModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, false,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, closedModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, true,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, openModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, true,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, openModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, true,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, openModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, true,DoorHingeSide.RIGHT, Variant.variant().with(VariantProperties.MODEL, openModelRight).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, closedModelLeft);
    }


    protected void fridge(FridgeBlock block) {
        MetalType type = block.getType();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/gray_concrete"))
                .put(TextureSlot.TEXTURE, Constants.id("block/fridge_" + type.getName()));

        ResourceLocation topModel = new ModelTemplate(Optional.of(Constants.id("block/fridge_top")), Optional.of("_top"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation bottomModel = new ModelTemplate(Optional.of(Constants.id("block/fridge_bottom")), Optional.of("_bottom"),TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation model = new ModelTemplate(Optional.of(Constants.id("block/fridge")), Optional.empty(), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, FridgeBlock.MODEL_TYPE)
                .select(Direction.NORTH, FRIDGE, Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH,FRIDGE, Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST,FRIDGE,  Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST,FRIDGE,  Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, FREEZER, Variant.variant().with(VariantProperties.MODEL, topModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH,FREEZER, Variant.variant().with(VariantProperties.MODEL, topModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST,FREEZER,  Variant.variant().with(VariantProperties.MODEL, topModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST,FREEZER,  Variant.variant().with(VariantProperties.MODEL, topModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    protected void microwave(MicrowaveBlock block) {
        MetalType type = block.getType();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, Constants.id(type.getName()))
                .put(TextureSlot.TEXTURE, Constants.id("block/microwave_" + type.getName()));

        ModelTemplate template = getModel(Constants.id("block/microwave"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);

    }


    protected void toaster(ToasterBlock block) {
        MetalType type = block.getType();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, Constants.id(type.getName()))
                .put(TextureSlot.TEXTURE, Constants.id("block/toaster_" + type.getName()));

        ModelTemplate template = getModel(Constants.id("block/toaster"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);

    }

    protected void cuttingBoard(CuttingBoardBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"))
                .put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_cutting_board"));

        ModelTemplate template = getModel(Constants.id("block/cutting_board"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    protected void jar(JarBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"))
                .put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_jar"));

        ModelTemplate template = getModel(Constants.id("block/jar"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    protected void basin(BasinBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"))
                .put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_basin"));

        ModelTemplate template = getModel(Constants.id("block/basin"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    protected void toilet(ToiletBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"))
                .put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_toilet"));

        ModelTemplate template = getModel(Constants.id("block/toilet"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    protected void bath(BathBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_bath"));

        ResourceLocation modelHead = new ModelTemplate(Optional.of(Constants.id("block/bath_head")), Optional.of("_head"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation modelBottom = new ModelTemplate(Optional.of(Constants.id("block/bath_bottom")), Optional.of("_bottom"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation model = new ModelTemplate(Optional.of(Constants.id("block/bath")), Optional.empty(), TextureSlot.PARTICLE, TextureSlot.TEXTURE).create(block,textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, BathBlock.PART)
                .select(Direction.NORTH, HEAD, Variant.variant().with(VariantProperties.MODEL, modelHead).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, HEAD, Variant.variant().with(VariantProperties.MODEL, modelHead).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, HEAD, Variant.variant().with(VariantProperties.MODEL, modelHead).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, HEAD, Variant.variant().with(VariantProperties.MODEL, modelHead).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, BOTTOM, Variant.variant().with(VariantProperties.MODEL, modelBottom).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, BOTTOM, Variant.variant().with(VariantProperties.MODEL, modelBottom).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, BOTTOM, Variant.variant().with(VariantProperties.MODEL, modelBottom).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, BOTTOM, Variant.variant().with(VariantProperties.MODEL, modelBottom).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    protected void sofa(SofaBlock block) {
        DyeColor color = block.getColor();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + color.getName() + "_concrete"))
                .put(TextureSlot.TEXTURE, Constants.id("block/" + color.getName() + "_sofa"));

        ResourceLocation singleModel = new ModelTemplate(Optional.of(Constants.id("block/sofa_single")), Optional.of("_single"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation leftModel = new ModelTemplate(Optional.of(Constants.id("block/sofa_left")), Optional.of("_left"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation rightModel = new ModelTemplate(Optional.of(Constants.id("block/sofa_right")), Optional.of("_right"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation middleModel = new ModelTemplate(Optional.of(Constants.id("block/sofa_middle")), Optional.of("_middle"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation cornerLeftModel = new ModelTemplate(Optional.of(Constants.id("block/sofa_corner_left")), Optional.of("_corner_left"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation cornerRightModel = new ModelTemplate(Optional.of(Constants.id("block/sofa_corner_right")), Optional.of("_corner_right"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, SofaBlock.TYPE)
                .select(Direction.NORTH, SofaBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, SofaBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, SofaBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, SofaBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, SofaBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, SofaBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, SofaBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, SofaBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, SofaBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, SofaBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, SofaBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, SofaBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, SofaBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, SofaBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, SofaBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, SofaBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, SofaBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, SofaBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, SofaBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, SofaBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, SofaBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, SofaBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, SofaBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, SofaBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));

        registerItemModel(block, singleModel);

    }


    protected void chair(ChairBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"))
                .put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_chair"));

        ModelTemplate template = getModel(Constants.id("block/chair"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    protected void stool(StoolBlock block) {
        DyeColor color = block.getColor();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + color.getName() + "_wool"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/" + color.getName() + "_stool"));
        ModelTemplate template = getModel(Constants.id("block/stool"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                        .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }


    protected void table(TableBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_table"));

        ResourceLocation defaultModel = new ModelTemplate(Optional.of(Constants.id("block/table_default")), Optional.of("_default"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation leftModel = new ModelTemplate(Optional.of(Constants.id("block/table_left")), Optional.of("_left"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation rightModel = new ModelTemplate(Optional.of(Constants.id("block/table_right")), Optional.of("_right"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation middleModel = new ModelTemplate(Optional.of(Constants.id("block/table_middle")), Optional.of("_middle"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation middleTopModel = new ModelTemplate(Optional.of(Constants.id("block/table_middle_top")), Optional.of("_middle_top"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation middleBottomModel = new ModelTemplate(Optional.of(Constants.id("block/table_middle_bottom")), Optional.of("_middle_bottom"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation centerModel = new ModelTemplate(Optional.of(Constants.id("block/table_center")), Optional.of("_center"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation cornerLeftModel = new ModelTemplate(Optional.of(Constants.id("block/table_corner_left")), Optional.of("_corner_left"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation cornerRightModel = new ModelTemplate(Optional.of(Constants.id("block/table_corner_right")), Optional.of("_corner_right"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation leftAltModel = new ModelTemplate(Optional.of(Constants.id("block/table_left_alt")), Optional.of("_left_alt"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation rightAltModel = new ModelTemplate(Optional.of(Constants.id("block/table_right_alt")), Optional.of("_right_alt"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation middleAltModel = new ModelTemplate(Optional.of(Constants.id("block/table_middle_alt")), Optional.of("_middle_alt"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation middleTopAltModel = new ModelTemplate(Optional.of(Constants.id("block/table_middle_top_alt")), Optional.of("_middle_top_alt"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation middleBottomAltModel = new ModelTemplate(Optional.of(Constants.id("block/table_middle_bottom_alt")), Optional.of("_middle_bottom_alt"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation cornerLeftAltModel = new ModelTemplate(Optional.of(Constants.id("block/table_corner_left_alt")), Optional.of("_corner_left_alt"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation cornerRightAltModel = new ModelTemplate(Optional.of(Constants.id("block/table_corner_right_alt")), Optional.of("_corner_right_alt"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, TableBlock.TYPE)
                .select(Direction.NORTH, TableBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, TableBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, TableBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, TableBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, TableBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, TableBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, TableBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, TableBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, TableBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, TableBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, TableBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, TableBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, TableBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, TableBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, TableBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, TableBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, TableBlock.Type.MIDDLE_TOP, Variant.variant().with(VariantProperties.MODEL, middleTopModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, TableBlock.Type.MIDDLE_TOP, Variant.variant().with(VariantProperties.MODEL, middleTopModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, TableBlock.Type.MIDDLE_TOP, Variant.variant().with(VariantProperties.MODEL, middleTopAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, TableBlock.Type.MIDDLE_TOP, Variant.variant().with(VariantProperties.MODEL, middleTopAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, TableBlock.Type.MIDDLE_BOTTOM, Variant.variant().with(VariantProperties.MODEL, middleBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, TableBlock.Type.MIDDLE_BOTTOM, Variant.variant().with(VariantProperties.MODEL, middleBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, TableBlock.Type.MIDDLE_BOTTOM, Variant.variant().with(VariantProperties.MODEL, middleBottomAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, TableBlock.Type.MIDDLE_BOTTOM, Variant.variant().with(VariantProperties.MODEL, middleBottomAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, TableBlock.Type.CENTER, Variant.variant().with(VariantProperties.MODEL, centerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, TableBlock.Type.CENTER, Variant.variant().with(VariantProperties.MODEL, centerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, TableBlock.Type.CENTER, Variant.variant().with(VariantProperties.MODEL, centerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, TableBlock.Type.CENTER, Variant.variant().with(VariantProperties.MODEL, centerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, TableBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, TableBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, TableBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, TableBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, TableBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, TableBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, TableBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, TableBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightAltModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));


        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, defaultModel);
    }


    protected void desk(DeskBlock block)  {
     WoodType type = block.getWoodType();
     TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_desk"));

        ResourceLocation singleModel = new ModelTemplate(Optional.of(Constants.id("block/desk_single")), Optional.of("_single"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation leftModel = new ModelTemplate(Optional.of(Constants.id("block/desk_left")), Optional.of("_left"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation rightModel = new ModelTemplate(Optional.of(Constants.id("block/desk_right")), Optional.of("_right"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation middleModel = new ModelTemplate(Optional.of(Constants.id("block/desk_middle")), Optional.of("_middle"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, DeskBlock.TYPE)
                .select(Direction.NORTH, DeskBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, DeskBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, DeskBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, DeskBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, DeskBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, DeskBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, DeskBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, DeskBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, DeskBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, DeskBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, DeskBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, DeskBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, DeskBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, DeskBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, DeskBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, DeskBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, singleModel);

    }


    protected void deskCabinet(DeskCabinetBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_desk_drawer"));

        ResourceLocation singleModel = new ModelTemplate(Optional.of(Constants.id("block/desk_cabinet_single_closed")), Optional.of("_single_closed"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation leftModel = new ModelTemplate(Optional.of(Constants.id("block/desk_cabinet_left_closed")), Optional.of("_left_closed"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation rightModel = new ModelTemplate(Optional.of(Constants.id("block/desk_cabinet_right_closed")), Optional.of("_right_closed"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);
        ResourceLocation middleModel = new ModelTemplate(Optional.of(Constants.id("block/desk_cabinet_middle_closed")), Optional.of("_middle_closed"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, DeskBlock.TYPE)
                .select(Direction.NORTH, DeskBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, DeskBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, DeskBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, DeskBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, DeskBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, DeskBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, DeskBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, DeskBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, DeskBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, DeskBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, DeskBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, DeskBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, DeskBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, DeskBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, DeskBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, DeskBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, singleModel);
    }

    protected void coffeeTable(CoffeeTableBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_coffee_table"));

        ResourceLocation defaultModel = new ModelTemplate(Optional.of(Constants.id("block/coffee_table_default")), Optional.of("_default"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation leftModel = new ModelTemplate(Optional.of(Constants.id("block/coffee_table_left")), Optional.of("_left"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation rightModel = new ModelTemplate(Optional.of(Constants.id("block/coffee_table_right")), Optional.of("_right"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation middleModel = new ModelTemplate(Optional.of(Constants.id("block/coffee_table_middle")), Optional.of("_middle"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation middleTopModel = new ModelTemplate(Optional.of(Constants.id("block/coffee_table_middle_top")), Optional.of("_middle_top"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation middleBottomModel = new ModelTemplate(Optional.of(Constants.id("block/coffee_table_middle_bottom")), Optional.of("_middle_bottom"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation centerModel = new ModelTemplate(Optional.of(Constants.id("block/coffee_table_center")), Optional.of("_center"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation cornerLeftModel = new ModelTemplate(Optional.of(Constants.id("block/coffee_table_corner_left")), Optional.of("_corner_left"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);
        ResourceLocation cornerRightModel = new ModelTemplate(Optional.of(Constants.id("block/coffee_table_corner_right")), Optional.of("_corner_right"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block,textures,modelConsumer);


        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, CoffeeTableBlock.TYPE)
                .select(Direction.NORTH, CoffeeTableBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, CoffeeTableBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, CoffeeTableBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, CoffeeTableBlock.Type.DEFAULT, Variant.variant().with(VariantProperties.MODEL, defaultModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, CoffeeTableBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, CoffeeTableBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, CoffeeTableBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, CoffeeTableBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, CoffeeTableBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, CoffeeTableBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, CoffeeTableBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, CoffeeTableBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, CoffeeTableBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, CoffeeTableBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, CoffeeTableBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, CoffeeTableBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, CoffeeTableBlock.Type.MIDDLE_TOP, Variant.variant().with(VariantProperties.MODEL, middleTopModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, CoffeeTableBlock.Type.MIDDLE_TOP, Variant.variant().with(VariantProperties.MODEL, middleTopModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, CoffeeTableBlock.Type.MIDDLE_TOP, Variant.variant().with(VariantProperties.MODEL, middleTopModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, CoffeeTableBlock.Type.MIDDLE_TOP, Variant.variant().with(VariantProperties.MODEL, middleTopModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, CoffeeTableBlock.Type.MIDDLE_BOTTOM, Variant.variant().with(VariantProperties.MODEL, middleBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, CoffeeTableBlock.Type.MIDDLE_BOTTOM, Variant.variant().with(VariantProperties.MODEL, middleBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, CoffeeTableBlock.Type.MIDDLE_BOTTOM, Variant.variant().with(VariantProperties.MODEL, middleBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, CoffeeTableBlock.Type.MIDDLE_BOTTOM, Variant.variant().with(VariantProperties.MODEL, middleBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, CoffeeTableBlock.Type.CENTER, Variant.variant().with(VariantProperties.MODEL, centerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, CoffeeTableBlock.Type.CENTER, Variant.variant().with(VariantProperties.MODEL, centerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, CoffeeTableBlock.Type.CENTER, Variant.variant().with(VariantProperties.MODEL, centerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, CoffeeTableBlock.Type.CENTER, Variant.variant().with(VariantProperties.MODEL, centerModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, CoffeeTableBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, CoffeeTableBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, CoffeeTableBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, CoffeeTableBlock.Type.CORNER_LEFT, Variant.variant().with(VariantProperties.MODEL, cornerLeftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, CoffeeTableBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, CoffeeTableBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, CoffeeTableBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, CoffeeTableBlock.Type.CORNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, cornerRightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));


        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, defaultModel);
    }



    protected void bedsideCabinet(BedsideCabinetBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"))
                .put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_bedside_cabinet"));

        ModelTemplate template = getModel(Constants.id("block/bedside_cabinet"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    protected void lamp(LampBlock block) {
        DyeColor color = block.getColor();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + color.getName() + "_wool"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/" + color.getName() + "_lamp"));
        ResourceLocation singleOffModel = new ModelTemplate(Optional.of(Constants.id("block/lamp_single_off")), Optional.of("_single_off"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation singleOnModel = new ModelTemplate(Optional.of(Constants.id("block/lamp_single_on")), Optional.of("_single_on"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation bottomModel = new ModelTemplate(Optional.of(Constants.id("block/lamp_bottom")), Optional.of("_bottom"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation middleModel = new ModelTemplate(Optional.of(Constants.id("block/lamp_middle")), Optional.of("_middle"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation topOffModel = new ModelTemplate(Optional.of(Constants.id("block/lamp_top_off")), Optional.of("_top_off"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation topOnModel = new ModelTemplate(Optional.of(Constants.id("block/lamp_top_on")), Optional.of("_top_on"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation wallOffModel = new ModelTemplate(Optional.of(Constants.id("block/lamp_wall_off")), Optional.of("_wall_off"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation wallOnModel = new ModelTemplate(Optional.of(Constants.id("block/lamp_wall_on")), Optional.of("_wall_on"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);
        ResourceLocation wallBottomModel = new ModelTemplate(Optional.of(Constants.id("block/lamp_wall_bottom")), Optional.of("_wall_bottom"), TextureSlot.TEXTURE, TextureSlot.PARTICLE).create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING,LampBlock.POWERED, LampBlock.TYPE)
                        .select(Direction.NORTH, false, LampBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, false, LampBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, false, LampBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, false, LampBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, true, LampBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, true, LampBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, true, LampBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, true, LampBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, false, LampBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, false, LampBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, false, LampBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, false, LampBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, false, LampBlock.Type.BOTTOM, Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, false, LampBlock.Type.BOTTOM, Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, false, LampBlock.Type.BOTTOM, Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, false, LampBlock.Type.BOTTOM, Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, true, LampBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, true, LampBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, true, LampBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, true, LampBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, true, LampBlock.Type.BOTTOM, Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, true, LampBlock.Type.BOTTOM, Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, true, LampBlock.Type.BOTTOM, Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, true, LampBlock.Type.BOTTOM, Variant.variant().with(VariantProperties.MODEL, bottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, false, LampBlock.Type.TOP, Variant.variant().with(VariantProperties.MODEL, topOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, false, LampBlock.Type.TOP, Variant.variant().with(VariantProperties.MODEL, topOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, false, LampBlock.Type.TOP, Variant.variant().with(VariantProperties.MODEL, topOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, false, LampBlock.Type.TOP, Variant.variant().with(VariantProperties.MODEL, topOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, true, LampBlock.Type.TOP, Variant.variant().with(VariantProperties.MODEL, topOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, true, LampBlock.Type.TOP, Variant.variant().with(VariantProperties.MODEL, topOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, true, LampBlock.Type.TOP, Variant.variant().with(VariantProperties.MODEL, topOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, true, LampBlock.Type.TOP, Variant.variant().with(VariantProperties.MODEL, topOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, false, LampBlock.Type.WALL, Variant.variant().with(VariantProperties.MODEL, wallOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, false, LampBlock.Type.WALL, Variant.variant().with(VariantProperties.MODEL, wallOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, false, LampBlock.Type.WALL, Variant.variant().with(VariantProperties.MODEL, wallOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, false, LampBlock.Type.WALL, Variant.variant().with(VariantProperties.MODEL, wallOffModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, true, LampBlock.Type.WALL, Variant.variant().with(VariantProperties.MODEL, wallOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, true, LampBlock.Type.WALL, Variant.variant().with(VariantProperties.MODEL, wallOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, true, LampBlock.Type.WALL, Variant.variant().with(VariantProperties.MODEL, wallOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, true, LampBlock.Type.WALL, Variant.variant().with(VariantProperties.MODEL, wallOnModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, false, LampBlock.Type.WALL_BOTTOM, Variant.variant().with(VariantProperties.MODEL, wallBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, false, LampBlock.Type.WALL_BOTTOM, Variant.variant().with(VariantProperties.MODEL, wallBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, false, LampBlock.Type.WALL_BOTTOM, Variant.variant().with(VariantProperties.MODEL, wallBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, false, LampBlock.Type.WALL_BOTTOM, Variant.variant().with(VariantProperties.MODEL, wallBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.NORTH, true, LampBlock.Type.WALL_BOTTOM, Variant.variant().with(VariantProperties.MODEL, wallBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, true, LampBlock.Type.WALL_BOTTOM, Variant.variant().with(VariantProperties.MODEL, wallBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.EAST, true, LampBlock.Type.WALL_BOTTOM, Variant.variant().with(VariantProperties.MODEL, wallBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, true, LampBlock.Type.WALL_BOTTOM, Variant.variant().with(VariantProperties.MODEL, wallBottomModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));





        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, singleOffModel);

    }

    protected void digitalClock(DigitalClockBlock block) {
        DyeColor color = block.getDyeColor();
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+ color.getName() + "_concrete"))
                .put(TextureSlot.TEXTURE, Constants.id("block/" + color.getName() + "_digital_clock"));

        ModelTemplate template = getModel(Constants.id("block/digital_clock"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }


    private void woodenClock(WoodenClockBlock block) {
        WoodType type = block.getWoodType();

        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"))
                .put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_clock"));

        ModelTemplate template = getModel(Constants.id("block/wooden_clock"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        ModelTemplate itemTemplate = getModel(Constants.id("item/wooden_clock"));
        ResourceLocation itemModel = itemTemplate.create(ModelLocationUtils.getModelLocation(block.asItem()), textures, modelConsumer);


        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
       // registerItemModel(block, itemModel);
    }

    private void workbench(WorkbenchBlock block) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/oak_planks"))
                .put(TextureSlot.DOWN, Constants.id("block/" + block.name() + "_bottom"))
                .put(TextureSlot.UP, Constants.id("block/" + block.name() + "_top"))
                .put(TextureSlot.NORTH, Constants.id("block/" + block.name() + "_front"))
                .put(TextureSlot.SOUTH, Constants.id("block/" + block.name() + "_side"))
                .put(TextureSlot.EAST, Constants.id("block/" + block.name() + "_side"))
                .put(TextureSlot.WEST, Constants.id("block/" + block.name() + "_side"));
        ResourceLocation model = new ModelTemplate(Optional.of(ResourceLocation.withDefaultNamespace("block/cube")), Optional.empty(), TextureSlot.PARTICLE, TextureSlot.NORTH, TextureSlot.SOUTH, TextureSlot.EAST, TextureSlot.WEST, TextureSlot.UP, TextureSlot.DOWN).create(block, textures, modelConsumer);
        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block, Variant.variant().with(VariantProperties.MODEL, model)));

        registerItemModel(block, model);

    }

    private void shelf(ShelfBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/" + type.name() + "_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/" + type.name() + "_shelf"));

        ResourceLocation singleModel = new ModelTemplate(Optional.of(Constants.id("block/shelf_single")), Optional.of("_single"), TextureSlot.PARTICLE, TextureSlot.TEXTURE).create(block, textures, modelConsumer);
        ResourceLocation leftModel = new ModelTemplate(Optional.of(Constants.id("block/shelf_left")), Optional.of("_left"), TextureSlot.PARTICLE, TextureSlot.TEXTURE).create(block, textures, modelConsumer);
        ResourceLocation middleModel = new ModelTemplate(Optional.of(Constants.id("block/shelf_middle")), Optional.of("_middle"), TextureSlot.PARTICLE, TextureSlot.TEXTURE).create(block, textures, modelConsumer);
        ResourceLocation rightModel = new ModelTemplate(Optional.of(Constants.id("block/shelf_right")), Optional.of("_right"), TextureSlot.PARTICLE, TextureSlot.TEXTURE).create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, ShelfBlock.TYPE)
                .select(Direction.NORTH, ShelfBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, ShelfBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, ShelfBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, ShelfBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, ShelfBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, ShelfBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, ShelfBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, ShelfBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, ShelfBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, ShelfBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, ShelfBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, ShelfBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.NORTH, ShelfBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, ShelfBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, ShelfBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, ShelfBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));



        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, singleModel);
    }

        private void bench(ParkBenchBlock block) {
        WoodType type = block.getType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+type.name()+"_planks"));
        textures.put(TextureSlot.TEXTURE,Constants.id("block/"+type.name()+"_bench"));

            ResourceLocation singleModel = new ModelTemplate(Optional.of(Constants.id("block/park_bench_single")), Optional.of("_single"), TextureSlot.PARTICLE, TextureSlot.TEXTURE).create(block, textures, modelConsumer);
            ResourceLocation leftModel = new ModelTemplate(Optional.of(Constants.id("block/park_bench_left")), Optional.of("_left"), TextureSlot.PARTICLE, TextureSlot.TEXTURE).create(block, textures, modelConsumer);
            ResourceLocation middleModel = new ModelTemplate(Optional.of(Constants.id("block/park_bench_middle")), Optional.of("_middle"), TextureSlot.PARTICLE, TextureSlot.TEXTURE).create(block, textures, modelConsumer);
            ResourceLocation rightModel = new ModelTemplate(Optional.of(Constants.id("block/park_bench_right")), Optional.of("_right"), TextureSlot.PARTICLE, TextureSlot.TEXTURE).create(block, textures, modelConsumer);

            PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, ParkBenchBlock.TYPE)
                    .select(Direction.NORTH, ParkBenchBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                    .select(Direction.SOUTH, ParkBenchBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                    .select(Direction.EAST, ParkBenchBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                    .select(Direction.WEST, ParkBenchBlock.Type.SINGLE, Variant.variant().with(VariantProperties.MODEL, singleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                    .select(Direction.NORTH, ParkBenchBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                    .select(Direction.SOUTH, ParkBenchBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                    .select(Direction.EAST, ParkBenchBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                    .select(Direction.WEST, ParkBenchBlock.Type.LEFT, Variant.variant().with(VariantProperties.MODEL, leftModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                    .select(Direction.NORTH, ParkBenchBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                    .select(Direction.SOUTH, ParkBenchBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                    .select(Direction.EAST, ParkBenchBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                    .select(Direction.WEST, ParkBenchBlock.Type.MIDDLE, Variant.variant().with(VariantProperties.MODEL, middleModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                    .select(Direction.NORTH, ParkBenchBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                    .select(Direction.SOUTH, ParkBenchBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                    .select(Direction.EAST, ParkBenchBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                    .select(Direction.WEST, ParkBenchBlock.Type.RIGHT, Variant.variant().with(VariantProperties.MODEL, rightModel).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));



            blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, singleModel);
    }


    private void stonePath(PathBlock block) {
        StoneType type = block.getType();

        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+type.getName()));
        textures.put(TextureSlot.TEXTURE, ResourceLocation.withDefaultNamespace("block/"+type.getName()));

        ModelTemplate template = getModel(Constants.id("block/stone_path0"));
        ResourceLocation model = template.create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, PathBlock.WATERLOGGED)
                .select(Direction.NORTH,false, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH,false, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,false, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,false, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))

                .select(Direction.NORTH,true, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH,true, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,true, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,true, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));


        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    private void crate(CrateBlock block) {
        WoodType type = block.getType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+type.name()+"_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+type.name()+"_crate"));

        ModelTemplate template = getModel(Constants.id("block/crate"));
        ResourceLocation model = template.create(block, textures, modelConsumer);


        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));


        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    private void glassTecque(TecqueBlock block) {
        WoodType type = block.getWoodType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+type.name()+"_planks"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+type.name()+"_glass_tecque"));

        ModelTemplate template = getModel(Constants.id("block/glass_tecque"));
        ResourceLocation model = template.create(block, textures, modelConsumer);


        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST,  Variant.variant().with(VariantProperties.MODEL, model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    private void officeChair(OfficeChairBlock block) {
        DyeColor color = block.getColor();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+color.getName()+"_wool"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+color.getName()+"_office_chair"));


        ResourceLocation officeChairBase = new ModelTemplate(Optional.of(Constants.id("block/office_chair_base")),Optional.of("_base"), TextureSlot.PARTICLE,TextureSlot.TEXTURE).create(block,textures,modelConsumer);
        ResourceLocation officeChairTop = new ModelTemplate(Optional.of(Constants.id("block/office_chair_top")),Optional.of("_top"), TextureSlot.PARTICLE,TextureSlot.TEXTURE).create(block,textures,modelConsumer);
        ResourceLocation officeChair = new ModelTemplate(Optional.of(Constants.id("block/office_chair")), Optional.empty(), TextureSlot.PARTICLE, TextureSlot.TEXTURE).create(block, textures, modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL, officeChairBase).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL, officeChairBase).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, Variant.variant().with(VariantProperties.MODEL, officeChairBase).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, Variant.variant().with(VariantProperties.MODEL, officeChairBase).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, officeChair);
    }


    private void trashCan(TrashCanBlock block) {
        MetalType type = block.getType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/gray_concrete"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+type.getName()+"_trash_can"));

        ModelTemplate template = getModel(Constants.id("block/trash_can"));
        ResourceLocation model = template.create(block,textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);

    }

    private void stove(StoveBlock block) {
        MetalType type = block.getType();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace(""));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+type.getName()+"_stove"));

        ModelTemplate template = getModel(Constants.id("block/stove"));
        ResourceLocation model = template.create(block,textures,modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block, model);
    }

    private void pan(PanBlock block) {
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/iron_block"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/pan"));

        ModelTemplate template = getModel(Constants.id("block/pan"));
        ResourceLocation model = template.create(block,textures,this.modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));
        registerItemModel(block,model);

    }

    private void calendar(CalendarBlock block) {
        DyeColor color = block.getColor();
        TextureMapping textures = new TextureMapping();
        textures.put(TextureSlot.PARTICLE, ResourceLocation.withDefaultNamespace("block/"+color.getName()+"_concrete"));
        textures.put(TextureSlot.TEXTURE, Constants.id("block/"+color.getName()+"_calendar"));

        ModelTemplate template = getModel(Constants.id("block/calendar"));
        ResourceLocation model = template.create(block, textures, this.modelConsumer);

        PropertyDispatch dispatch = PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                .select(Direction.EAST, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, Variant.variant().with(VariantProperties.MODEL,model).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));

        registerItemModel(block, model);
        blockStateConsumer.accept(MultiVariantGenerator.multiVariant(block).with(dispatch));

    }


    private static ModelTemplate getModel(ResourceLocation model) {
        return new ModelTemplate(Optional.of(model), Optional.empty(), TextureSlot.TEXTURE, TextureSlot.PARTICLE);
    }

    protected void registerItemModel(Item item, ResourceLocation parent, ResourceLocation texture) {
        ResourceLocation itemModel = ModelLocationUtils.getModelLocation(item);
        modelConsumer.accept(itemModel, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", parent.toString());

            JsonObject textures = new JsonObject();
            textures.addProperty("layer0", texture.toString());
            json.add("textures", textures);

            return json;
        });
    }

    protected void registerItemModel(Item item, ResourceLocation parentModel) {
        ResourceLocation itemModel = ModelLocationUtils.getModelLocation(item);
        modelConsumer.accept(itemModel, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", parentModel.toString());
            return json;
        });
    }

    protected void registerItemModel(Block block, ResourceLocation parentModel) {
        registerItemModel(block.asItem(), parentModel);
    }

}