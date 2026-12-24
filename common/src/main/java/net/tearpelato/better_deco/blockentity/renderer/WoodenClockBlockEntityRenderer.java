package net.tearpelato.better_deco.blockentity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.Level;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.block.WoodenClockBlock;
import net.tearpelato.better_deco.blockentity.WoodenClockBlockEntity;

public class WoodenClockBlockEntityRenderer implements BlockEntityRenderer<WoodenClockBlockEntity> {
    public WoodenClockBlockEntityRenderer(BlockEntityRendererProvider.Context ctx) {}

    @Override
    public void render(WoodenClockBlockEntity be, float v, PoseStack poseStack, MultiBufferSource buffers, int light, int overlay) {
        Level level = be.getLevel();
        if (level == null || !(be.getBlockState().getBlock() instanceof WoodenClockBlock block)) return;

        long time = level.getDayTime();
        float hourAngle = Math.floorMod(time + 6000, 12000L) / 12000f * 360f;
        float minuteAngle = Math.floorMod(time, 1000L) / 1000f * 360f;
        TextureAtlasSprite sprite = Minecraft.getInstance()
                .getTextureAtlas(InventoryMenu.BLOCK_ATLAS)
                .apply(Constants.id("block/" + block.getWoodType().name() + "_clock"));
        VertexConsumer consumer = buffers.getBuffer(RenderType.entityCutoutNoCull(InventoryMenu.BLOCK_ATLAS));

        poseStack.pushPose();
        Direction facing = be.getBlockState().getValue(WoodenClockBlock.DIRECTION);
        poseStack.translate(0.5f, 0.5f, 0.5f);
        poseStack.mulPose(Axis.YP.rotationDegrees(- facing.toYRot()));
        poseStack.translate(-0.5f, -0.5f, -0.5f);

        drawHand(poseStack, consumer, sprite, hourAngle, 3, 14.9f, 10, 6, 10.5f, 7.5f, light, overlay);
        drawHand(poseStack, consumer, sprite, minuteAngle, 5, 14.8f, 8, 8, 8.5f, 10.5f, light, overlay);
        poseStack.popPose();
    }

    private void drawHand(PoseStack poseStack, VertexConsumer consumer, TextureAtlasSprite sprite,
                          float angle, float length, float z,
                          float u0, float v0, float u1, float v1, int light, int overlay) {
        poseStack.pushPose();
        poseStack.translate(8 / 16f, 8 / 16f, z / 16f);
        poseStack.mulPose(Axis.ZP.rotationDegrees(angle));
        PoseStack.Pose pose = poseStack.last();

        float x = 0.5f / 16f;
        float bottom = -1 / 16f;
        float top = (length - 1) / 16f;

        vertex(consumer, pose, x, top, sprite.getU(u0 / 16), sprite.getV(v0 / 16), light, overlay);
        vertex(consumer, pose, x, bottom, sprite.getU(u0 / 16), sprite.getV(v1 / 16), light, overlay);
        vertex(consumer, pose, -x, bottom, sprite.getU(u1 / 16), sprite.getV(v1 / 16), light, overlay);
        vertex(consumer, pose, -x, top, sprite.getU(u1 / 16), sprite.getV(v0 / 16), light, overlay);
        poseStack.popPose();
    }

    private void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y,
                        float u, float v, int light, int overlay) {
        consumer.addVertex(pose, x, y, 0)
                .setColor(-1)
                .setUv(u, v)
                .setOverlay(overlay)
                .setLight(light)
                .setNormal(pose, 0, 0, -1);
    }
}
