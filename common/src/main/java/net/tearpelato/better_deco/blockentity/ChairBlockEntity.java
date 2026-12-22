package net.tearpelato.better_deco.blockentity;

import net.liukrast.blocknet.api.BlockNetConfigurable;
import net.liukrast.blocknet.api.setting.BlockNetSettings;
import net.liukrast.blocknet.api.setting.BooleanSetting;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.tearpelato.better_deco.block.ChairBlock;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.better_deco.registries.ModCategories;

public class ChairBlockEntity extends BlockEntity implements BlockNetConfigurable {
    private final BlockNetSettings settings = new BlockNetSettings();

    public ChairBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.CHAIR.get(), worldPosition, blockState);

        settings.add("tucked", new BooleanSetting(ModCategories.BEHAVIOUR, false)).bind(
                () -> getBlockState().getValue(ChairBlock.TUCKED),
                value -> level.setBlock(worldPosition,
                        getBlockState().setValue(ChairBlock.TUCKED, value), Block.UPDATE_ALL));
    }

    @Override
    public BlockNetSettings getSettings() {
        return settings;
    }
}
