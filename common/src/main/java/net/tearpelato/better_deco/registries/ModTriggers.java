package net.tearpelato.better_deco.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.datagen.custom.SeatKeyTrigger;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;

public class ModTriggers {

    public static final ObjectRegistries<SeatKeyTrigger> SIT_KEY =
            ObjectRegistries.registerCustom(BuiltInRegistries.TRIGGER_TYPES, Constants.id("seat_key"), SeatKeyTrigger::new);


    public static void init(){}
}
