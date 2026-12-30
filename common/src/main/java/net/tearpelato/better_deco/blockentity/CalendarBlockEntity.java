package net.tearpelato.better_deco.blockentity;

import net.liukrast.blocknet.api.BlockNetConfigurable;
import net.liukrast.blocknet.api.setting.BlockNetSettings;
import net.liukrast.blocknet.api.setting.ColorSetting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.better_deco.registries.ModCategories;
import net.tearpelato.craftcorelib.api.world.level.client.util.BlockEntityUtils;
import org.jetbrains.annotations.Nullable;

public class CalendarBlockEntity extends BlockEntity implements BlockNetConfigurable {
    public final BlockNetSettings settings = new BlockNetSettings();

    public final ColorSetting textColor = settings.add("text_color", new ColorSetting(ModCategories.VISUALS,0xFFFFFF));


    public CalendarBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.CALENDAR.get(), pos, blockState);
    }

    public int getTextColor() {
        return 0xFF000000 | textColor.get();
    }

    @Override
    public BlockNetSettings getSettings() {
        return settings;
    }

    public void sync() {
        BlockEntityUtils.sendUpdate(this);
        setChanged();
    }

    @Override
    public void onSettingsChanged() {
        sync();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        settings.save(tag,registries);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        settings.load(tag,registries);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithFullMetadata(registries);
    }

    @Nullable
    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this, BlockEntity::getUpdateTag);
    }
}
