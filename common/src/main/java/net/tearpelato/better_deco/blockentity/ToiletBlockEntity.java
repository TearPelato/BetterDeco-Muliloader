package net.tearpelato.better_deco.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.tearpelato.better_deco.ModConfigs;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.craftcorelib.api.world.level.blockentity.fluid.FluidContainerBlockEntity;
import org.lwjgl.system.NonnullDefault;

@NonnullDefault
public class ToiletBlockEntity extends FluidContainerBlockEntity {
    public ToiletBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.TOILET.get(), pos, blockState, ModConfigs.capacityToilet.get() * BUCKET_VOLUME);
    }

    public boolean addFluid(Fluid fluid) {
        int current = getAmount();
        int max = getCapacity();
        if (isEmpty() || getFluid() == fluid) {
            if (current + BUCKET_VOLUME <= max) {
                setFluid(fluid, current + BUCKET_VOLUME);
                return true;
            }
        }
        return false;
    }

    public void removeFluid(int amount) {
        int remaining = getAmount() - amount;
        setFluid(getFluid(), Math.max(remaining, 0));
    }
}
