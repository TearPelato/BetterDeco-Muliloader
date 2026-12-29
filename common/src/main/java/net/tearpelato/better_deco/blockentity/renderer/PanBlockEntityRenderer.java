package net.tearpelato.better_deco.blockentity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.AABB;
import net.tearpelato.better_deco.blockentity.PanBlockEntity;

public class PanBlockEntityRenderer implements BlockEntityRenderer<PanBlockEntity> {
    private final ItemRenderer items;

    public PanBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.items = context.getItemRenderer();
    }

    @Override
    public void render(PanBlockEntity pan, float partialTick, PoseStack pose, MultiBufferSource buffer, int light, int overlay) {
        pose.pushPose();
        pose.translate(0.5, -13.75 / 16.0, 0.5);
        pose.mulPose(Axis.XP.rotationDegrees(90));
        pose.scale(0.4F, 0.4F, 0.4F);
        items.renderStatic(pan.getItem(), ItemDisplayContext.FIXED, light, overlay, pose, buffer, pan.getLevel(), 0);
        pose.popPose();
    }

    @Override
    public boolean shouldRenderOffScreen(PanBlockEntity blockEntity) {
        return true;
    }

    public AABB getRenderBoundingBox(PanBlockEntity pan) {
        BlockPos pos = pan.getBlockPos();
        return new AABB(pos).expandTowards(0, -1, 0);
    }
}