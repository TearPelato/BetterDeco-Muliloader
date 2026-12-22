package net.tearpelato.better_deco.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.tearpelato.better_deco.ModConfigs;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.better_deco.screen.custom.TrashCanMenu;
import org.jetbrains.annotations.Nullable;

public class TrashCanBlockEntity extends BlockEntity implements MenuProvider, WorldlyContainer {
    public static final int[] SLOTS = {0,1,2,3,4,5,6};


    public final SimpleContainer inventory = new SimpleContainer(7) {
        @Override
        public int getMaxStackSize() {
            return 64;
        }

    };

    public TrashCanBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.TRASH_CAN.get(), pos, blockState);
        inventory.addListener(c-> setChanged());
    }

    public void drops() {
        SimpleContainer inv = new SimpleContainer(inventory.getContainerSize());
        for(int i = 0; i < inventory.getContainerSize(); i++) {
            inv.setItem(i, inventory.getItem(i));
        }

        Containers.dropContents(this.level, this.worldPosition, inv);
    }

    public boolean insertItem(Player player, ItemStack stack) {
       if(stack.isEmpty()) {
           return false;
       }

        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack inSlot = inventory.getItem(i);

            if (ItemStack.isSameItemSameComponents(inSlot, stack)
                    && inSlot.getCount() < inventory.getMaxStackSize(inSlot)) {
                inSlot.grow(1);
                afterInsert(player, stack);
                return true;
            }
        }

        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i).isEmpty()) {
                inventory.setItem(i, stack.copyWithCount(1));
                afterInsert(player, stack);
                return true;
            }
        }

        return false;
    }


    private void afterInsert(Player player, ItemStack stack) {
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        setChanged();
        if (level != null) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
        }
    }

    public boolean isFull() {
        for(int i=0;i<inventory.getContainerSize();i++){
            if(inventory.getItem(i).isEmpty())return false;
        }
        return true;
    }

    public void clearAll() {
      inventory.clearContent();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, TrashCanBlockEntity be) {
        if (ModConfigs.autoDelete.get() && be.isFull()) {
            be.clearAll();
        }
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        return SLOTS;
    }

    @Override
    public boolean canPlaceItemThroughFace(int slot, ItemStack stack, @Nullable Direction side) {
        return true;
    }

    @Override
    public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) {
        return false;
    }

    @Override
    public int getContainerSize() {
        return inventory.getContainerSize();
    }

    @Override
    public boolean isEmpty() {
        return inventory.isEmpty();
    }

    @Override
    public ItemStack getItem(int slot) {
        return inventory.getItem(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        return inventory.removeItem(slot, amount);
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return inventory.removeItemNoUpdate(slot);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        inventory.setItem(slot, stack);
    }

    @Override
    public int getMaxStackSize() {
        return inventory.getMaxStackSize();
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public void clearContent() {
        clearAll();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Inventory", inventory.createTag(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        inventory.fromTag(tag.getList("Inventory", Tag.TAG_COMPOUND),registries);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }


    @Override
    public Component getDisplayName() {
        return Component.translatable("container.better_deco.trash_can");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new TrashCanMenu(i, inventory,this, level,this.getBlockPos());
    }
}
