package net.tearpelato.better_deco.client.model;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.tearpelato.better_deco.Constants;

public final class ModModels {
    public static ResourceLocation officeChairTop(DyeColor color) {
        return Constants.id("block/" + color.getName() + "_office_chair_top");
    }
    private ModModels() {}
}
