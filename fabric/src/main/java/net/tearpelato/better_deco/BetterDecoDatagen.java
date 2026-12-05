package net.tearpelato.better_deco;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.tearpelato.craftcorelib.api.datagen.CraftCoreModelGenerator;
import net.tearpelato.better_deco.datagen.*;

public class BetterDecoDatagen implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(CommonBlockTagProvider::new);
        pack.addProvider((FabricDataGenerator.Pack.Factory<CraftCoreModelGenerator>) output ->
                new CraftCoreModelGenerator(output, Constants.MOD_ID)
                        .add(CommonModelsProvider::new)
                        .add(CommonItemModelsGenerator::new));
        pack.addProvider(CommonItemTagProvider::new);
        pack.addProvider(FabricRecipesProvider::new);
        pack.addProvider(FabricAdvancementsProvider::new);

    }

}
