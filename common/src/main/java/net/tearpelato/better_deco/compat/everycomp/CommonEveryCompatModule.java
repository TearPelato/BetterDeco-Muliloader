package net.tearpelato.better_deco.compat.everycomp;

import net.mehvahdjukaar.every_compat.ECRegistry;
import net.mehvahdjukaar.every_compat.api.PaletteStrategies;
import net.mehvahdjukaar.every_compat.api.SimpleEntrySet;
import net.mehvahdjukaar.every_compat.modules.EveryCompatModule;
import net.mehvahdjukaar.moonlight.api.resources.RecipeTemplate;
import net.mehvahdjukaar.moonlight.api.resources.recipe.BlockTypeSwapIngredient;
import net.mehvahdjukaar.moonlight.api.set.BlockType;
import net.mehvahdjukaar.moonlight.api.set.wood.VanillaWoodTypes;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.block.*;
import net.tearpelato.better_deco.creative_tabs.BundledTabs;
import net.tearpelato.better_deco.recipe.CountedIngredient;
import net.tearpelato.better_deco.recipe.WorkbenchRecipe;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.better_deco.registries.ModBlocks;
import net.tearpelato.better_deco.registries.ModBundledTabs;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class CommonEveryCompatModule extends EveryCompatModule {

    public final SimpleEntrySet<WoodType, Block> kitchenCounter;
    public final SimpleEntrySet<WoodType, Block> kitchenDrawer;
    public final SimpleEntrySet<WoodType, Block> kitchenOven;
    public final SimpleEntrySet<WoodType, Block> kitchenSink;
    public final SimpleEntrySet<WoodType, Block> kitchenCabinet;
    public final SimpleEntrySet<WoodType, Block> cuttingBoard;
    public final SimpleEntrySet<WoodType, Block> jar;


    public final SimpleEntrySet<WoodType, Block> chair;
    public final SimpleEntrySet<WoodType, Block> table;
    public final SimpleEntrySet<WoodType, Block> desk;
    public final SimpleEntrySet<WoodType, Block> deskCabinet;
    public final SimpleEntrySet<WoodType, Block> bedsideCabinet;
    public final SimpleEntrySet<WoodType, Block> woodenClock;
    public final SimpleEntrySet<WoodType, Block> coffeeTable;
    public final SimpleEntrySet<WoodType, Block> crate;
    public final SimpleEntrySet<WoodType, Block> parkBench;
    public final SimpleEntrySet<WoodType, Block> toilet;
    public final SimpleEntrySet<WoodType, Block> basin;
    public final SimpleEntrySet<WoodType, BathBlock> bath;
    public final SimpleEntrySet<WoodType, Block> shelf;
    public final SimpleEntrySet<WoodType, Block> tecque;


    private static CommonEveryCompatModule INSTANCE;

    public CommonEveryCompatModule() {
        super(Constants.MOD_ID, "bd");
        INSTANCE = this;

        kitchenCounter = SimpleEntrySet.builder(WoodType.class, "kitchen_counter",
                        getModBlock("oak_kitchen_counter"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new KitchenCounterBlock(w.toVanillaOrOak(),addWoodProp(w,p.strength(2.0f))))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTexture(modRes("block/oak_kitchen_counter"), PaletteStrategies.PLANKS_STANDARD)
                .noTab()
                .build();

        kitchenDrawer = SimpleEntrySet.builder(WoodType.class, "kitchen_drawer",
                        getModBlock("oak_kitchen_drawer"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new KitchenDrawerBlock(w.toVanillaOrOak(), p.strength(2.0f).sound(SoundType.WOOD).noOcclusion()))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addNonAnimatedTextureM(modRes("block/oak_kitchen_drawer"), modRes("block/oak_kitchen_drawer_m"))
                .addTile(ModBlockEntities.CUSTOM_KITCHEN_DRAWER_BE)
                .noTab()
                .build();

        kitchenOven = SimpleEntrySet.builder(WoodType.class, "oven",
                        getModBlock("oak_oven"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new OvenBlock(w.toVanillaOrOak(),p))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addNonAnimatedTextureM(modRes("block/oak_kitchen_oven"),modRes("block/oak_kitchen_oven_m"))
                .addTile(ModBlockEntities.OVEN)
                .noTab()
                .build();

        kitchenSink = SimpleEntrySet.builder(WoodType.class, "sink",
                        getModBlock("oak_sink"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new KitchenSinkBlock(w.toVanillaOrOak(),p.strength(2.0f).sound(SoundType.WOOD).noOcclusion()))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addNonAnimatedTextureM(modRes("block/oak_kitchen_sink"), modRes("block/oak_kitchen_sink_m"))
                .addTile(ModBlockEntities.KITCHEN_SINK)
                .noTab()
                .build();

        kitchenCabinet = SimpleEntrySet.builder(WoodType.class, "kitchen_cabinet",
                        getModBlock("oak_kitchen_cabinet"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new CabinetBlock(w.toVanillaOrOak(),p.strength(2.0f).sound(SoundType.WOOD).noOcclusion()))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addNonAnimatedTextureM(modRes("block/oak_kitchen_cabinet"), modRes("block/oak_kitchen_cabinet_m"))
                .addTile(ModBlockEntities.CUSTOM_CABINET_BE)
                .noTab()
                .build();

        cuttingBoard = SimpleEntrySet.builder(WoodType.class, "cutting_board",
                        getModBlock("oak_cutting_board"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new CuttingBoardBlock(w.toVanillaOrOak(),p.strength(2.5f)))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTexture(modRes("block/oak_cutting_board"), PaletteStrategies.PLANKS_STANDARD)
                .addTile(ModBlockEntities.CUTTING_BOARD)
                .noTab()
                .build();

        jar = SimpleEntrySet.builder(WoodType.class, "jar",
                        getModBlock("oak_jar"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new JarBlock(w.toVanillaOrOak(),p.strength(1.0F)))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addNonAnimatedTextureM(modRes("block/oak_jar"), modRes("block/oak_jar_m"))
                .addTile(ModBlockEntities.JAR)
                .noTab()
                .build();



        desk = SimpleEntrySet.builder(WoodType.class, "desk",
                        getModBlock("oak_desk"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new DeskBlock(w.toVanillaOrOak(),p))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTexture(modRes("block/oak_desk"), PaletteStrategies.PLANKS_STANDARD)
                .noTab()
                .build();

        deskCabinet = SimpleEntrySet.builder(WoodType.class, "desk_cabinet",
                        getModBlock("oak_desk_cabinet"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new DeskCabinetBlock(w.toVanillaOrOak(),p))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addNonAnimatedTextureM(modRes("block/oak_desk_drawer"), modRes("block/oak_desk_drawer_m"))
                .addTile(ModBlockEntities.DESK_CABINET)
                .noTab()
                .build();

        bedsideCabinet = SimpleEntrySet.builder(WoodType.class, "bedside",
                       getModBlock("oak_bedside"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new BedsideCabinetBlock(w.toVanillaOrOak(),p.strength(2.0f).sound(SoundType.WOOD).noOcclusion()))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addNonAnimatedTextureM(modRes("block/oak_bedside_cabinet"), modRes("block/oak_bedside_cabinet_m"))
                .addTile(ModBlockEntities.BEDSIDE_CABINET)
                .noTab()
                .build();


        chair = SimpleEntrySet.builder(WoodType.class, "chair",
                        getModBlock("oak_chair"),
                        ()-> VanillaWoodTypes.OAK,
                        (w,p)-> new ChairBlock(w.toVanillaOrOak(),addWoodProp(w,p.strength(2.0f))))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTexture(modRes("block/oak_chair"), PaletteStrategies.PLANKS_STANDARD)
                .noTab()
                .build();

        table = SimpleEntrySet.builder(WoodType.class, "table",
                        getModBlock("oak_table"),
                        ()-> VanillaWoodTypes.OAK,
                        (w,p)-> new TableBlock(w.toVanillaOrOak(), p.strength(2f).sound(SoundType.WOOD)))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTexture(modRes("block/oak_table"), PaletteStrategies.PLANKS_STANDARD)
                .noTab()
                .build();

        woodenClock = SimpleEntrySet.builder(WoodType.class, "clock",
                        getModBlock("oak_clock"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new WoodenClockBlock(w.toVanillaOrOak(),p.strength(2.0f).sound(SoundType.WOOD).sound(SoundType.WOOD)))
                .copyParentDrop()
                .copyParentDrop()
                .defaultRecipe()
                .addNonAnimatedTextureM(modRes("block/oak_clock"), modRes("block/oak_clock_m"))
                .addTile(ModBlockEntities.WOODEN_CLOCK)
                .noTab()
                .build();

        crate = SimpleEntrySet.builder(WoodType.class, "storage_crate",
                        getModBlock("oak_storage_crate"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new CrateBlock(w.toVanillaOrOak(),p.strength(2.0f).sound(SoundType.WOOD).noOcclusion()))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTexture(modRes("block/oak_crate"), PaletteStrategies.PLANKS_STANDARD)
                .addTile(ModBlockEntities.STORAGE_CRATE)
                .noTab()
                .build();

        parkBench = SimpleEntrySet.builder(WoodType.class, "park_bench",
                        getModBlock("oak_park_bench"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new ParkBenchBlock(w.toVanillaOrOak(),p.strength(2.5f)))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addNonAnimatedTextureM(modRes("block/oak_bench"), modRes("block/oak_bench_m"))
                .noTab()
                .build();

        coffeeTable = SimpleEntrySet.builder(WoodType.class, "coffee_table",
                        getModBlock("oak_coffee_table"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new CoffeeTableBlock(w.toVanillaOrOak(),p.strength(2f).sound(SoundType.WOOD)))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addNonAnimatedTextureM(modRes("block/oak_coffee_table"), modRes("block/oak_coffee_table_m"))
                .noTab()
                .build();

        toilet = SimpleEntrySet.builder(WoodType.class, "toilet",
                        getModBlock("oak_toilet"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new ToiletBlock(w.toVanillaOrOak(),p.strength(2.0f).sound(SoundType.WOOD)))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTile(ModBlockEntities.TOILET)
                .addNonAnimatedTextureM(modRes("block/oak_toilet"), modRes("block/oak_toilet_m"))
                .noTab()
                .build();


        basin = SimpleEntrySet.builder(WoodType.class, "basin",
                        getModBlock("oak_basin"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new BasinBlock(w.toVanillaOrOak(),p.strength(2.0f).sound(SoundType.WOOD)))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTile(ModBlockEntities.BASIN)
                .addNonAnimatedTextureM(modRes("block/oak_basin"), modRes("block/oak_basin_m"))
                .noTab()
                .build();

        bath = SimpleEntrySet.builder(WoodType.class, "bath",
                        ModBlocks.OAK_BATH,
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new BathBlock(w.toVanillaOrOak(),p.strength(2.0f).sound(SoundType.WOOD)))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTile(ModBlockEntities.BATH)
                .addNonAnimatedTextureM(modRes("block/oak_bath"), modRes("block/oak_bath_m"))
                .noTab()
                .build();

        shelf = SimpleEntrySet.builder(WoodType.class, "shelf",
                        getModBlock("oak_shelf"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new ShelfBlock(w.toVanillaOrOak(),p.sound(SoundType.WOOD).strength(2.0f).sound(SoundType.WOOD)))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTile(ModBlockEntities.SHELF_BE)
                .addTexture(modRes("block/oak_shelf"), PaletteStrategies.PLANKS_STANDARD)
                .noTab()
                .build();

        tecque = SimpleEntrySet.builder(WoodType.class, "glass_tecque",
                        getModBlock("oak_glass_tecque"),
                        () -> VanillaWoodTypes.OAK,
                        (w,p) -> new TecqueBlock(w.toVanillaOrOak(), p.strength(3f).noOcclusion()))
                .setProperties(w -> BlockBehaviour.Properties.of())
                .copyParentDrop()
                .defaultRecipe()
                .addTile(ModBlockEntities.GLASS_TECQUE)
                .addNonAnimatedTextureM(modRes("block/oak_glass_tecque"), modRes("block/oak_glass_tecque_m"))
                .noTab()
                .build();


        //General
        this.addEntry(chair);
        this.addEntry(table);
        this.addEntry(coffeeTable);

        //Kitchen
        this.addEntry(kitchenCounter);
        this.addEntry(kitchenDrawer);
        this.addEntry(kitchenOven);
        this.addEntry(kitchenSink);
        this.addEntry(kitchenCabinet);
        this.addEntry(cuttingBoard);
        this.addEntry(jar);

        //Office and Bedroom
        this.addEntry(bedsideCabinet);
        this.addEntry(desk);
        this.addEntry(deskCabinet);
        this.addEntry(woodenClock);
        this.addEntry(shelf);
        this.addEntry(tecque);

        //Bath
        this.addEntry(basin);
        this.addEntry(toilet);
        this.addEntry(bath);

        //Outdoor
        this.addEntry(crate);
        this.addEntry(parkBench);



    }

    public static class EveryCompatCreativeTabRegister {

        public static final BundledTabs EVERYCOMPAT_TAB = ModBundledTabs.register(
                BundledTabs.builder()
                        .icon(()-> ECRegistry.ALL_WOODS.get().getDefaultInstance())
                        .title(Component.translatable("bundled_tab.everycompat"))
                        .displayItems((parameters, output) -> {
                            CommonEveryCompatModule module = getModuleInstance();

                            if (module != null) {
                                module.getEntries().forEach(entry -> {
                                    if (entry instanceof SimpleEntrySet<?, ?> entrySet) {
                                        entrySet.blocks.values().forEach(block -> {
                                            output.accept(block.asItem());
                                        });
                                    }
                                });
                            }


                        })
                        .build()
        );


        private static CommonEveryCompatModule getModuleInstance() {
            return CommonEveryCompatModule.INSTANCE;
        }

        public static void register() {
            EVERYCOMPAT_TAB.getClass();
        }
    }

    public static CommonEveryCompatModule getModuleInstance() {
        return INSTANCE;
    }

    public static BlockBehaviour.Properties addWoodProp(WoodType w, BlockBehaviour.Properties p) {
        if (w.canBurn()) p.ignitedByLava();
        return addWoodPropNoFire(w, p);
    }

    public static BlockBehaviour.Properties addWoodPropNoFire(WoodType w, BlockBehaviour.Properties p) {
        p.mapColor(w.planks.defaultMapColor()).sound(w.getSound()).instrument(NoteBlockInstrument.BASS);
        return p;
    }


    @Override
    public void onModSetup() {
        super.onModSetup();

        RecipeTemplate.register(WorkbenchRecipe.class, (old, from, to)-> {
            List<CountedIngredient> newIngredients = convertCountedIngredients(old.getMaterials(), from, to);
            ItemStackTemplate originalResult = old.getResultTemplate();
            ItemStackTemplate newResult = RecipeTemplate.convertResult(originalResult, from, to);
            if (newResult == null) {
                throw new UnsupportedOperationException("Failed to convert recipe result");
            } else {
                NonNullList<CountedIngredient> ingredients = NonNullList.of(CountedIngredient.of(Ingredient.of(Items.AIR),1), newIngredients.toArray(CountedIngredient[]::new));
                return new WorkbenchRecipe(ingredients, newResult, old.showNotification());
            }

        });

    }


    private static <R extends Recipe<?>, T extends BlockType> @NotNull List<CountedIngredient> convertCountedIngredients(
            NonNullList<CountedIngredient> or, T from, T to) {

        List<CountedIngredient> newList = new ArrayList<>();
        for (CountedIngredient si : or) {
            if (si.ingredient().isEmpty()) {
                newList.add(si);
            } else {
                newList.add(CountedIngredient.of(
                        BlockTypeSwapIngredient.create(si.ingredient(), from, to),
                        si.count()));
            }
        }
        return newList;
    }

}