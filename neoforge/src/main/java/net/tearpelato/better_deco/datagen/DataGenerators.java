package net.tearpelato.better_deco.datagen;

import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.craftcorelib.api.datagen.CraftCoreModelGenerator;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        var registries = event.registries();

        CommonBlockTagProvider blockTagProvider = event.addProvider(output-> new CommonBlockTagProvider(output, registries));
        event.addProvider(output-> new CraftCoreModelGenerator(output, Constants.MOD_ID).add(CommonModelsProvider::new).add(CommonItemModelsGenerator::new));
        event.addProvider(output-> new CommonItemTagProvider(output,registries));

    }

    @SubscribeEvent
    public static void registerDatapack(GatherDataRegistryEntriesEvent event) {
            event.recipe(CommonRecipeProvider::new)
                 .advancement(CommonAdvancementsProvider::new)
                 .lootTable(new LootTableProvider.SubProviderEntry(NeoForgeBlockLootTableProvider::new, LootContextParamSets.BLOCK));
    }
}
