package net.tearpelato.better_deco.blockentity.renderer.camera;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.tearpelato.better_deco.ModConfigs;
import net.tearpelato.better_deco.blockentity.OfficeChairBlockEntity;
import net.tearpelato.better_deco.entity.custom.SeatEntity;

public final class OfficeChairCamera {

    private static float lastSwivel = Float.NaN;

    public static void tick(Minecraft mc) {
        LocalPlayer player = mc.player;
        if (player == null || mc.level == null
                || !(player.getVehicle() instanceof SeatEntity seat)
                || !(mc.level.getBlockEntity(seat.blockPosition()) instanceof OfficeChairBlockEntity be)) {
            return;
        }
        be.setLocalInput((float)(player.xxa * ModConfigs.rotationSpeedOfficeChair.get()));
    }

    public static void frame(Minecraft mc) {
        LocalPlayer player = mc.player;
        if (player == null || mc.level == null
                || !(player.getVehicle() instanceof SeatEntity seat)
                || !(mc.level.getBlockEntity(seat.blockPosition()) instanceof OfficeChairBlockEntity be)) {
            lastSwivel = Float.NaN;
            return;
        }

        float partial = mc.getTimer().getGameTimeDeltaPartialTick(false);
        float current = be.getRotation(partial);

        if (!Float.isNaN(lastSwivel)) {
            float delta = -Mth.wrapDegrees(current - lastSwivel);
            if (delta != 0f) {
                player.setYRot(player.getYRot() + delta);
                player.yRotO += delta;
                player.setYHeadRot(player.getYHeadRot() + delta);
                player.yHeadRotO += delta;
            }
        }
        lastSwivel = current;
    }

    private OfficeChairCamera() {}
}