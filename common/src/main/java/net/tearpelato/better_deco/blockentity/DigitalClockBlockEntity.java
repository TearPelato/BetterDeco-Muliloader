package net.tearpelato.better_deco.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.tearpelato.better_deco.blockentity.util.ClockBlockEntity;
import net.tearpelato.better_deco.registries.ModBlockEntities;

public class DigitalClockBlockEntity extends ClockBlockEntity {
    public DigitalClockBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.DIGITAL_CLOCK.get(), pos, state);
    }

}