package net.tearpelato.better_deco.screen.custom;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.tearpelato.better_deco.Constants;

public class TrashCanScreen extends AbstractContainerScreen<TrashCanMenu> {
    public static final ResourceLocation GUI = Constants.id("textures/gui/trash_can/trash_can_gui.png");
    private Button clear;

    public TrashCanScreen(TrashCanMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    protected void init() {
        super.init();

        this.clear = Button.builder(Component.translatable("container.better_deco.trash_can.button.clear"),
                b-> minecraft.gameMode.handleInventoryButtonClick(menu.containerId,0)).bounds(leftPos+61,topPos+43,55,12).build();
       updateClearButton();

        this.addRenderableWidget(clear);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float v, int i, int i1) {
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;
        guiGraphics.blit(GUI,x,y,0,0,imageWidth,imageHeight);
    }


    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        updateClearButton();
    }

    private void updateClearButton() {
        boolean auto = menu.isAutoDelete();
        clear.active = !auto;
        clear.setTooltip(Tooltip.create(Component.translatable(
                auto ? "container.better_deco.trash_can.clear.button.disabled"
                        : "container.better_deco.trash_can.clear.button.enabled")));
    }
}
