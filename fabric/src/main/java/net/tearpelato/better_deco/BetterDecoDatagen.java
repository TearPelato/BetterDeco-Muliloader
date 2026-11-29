package net.tearpelato.better_deco;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.tearpelato.better_deco.datagen.CommonRecipeProvider;
import net.tearpelato.better_deco.datagen.FabricBlockStateProvider;
import net.tearpelato.better_deco.datagen.FabricLootTableProvider;

public class BetterDecoDatagen implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(net.tearpelato.better_deco.datagen.CommonBlockTagProvider::new);
        FabricDataGenerator.Pack.Factory<FabricBlockStateProvider> factory =
                FabricBlockStateProvider::new;
        pack.addProvider(factory);
        pack.addProvider(CommonRecipeProvider::new);
        pack.addProvider(FabricLootTableProvider::new);
        pack.addProvider(net.tearpelato.better_deco.datagen.CommonAdvancementsProvider::new);
        pack.addProvider(net.tearpelato.better_deco.datagen.CommonItemTagProvider::new);
    }

}
