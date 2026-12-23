package net.tearpelato.better_deco.blockentity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.tearpelato.better_deco.block.DigitalClockBlock;
import net.tearpelato.better_deco.blockentity.DigitalClockBlockEntity;
import net.tearpelato.better_deco.blockentity.renderer.render_state.DigitalClockRenderState;
import net.tearpelato.better_deco.blockentity.util.ClockFormat;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DigitalClockBlockEntityRenderer implements BlockEntityRenderer<DigitalClockBlockEntity, DigitalClockRenderState> {

    private final Font font;

    public DigitalClockBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.font = context.font();
    }

    @Override
    public DigitalClockRenderState createRenderState() {
        return new DigitalClockRenderState();
    }

    @Override
    public void extractRenderState(DigitalClockBlockEntity blockEntity, DigitalClockRenderState state,
                                   float partialTick, Vec3 cameraPos,
                                   @Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {

        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTick, cameraPos, crumblingOverlay);

        BlockState blockState = blockEntity.getBlockState();
        if (!(blockState.getBlock() instanceof DigitalClockBlock))
            return;

        state.be = blockEntity;
        state.facing = blockState.getValue(DigitalClockBlock.DIRECTION);
        state.timeText = FormattedCharSequence.forward(blockEntity.getFormattedTime(Minecraft.getInstance().level.getGameTime()), Style.EMPTY.withColor(blockEntity.getTextColor()));
        state.lightPosition = blockEntity.getBlockPos();
        state.level = blockEntity.getLevel();
        state.colorInt = blockEntity.getTextColor();
    }

    @Override
    public void submit(DigitalClockRenderState state, PoseStack poseStack,
                       SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {

        poseStack.pushPose();

        poseStack.translate(0.5, 0.5, 0.5);
        Direction facing = state.facing != null ? state.facing : Direction.NORTH;
        poseStack.rotate(Axis.YP.rotationDegrees(-90F * facing.get2DDataValue() + 180F));

        poseStack.translate(0.0675, 0.005, -0.032);
        poseStack.translate(-4.2 * 0.0625, -5.0 * 0.0625, 1.55 * 0.0625);

        float baseScale = 0.010416667F * 1.5F;

        int textWidth = this.font.width(state.timeText);
        float maxWidth = 26.5F;
        float textScale = textWidth > maxWidth ? maxWidth / textWidth : 1.0F;

        poseStack.scale(baseScale * textScale, -baseScale * textScale, baseScale);

        Font.PreparedText preparedText = this.font.prepareText(
                state.timeText, 0, 0, state.colorInt, false, false, 0
        );

        List<TextRenderable> renderables = new ArrayList<>();
        preparedText.visit(new Font.GlyphVisitor() {
            @Override
            public void acceptRenderable(TextRenderable renderable) {
                renderables.add(renderable);
            }
        });

        Map<RenderType, List<TextRenderable>> byRenderType = new LinkedHashMap<>();
        for (TextRenderable r : renderables) {
            byRenderType.computeIfAbsent(r.renderType(Font.DisplayMode.NORMAL), k -> new ArrayList<>()).add(r);
        }

        PoseStack.Pose capturedPose = poseStack.last();

        for (Map.Entry<RenderType, List<TextRenderable>> entry : byRenderType.entrySet()) {
            List<TextRenderable> group = entry.getValue();
            submitNodeCollector.submitCustomGeometry(poseStack, entry.getKey(),
                    (pose, buffer) -> {
                        Matrix4f matrix = pose.pose();
                        for (TextRenderable renderable : group) {
                            renderable.render(matrix, buffer, state.lightCoords, false);
                        }
                    }
            );
        }

        poseStack.popPose();
    }

}