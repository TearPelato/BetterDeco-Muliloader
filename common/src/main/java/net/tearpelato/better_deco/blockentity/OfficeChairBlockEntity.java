package net.tearpelato.better_deco.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.tearpelato.better_deco.registries.ModBlockEntities;

public class OfficeChairBlockEntity extends BlockEntity {

    private float rotation;
    private float renderRotation;
    private float oldRenderRotation;
    private boolean synced;

    private float localDelta;
    private int predictTicks;

    public OfficeChairBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.OFFICE_CHAIR.get(), pos, state);
    }

    public void setLocalInput(float delta) {
        localDelta = delta;
        predictTicks = 3;
    }

    public void clientTick() {
        oldRenderRotation = renderRotation;

        if (predictTicks > 0) {
            predictTicks--;
            renderRotation = Mth.wrapDegrees(renderRotation + localDelta);
            localDelta = 0f;

            float diff = Mth.wrapDegrees(rotation - renderRotation);
            if (Math.abs(diff) > 45f) {
                renderRotation = Mth.wrapDegrees(renderRotation + diff * 0.25f);
            }
            return;
        }

        float diff = Mth.wrapDegrees(rotation - renderRotation);
        if (Math.abs(diff) < 0.05f) {
            renderRotation = rotation;
        } else {
            renderRotation = Mth.wrapDegrees(renderRotation + diff * 0.35f);
        }
    }

    public float getRotation(float partialTick) {
        return Mth.rotLerp(partialTick, oldRenderRotation, renderRotation);
    }

    public void rotate(float delta) {
        this.rotation = Mth.wrapDegrees(this.rotation + delta);
        setChanged();
        if (level != null) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    public float getRawRotation() {
        return rotation;
    }

    public float getVisualRotation() {
        return renderRotation;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider reg) {
        super.saveAdditional(tag, reg);
        tag.putFloat("Rotation", rotation);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider reg) {
        super.loadAdditional(tag, reg);
        rotation = tag.getFloat("Rotation");
        if (!synced) {
            renderRotation = rotation;
            oldRenderRotation = rotation;
            synced = true;
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider reg) {
        return saveWithoutMetadata(reg);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}