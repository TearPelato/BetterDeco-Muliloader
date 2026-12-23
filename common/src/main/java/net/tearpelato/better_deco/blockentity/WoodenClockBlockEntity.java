package net.tearpelato.better_deco.blockentity;

import net.liukrast.blocknet.api.BlockNetConfigurable;
import net.liukrast.blocknet.api.setting.BlockNetSettings;
import net.liukrast.blocknet.api.setting.ColorSetting;
import net.liukrast.blocknet.api.setting.EnumSetting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.tearpelato.better_deco.blockentity.util.ClockFormat;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.better_deco.registries.ModCategories;
import net.tearpelato.deco_lib.api.util.BlockEntityUtil;
import org.jetbrains.annotations.Nullable;

public class WoodenClockBlockEntity extends BlockEntity implements BlockNetConfigurable {
    public final BlockNetSettings settings = new BlockNetSettings();

    public final EnumSetting<ClockFormat> clockFormat = settings.add("clock_format", new EnumSetting<>(ModCategories.VISUALS,ClockFormat.H24));
    public final ColorSetting textColor = settings.add("text_color", new ColorSetting(ModCategories.VISUALS,0xFFFFFF));

    public WoodenClockBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.WOODEN_CLOCK.get(),pos, blockState);
    }

    public String getFormattedTime(long ticks) {
        int hours = (int) ((ticks / 1000 + 6) % 24);
        int minutes = (int) ((ticks % 1000) * 60 / 1000);

        if (clockFormat.get() == ClockFormat.H12) {
            int hours12 = hours % 12 == 0 ? 12 : hours % 12;
            return String.format("%d:%02d %s", hours12, minutes, hours < 12 ? "AM" : "PM");
        }
        return String.format("%02d:%02d", hours, minutes);
    }

    public int getTextColor() {
        return 0xFF000000 | textColor.get();
    }


    public void sync() {
        BlockEntityUtil.sendUpdate(this);
        setChanged();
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
        return saveWithFullMetadata(registries);
    }

    @Nullable
    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this, BlockEntity::getUpdateTag);
    }

    @Override
    public BlockNetSettings getSettings() {
        return settings;
    }

    @Override
    public void onSettingsChanged() {
        sync();
    }
}
