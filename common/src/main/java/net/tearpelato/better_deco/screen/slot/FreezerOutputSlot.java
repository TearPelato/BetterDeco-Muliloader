package net.tearpelato.better_deco.screen.slot;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FreezerOutputSlot extends Slot {
    public FreezerOutputSlot(Container container, int slot, int x, int y, Section section) {
        super(container, slot, x, y,section);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return false;
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }
}
