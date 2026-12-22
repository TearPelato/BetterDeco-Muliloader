package net.tearpelato.better_deco.screen.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.tearpelato.better_deco.ModConfigs;
import net.tearpelato.better_deco.blockentity.TrashCanBlockEntity;
import net.tearpelato.better_deco.registries.ModMenuTypes;

public class TrashCanMenu extends AbstractContainerMenu {
    private final ContainerData data;
    private final ContainerLevelAccess access;
    private final TrashCanBlockEntity blockEntity;

    public TrashCanMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
        this(containerId, inventory, inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    private TrashCanMenu(int containerId, Inventory inventory, BlockEntity be) {
        this(containerId, inventory, be, inventory.player.level(), be.getBlockPos());
    }

    public TrashCanMenu(int id, Inventory inv, BlockEntity blockEntity, Level level, BlockPos pos) {
        super(ModMenuTypes.TRASH_CAN_MENU.get(), id);
        this.access = ContainerLevelAccess.create(level,pos);
        this.blockEntity =(TrashCanBlockEntity) blockEntity;
        this.data = !level.isClientSide ?
                new ContainerData() {
            @Override
            public int get(int i) {
                return ModConfigs.autoDelete.get() ? 1:0;
            }

            @Override
            public void set(int i, int i1) {

            }

            @Override
            public int getCount() {
                return 1;
            }
        } : new SimpleContainerData(1);


        this.addTrashSlots(this.blockEntity);
        this.addPlayerInventory(inv);
        this.addPlayerHotbar(inv);
        this.addDataSlots(this.data);
    }

    public boolean isAutoDelete() {
        return this.data.get(0) != 0;
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == 0 && !player.level().isClientSide && !ModConfigs.autoDelete.get()) {
            blockEntity.clearAll();
            return true;
        }
        return false;
    }

    private static final int TRASH_SLOTS = 7;
    private static final int PLAYER_START = TRASH_SLOTS;
    private static final int PLAYER_END = PLAYER_START + 36;

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();

        if (index < TRASH_SLOTS) {
            if (!this.moveItemStackTo(stack, PLAYER_START, PLAYER_END, true)) {
                return ItemStack.EMPTY;
            }
        } else {
            if (!this.moveItemStackTo(stack, 0, TRASH_SLOTS, false)) {
                return ItemStack.EMPTY;
            }
        }

        if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        if (stack.getCount() == original.getCount()) return ItemStack.EMPTY;

        slot.onTake(player, stack);
        return original;
    }
    @Override
    public boolean stillValid(Player player) {
        return access.evaluate((level,pos)-> level.getBlockEntity(pos)instanceof  TrashCanBlockEntity,true);
    }



    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; ++i) {
            for (int l = 0; l < 9; ++l) {
                this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + i * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }


    private void addTrashSlots(TrashCanBlockEntity be) {
        for (int i = 0; i < 7; ++i) {
            this.addSlot(new Slot(be.inventory, i, 26 + i * 18, 21));
        }
    }
}
