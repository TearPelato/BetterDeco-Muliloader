package net.tearpelato.better_deco;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.tearpelato.better_deco.datagen.CommonItemModelsGenerator;
import net.tearpelato.better_deco.datagen.FabricLootTableProvider;
import net.tearpelato.craftcorelib.api.datagen.CraftCoreModelGenerator;

public class BetterDecoDatagen implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(net.tearpelato.better_deco.datagen.CommonBlockTagProvider::new);
        pack.addProvider((FabricDataGenerator.Pack.Factory<CraftCoreModelGenerator>) output ->
                new CraftCoreModelGenerator(output,Constants.MOD_ID).add(net.tearpelato.better_deco.datagen.CommonModelsProvider::new).add(CommonItemModelsGenerator::new));
        pack.addProvider(net.tearpelato.better_deco.datagen.CommonRecipeProvider.Runner::new);
        pack.addProvider(FabricLootTableProvider::new);
        pack.addProvider(net.tearpelato.better_deco.datagen.CommonAdvancementsProvider::new);
        pack.addProvider(net.tearpelato.better_deco.datagen.CommonItemTagProvider::new);
    }

}
