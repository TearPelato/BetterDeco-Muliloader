package net.tearpelato.better_deco.blockentity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.tearpelato.better_deco.block.OfficeChairBlock;
import net.tearpelato.better_deco.blockentity.OfficeChairBlockEntity;
import net.tearpelato.better_deco.client.model.ModModels;
import net.tearpelato.better_deco.client.model.impl.ClientModelAccess;

public class OfficeChairBlockEntityRenderer implements BlockEntityRenderer<OfficeChairBlockEntity> {

    private final BlockRenderDispatcher dispatcher;

    public OfficeChairBlockEntityRenderer(BlockEntityRendererProvider.Context ctx) {
        this.dispatcher = ctx.getBlockRenderDispatcher();
    }

    @Override
    public void render(OfficeChairBlockEntity be, float partialTick, PoseStack pose,
                       MultiBufferSource buffer, int light, int overlay) {

        BlockState state = be.getBlockState();
        DyeColor color = ((OfficeChairBlock)be.getBlockState().getBlock()).getColor();
        BakedModel model = ClientModelAccess.get(ModModels.officeChairTop(color));

        float facingAngle = -state.getValue(BlockStateProperties.HORIZONTAL_FACING).toYRot();
        float swivel = be.getRotation(partialTick);

        pose.pushPose();
        pose.rotateAround(Axis.YP.rotationDegrees(facingAngle + swivel), 0.5f, 0f, 0.5f);
        pose.translate(0f,0f,0f);
        dispatcher.getModelRenderer().renderModel(pose.last(),buffer.getBuffer(RenderType.cutout()),
                state, model,1f,1f,1f,light,overlay);
        pose.popPose();
    }
}