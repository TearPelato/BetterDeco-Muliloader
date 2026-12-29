package net.tearpelato.better_deco.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.craftcorelib.api.world.level.blockentity.BasicLootBlockEntity;
import org.jetbrains.annotations.Nullable;

public class JarBlockEntity extends BasicLootBlockEntity {
    public JarBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.JAR.get(), pos, state);
    }

    public void drops() {
        SimpleContainer inv = new SimpleContainer(getContainerSize());
        for(int i = 0; i < getContainerSize(); i++) {
            inv.setItem(i, getItem(i));
        }

        Containers.dropContents(this.level, this.worldPosition, inv);
    }


    @Override
    public int getContainerSize() {
        return 1;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        ItemStack stored = getItem(slot);
        int maxCapacity = Math.min(stack.getMaxStackSize(), 16);
        return stored.isEmpty() || (ItemStack.isSameItemSameComponents(stored, stack) && stored.getCount() < maxCapacity);
    }

    public ItemStack extractItem(Player player) {
        for (int i = 0; i < this.getContainerSize(); i++) {
            if (this.getItem(i).isEmpty())
                continue;

            ItemStack extracted = this.removeItem(i, 1);
            ItemStack result = extracted.copy();

            player.getInventory().placeItemBackInInventory(extracted);

            this.setChanged();
            if (this.level != null) {
                this.level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_ALL);
            }
            return result;
        }
        return ItemStack.EMPTY;
    }

    @Override
    protected Component getDefaultName() {
        return Component.literal("Jar");
    }

    @Override
    protected AbstractContainerMenu createMenu(int windowId, Inventory playerInventory) {
        return null;
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }


}