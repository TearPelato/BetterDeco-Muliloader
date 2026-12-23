package net.tearpelato.better_deco.blockentity;

import net.liukrast.blocknet.api.BlockNetConfigurable;
import net.liukrast.blocknet.api.setting.BlockNetSettings;
import net.liukrast.blocknet.api.setting.BooleanSetting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.tearpelato.better_deco.block.ChairBlock;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.better_deco.registries.ModCategories;

import java.util.List;

public class ChairBlockEntity extends BlockEntity implements BlockNetConfigurable {
    private final BlockNetSettings settings = new BlockNetSettings();

    private final BooleanSetting tucked = settings.add("tucked", new BooleanSetting(ModCategories.BEHAVIOUR, false));

    public ChairBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.CHAIR.get(), worldPosition, blockState);

    }

    public boolean allowTucking() {
        return tucked.get();
    }

    @Override
    public BlockNetSettings getSettings() {
        return settings;
    }

    @Override
    public void onSettingsChanged() {
        setChanged();
       if(!tucked.get() && getBlockState().getValue(ChairBlock.TUCKED)) {
           level.setBlock(worldPosition,getBlockState().setValue(ChairBlock.TUCKED, false), Block.UPDATE_ALL);
       }
       level.sendBlockUpdated(worldPosition, getBlockState(),getBlockState(),Block.UPDATE_ALL);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        settings.save(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        settings.load(input);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        settings.save(tag, registries, List.of(tucked));
        return tag;
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
