package net.tearpelato.better_deco.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.tearpelato.better_deco.blockentity.util.ClockBlockEntity;
import net.tearpelato.better_deco.registries.ModBlockEntities;

public class WoodenClockBlockEntity extends ClockBlockEntity {
     public WoodenClockBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.WOODEN_CLOCK.get(),pos, blockState);
    }
}
