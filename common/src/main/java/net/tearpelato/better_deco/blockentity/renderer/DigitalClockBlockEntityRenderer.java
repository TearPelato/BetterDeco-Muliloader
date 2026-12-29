package net.tearpelato.better_deco.blockentity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.tearpelato.better_deco.block.DigitalClockBlock;
import net.tearpelato.better_deco.blockentity.DigitalClockBlockEntity;

public class DigitalClockBlockEntityRenderer implements BlockEntityRenderer<DigitalClockBlockEntity> {

    private final Font font;
    private static final float BASE_SCALE = 0.010416667F * 1.5F;
    private static final float MAX_TEXT_WIDTH = 26.5F;


    public DigitalClockBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.font = context.getFont();
    }

    @Override
    public void render(DigitalClockBlockEntity blockEntity, float partialTicks, PoseStack poseStack, MultiBufferSource source, int light, int overlay) {

        Level level = blockEntity.getLevel();
        BlockState state = blockEntity.getBlockState();
        if (level == null || !(state.getBlock() instanceof DigitalClockBlock))
            return;

        int color = blockEntity.getTextColor();

            FormattedCharSequence timeText = FormattedCharSequence.forward(
                    blockEntity.getFormattedTime(level.getDayTime()),
                    Style.EMPTY.withColor(color));

            int textWidth = this.font.width(timeText);
            float textScale = textWidth > MAX_TEXT_WIDTH ? MAX_TEXT_WIDTH / textWidth : 1.0F;

            poseStack.pushPose();

            poseStack.translate(0.5, 0.5, 0.5);

            int rotation = state.getValue(DigitalClockBlock.DIRECTION).get2DDataValue();
            poseStack.mulPose(Axis.YP.rotationDegrees(-90F * rotation + 180F));

            poseStack.translate(0.0675, 0.005, -0.032);
            poseStack.translate(-4.2 * 0.0625, -5.0 * 0.0625, 1.55 * 0.0625);
            poseStack.scale(BASE_SCALE * textScale, -BASE_SCALE * textScale, BASE_SCALE);


            this.font.drawInBatch(FormattedCharSequence.forward(blockEntity.getFormattedTime(Minecraft.getInstance().level.getDayTime()), Style.EMPTY.withColor(blockEntity.getTextColor())), 0, 0, overlay, false, poseStack.last().pose(), source, Font.DisplayMode.NORMAL, 0, light);

            poseStack.popPose();

    }

}