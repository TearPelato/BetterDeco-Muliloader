package net.tearpelato.better_deco.network.message;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.tearpelato.better_deco.Constants;

import java.util.List;

public record SyncRecipesPayload(List<RecipeHolder<?>> recipes) implements CustomPacketPayload {
   public static final Type<SyncRecipesPayload> TYPE = new Type<>(Constants.id("sync_recipes"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncRecipesPayload> STREAM_CODEC = RecipeHolder.STREAM_CODEC.apply(ByteBufCodecs.list()).map(SyncRecipesPayload::new,SyncRecipesPayload::recipes);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
