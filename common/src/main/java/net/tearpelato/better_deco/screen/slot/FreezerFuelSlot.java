package net.tearpelato.better_deco.screen.slot;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.tearpelato.better_deco.blockentity.FreezerBlockEntity;

public class FreezerFuelSlot extends Slot {


    public FreezerFuelSlot(Container container, int slot, int x, int y, Section section) {
        super(container, slot, x, y,section);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return FreezerBlockEntity.FreezerFuelValues.isValid(stack);
    }

    @Override
    public int getMaxStackSize() {
        return super.getMaxStackSize();
    }
}
