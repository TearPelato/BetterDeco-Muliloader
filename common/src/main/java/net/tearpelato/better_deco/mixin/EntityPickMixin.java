package net.tearpelato.better_deco.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.tearpelato.better_deco.block.PanBlock;
import net.tearpelato.better_deco.block.StoveBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityPickMixin {

    @Inject(method = "pick", at = @At("RETURN"), cancellable = true)
    private void better_deco$pickPan(double hitDistance, float partialTicks, boolean hitFluids, CallbackInfoReturnable<HitResult> cir) {
        if (!(cir.getReturnValue() instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) return;

        Level level = ((Entity) (Object) this).level();
        BlockPos pos = hit.getBlockPos();
        Vec3 loc = hit.getLocation();

        if (level.getBlockState(pos).getBlock() instanceof StoveBlock
                && level.getBlockState(pos.above()).getBlock() instanceof PanBlock
                && loc.y - pos.getY() > 1 / 16.0 + 1.0E-4) {
            pos = pos.above();
        }

        if (level.getBlockState(pos).getBlock() instanceof PanBlock) {
            cir.setReturnValue(new BlockHitResult(
                    new Vec3(loc.x, pos.getY(), loc.z), hit.getDirection(), pos, false));
        }
    }
}
