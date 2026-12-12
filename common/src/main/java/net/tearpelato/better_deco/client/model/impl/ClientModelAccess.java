package net.tearpelato.better_deco.client.model.impl;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Function;

public final class ClientModelAccess {
    private static Function<ResourceLocation, BakedModel> getter;

    public static void init(Function<ResourceLocation, BakedModel> g) {
        getter = g;
    }

    public static BakedModel get(ResourceLocation id) {
        return getter.apply(id);
    }
}