package net.tearpelato.better_deco.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.Vec3;
import net.tearpelato.better_deco.block.PanBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class BlockStateBaseMixin {

    @Shadow
    public abstract Block getBlock();

    @Inject(method = "getOffset", at = @At("HEAD"), cancellable = true)
    private void better_deco$offsetPan(BlockGetter level, BlockPos pos, CallbackInfoReturnable<Vec3> cir) {
        if (this.getBlock() instanceof PanBlock) {
            cir.setReturnValue(new Vec3(0, -15 / 16.0, 0));
        }
    }
}