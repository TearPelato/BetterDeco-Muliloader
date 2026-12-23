package net.tearpelato.better_deco.blockentity.util;

import net.liukrast.blocknet.api.setting.LabeledEnum;
import net.minecraft.network.chat.Component;

public enum ClockFormat implements LabeledEnum {
    H24("h24"),
    H12("h12");


    public final String name;

    ClockFormat(String name) {
        this.name = name;
    }

    @Override
    public Component getLabel() {
        return Component.translatable("better_deco.clock_format."+this.name);
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
