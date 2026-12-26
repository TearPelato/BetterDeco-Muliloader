package net.tearpelato.better_deco.network.message;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.tearpelato.better_deco.Constants;

public record SeatKeyPayload() implements CustomPacketPayload {
    public static final SeatKeyPayload INSTANCE = new SeatKeyPayload();
    public static final Type<SeatKeyPayload> TYPE =
            new Type<>(Constants.id("toilet_key"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SeatKeyPayload> CODEC =
            StreamCodec.unit(INSTANCE);

    @Override
    public Type<SeatKeyPayload> type() { return TYPE; }

}