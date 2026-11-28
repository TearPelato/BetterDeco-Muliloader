package net.tearpelato.better_deco.registries;

import net.minecraft.sounds.SoundEvent;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;
import net.tearpelato.better_deco.Constants;

public class ModSounds {

    public static final ObjectRegistries<SoundEvent> FART = ObjectRegistries.registerSound(Constants.id("fart"),
           id-> ()-> SoundEvent.createVariableRangeEvent(id));
    public static void init() {}
}
