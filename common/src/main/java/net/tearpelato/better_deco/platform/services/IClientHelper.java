package net.tearpelato.better_deco.platform.services;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

public interface IClientHelper {
    int getGuiLeft(AbstractContainerScreen<?> screen);

    int getGuiTop(AbstractContainerScreen<?> screen);
}
