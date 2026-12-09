package net.tearpelato.better_deco.screen.custom;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.tearpelato.better_deco.Constants;


public class MicrowaveScreen extends AbstractContainerScreen<MicrowaveMenu> {
    private static final Identifier GUI_TEXTURE =
            Constants.id("textures/gui/microwave/microwave_gui.png");
    private static final Identifier ARROW_TEXTURE =
            Constants.id("textures/gui/arrow_progress.png");

    public MicrowaveScreen(MicrowaveMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);

        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        graphics.blit(GuiPipeline.TEXTURED, GUI_TEXTURE, x, y, 0, 0, imageWidth, imageHeight, 256, 256);
        renderProgressArrow(graphics, x, y);
    }

    @Override
    public void extractContents(GuiGraphicsExtractor graphics) {
        super.extractContents(graphics);
        this.extractRenderStateWithTooltipAndSubtitles(graphics);
    }

    private void renderProgressArrow(GuiGraphicsExtractor graphicsExtractor, int x, int y) {
        if(menu.isCrafting()) {
            graphicsExtractor.blit(GuiPipeline.TEXTURED,ARROW_TEXTURE,x + 73, y + 35, 0, 0, menu.getScaledArrowProgress(), 16, 24, 16);
        }
    }
}