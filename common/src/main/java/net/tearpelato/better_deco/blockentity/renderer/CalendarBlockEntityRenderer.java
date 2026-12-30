package net.tearpelato.better_deco.blockentity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.Level;
import net.tearpelato.better_deco.block.CalendarBlock;
import net.tearpelato.better_deco.blockentity.CalendarBlockEntity;


public class CalendarBlockEntityRenderer implements BlockEntityRenderer<CalendarBlockEntity> {

   public final Font font;

    public CalendarBlockEntityRenderer(BlockEntityRendererProvider.Context ctx) {
        this.font = ctx.getFont();
    }


    @Override
    public void render(CalendarBlockEntity calendar, float v, PoseStack poseStack, MultiBufferSource multiBufferSource, int packedLight, int overlay) {
        Level level= calendar.getLevel();

        if (level == null) return;

        long day = level.getDayTime() / 24000L;
        Direction dir = calendar.getBlockState().getValue(CalendarBlock.DIRECTION);
        poseStack.pushPose();
        poseStack.translate(0.5, 0.5, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - dir.toYRot()));
        poseStack.translate(0.0, 0.0, -0.435);


        String number = Long.toString(day);
        float scale = Math.min(1.0F / 32.0F, 0.625F / font.width(number));

        int rgb = calendar.getTextColor() & 0xFFFFFF;
        int color = 0xFF000000 | rgb;

        Style style = Style.EMPTY.withColor(rgb);
        this.drawCentered(FormattedCharSequence.forward(number, style), -0.25F, scale, color, poseStack, multiBufferSource, packedLight);
        poseStack.popPose();



    }

    private void drawCentered(FormattedCharSequence text, float y, float scale, int color, PoseStack pose, MultiBufferSource buffer, int light) {
        pose.pushPose();
        pose.translate(0.0F, y, 0.0F);
        pose.scale(scale, -scale, scale);
        font.drawInBatch(text, -font.width(text) / 2.0F, -4.0F, color, false,
                pose.last().pose(), buffer, Font.DisplayMode.POLYGON_OFFSET, 0, light);
        pose.popPose();
    }
}
