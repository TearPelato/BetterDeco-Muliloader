package net.tearpelato.better_deco.screen.custom;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTextTooltip;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.DefaultTooltipPositioner;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.mixin.GuiGraphicsInvoker;
import net.tearpelato.better_deco.network.ModPackets;
import net.tearpelato.better_deco.network.message.SelectRecipePayload;
import net.tearpelato.better_deco.recipe.CountedIngredient;
import net.tearpelato.better_deco.recipe.WorkbenchRecipe;
import net.tearpelato.better_deco.screen.tooltip.ClientWorkbenchRecipeIngredientTooltip;
import net.tearpelato.better_deco.screen.tooltip.ClientWorkbenchRecipeTooltip;

import java.util.*;

public class WorkbenchScreen extends AbstractContainerScreen<WorkbenchMenu> {
    public static final Identifier TEXTURE = Constants.id("textures/gui/workbench/workbench_interface.png");
    public static final Identifier BUTTON_ENABLED = Constants.id("textures/gui/workbench/toggle_enabled.png");
    public static final Identifier BUTTON_DISABLED = Constants.id("textures/gui/workbench/toggle_disabled.png");

    private static final int RECIPES_PER_ROW = 6;
    private static final int BUTTON_SIZE = 20;
    private static final int GRID_X_OFFSET = 7;
    private static final int GRID_Y_OFFSET = 39;
    private static final int WINDOW_WIDTH = RECIPES_PER_ROW * BUTTON_SIZE;
    private static final int WINDOW_HEIGHT = 60;
    private static final int SCROLL_SPEED = 10;
    private static final int SCROLLBAR_HEIGHT = 15;
    private static final int SCROLLBAR_AREA = 60;

    private static final int SCROLLBAR_TEXTURE_ENABLED_X = 176;
    private static final int SCROLLBAR_TEXTURE_DISABLED_X = 188;
    private static final int SCROLLBAR_TEXTURE_Y = 40;

    private static final int TOGGLE_BUTTON_WIDTH = 12;
    private static final int TOGGLE_BUTTON_HEIGHT = 12;

    private static final int Y_OFFSET_CORRECTION = 0;
    private static final int OUTPUT_SLOT_X = 149;
    private static final int OUTPUT_SLOT_Y = 79;
    private static final int SLOT_SIZE = 16;

    private List<RecipeHolder<WorkbenchRecipe>> allRecipes = new ArrayList<>();
    private List<RecipeHolder<WorkbenchRecipe>> visibleRecipes = new ArrayList<>();
    private List<Integer> visibleIndices = new ArrayList<>();

    private EditBox searchBox;
    private double scroll = 0;
    private int hoveredRecipeIndex = -1;
    private int clickedY = -1;
    private int scrollbarDragOffset = 0;
    private String lastQuery = "";

    private boolean filterCraftable = false;

    public WorkbenchScreen(WorkbenchMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 176, 204);
        this.titleLabelY = 6;
        this.inventoryLabelY = 110;
        updateRecipes();
    }

    @Override
    protected void init() {
        super.init();

        int x = this.leftPos + 8;
        int y = this.topPos + 21;

        this.searchBox = new EditBox(this.font, x, y, 118, 12, Component.translatable("text.better_deco.recipe.search"));
        this.searchBox.setMaxLength(64);
        this.searchBox.setBordered(false);
        this.searchBox.setVisible(true);
        this.searchBox.setResponder(s -> applySearchFilter());
        this.addWidget(this.searchBox);

        applySearchFilter();
    }

    @Override
    public void resize(int width, int height) {
        String string = this.searchBox != null ? this.searchBox.getValue() : "";
        super.resize(width, height); // correct way: clears widgets then calls init()
        if (this.searchBox != null) {
            this.searchBox.setValue(string);
            if (!string.isEmpty()) {
                this.applySearchFilter();
            }
        }
    }

    private void updateRecipes() {
        this.allRecipes = new ArrayList<>(menu.getAvailableRecipes());
        applySearchFilter();
    }

    private void applySearchFilter() {
        String query = "";
        if (searchBox != null) {
            query = searchBox.getValue().trim().toLowerCase(Locale.ROOT);
        }

        if (!query.equals(lastQuery)) {
            this.scroll = 0;
            this.hoveredRecipeIndex = -1;
            lastQuery = query;
        }

        visibleIndices.clear();
        List<RecipeHolder<WorkbenchRecipe>> all = menu.getAvailableRecipes();

        for (int i = 0; i < all.size(); i++) {
            if (filterCraftable) {
                boolean craftable = menu.isCraftable(i) || menu.canCraft(all.get(i));
                if (!craftable) continue;
            }

            if (!query.isEmpty()) {
                ItemStack result = menu.getResultStack(i);
                if (result.isEmpty() || !result.getHoverName().getString()
                        .toLowerCase(Locale.ROOT).contains(query)) {
                    continue;
                }
            }

            visibleIndices.add(i);
        }
    }

    private int getToggleButtonX() {
        return leftPos + 130;
    }

    private int getToggleButtonY() {
        return topPos + 18;
    }

    private ItemStack getResultStack(int index) {
        if (index >= 0 && index < visibleRecipes.size()) {
            RecipeHolder<WorkbenchRecipe> holder = visibleRecipes.get(index);
            if (holder != null) {
                return holder.value().getResultItem(this.menu.getLevel().registryAccess());
            }
        }

        List<ItemStack> results = menu.getClientResults();
        if (index >= 0 && index < results.size()) {
            return results.get(index);
        }
        return ItemStack.EMPTY;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);

        if (hoveredRecipeIndex != -1 && isMouseWithinBounds(graphics.mouseX(), graphics.mouseY(), leftPos + GRID_X_OFFSET, topPos + GRID_Y_OFFSET, WINDOW_WIDTH, WINDOW_HEIGHT)) {
            renderRecipeTooltip(graphics, graphics.mouseX(), graphics.mouseY(), hoveredRecipeIndex);
        }

        int tbX = getToggleButtonX();
        int tbY = getToggleButtonY();
        if (isMouseWithinBounds(graphics.mouseX(), graphics.mouseY(), tbX, tbY, TOGGLE_BUTTON_WIDTH, TOGGLE_BUTTON_HEIGHT)) {
            Component tooltipText = filterCraftable
                    ? Component.translatable("text.better_deco.recipe.show_craftable")
                    : Component.translatable("text.better_deco.recipe.show_all");
            graphics.setTooltipForNextFrame(this.font, tooltipText, graphics.mouseX(), graphics.mouseY());
        }
    }

    private void renderRecipeTooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY, int visibleIndex) {
        if (visibleIndex < 0 || visibleIndex >= visibleIndices.size()) return;

        int originalIndex = visibleIndices.get(visibleIndex);
        RecipeHolder<WorkbenchRecipe> holder = menu.getAvailableRecipes().get(originalIndex);

        if (holder == null) {
            ItemStack stack = menu.getResultStack(originalIndex);
            graphics.setTooltipForNextFrame(this.font, stack.getHoverName(), mouseX, mouseY);
            return;
        }

        WorkbenchRecipe recipe = holder.value();

        List<ClientTooltipComponent> components = new ArrayList<>();
        components.add(new ClientTextTooltip(
                menu.getResultStack(originalIndex).getHoverName().getVisualOrderText()
        ));

        if (!Minecraft.getInstance().hasShiftDown()) {
            components.add(new ClientWorkbenchRecipeTooltip(menu, recipe));
            components.add(new ClientTextTooltip(
                    Component.translatable("gui.better_deco.hold_shift_for_details")
                            .withStyle(ChatFormatting.GRAY)
                            .getVisualOrderText()
            ));
        } else {
            Map<Integer, Integer> counted = new HashMap<>();
            for (CountedIngredient ingredient : recipe.getMaterials()) {
                components.add(new ClientWorkbenchRecipeIngredientTooltip(menu, ingredient, counted));
            }
        }

        ((GuiGraphicsInvoker) graphics)
                .invokeTooltip(this.font, components, mouseX, mouseY, DefaultTooltipPositioner.INSTANCE, null, true);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        graphics.blit(GuiPipeline.TEXTURED, TEXTURE, x, y, 0, 0, imageWidth, imageHeight, 256, 256);
        renderRecipes(graphics, graphics.mouseX(), graphics.mouseY());
        renderScrollbar(graphics);
        renderToggleButton(graphics);
        this.searchBox.extractRenderState(graphics);
    }

    private void renderToggleButton(GuiGraphicsExtractor graphics) {
        int tbX = getToggleButtonX();
        int tbY = getToggleButtonY();
        Identifier texture = filterCraftable ? BUTTON_ENABLED : BUTTON_DISABLED;
        graphics.blit(GuiPipeline.TEXTURED, texture, tbX, tbY, 0, 0, TOGGLE_BUTTON_WIDTH, TOGGLE_BUTTON_HEIGHT, TOGGLE_BUTTON_WIDTH, TOGGLE_BUTTON_HEIGHT);
    }

    private void renderRecipes(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        hoveredRecipeIndex = -1;
        int clipX = leftPos + GRID_X_OFFSET;
        int clipY = topPos + GRID_Y_OFFSET;
        graphics.enableScissor(clipX, clipY, clipX + WINDOW_WIDTH, clipY + WINDOW_HEIGHT);

        int total = visibleIndices.size();
        int startRow = (int) (scroll / BUTTON_SIZE);
        int startIndex = startRow * RECIPES_PER_ROW;
        int rowsToDraw = (int) Math.ceil(WINDOW_HEIGHT / (double) BUTTON_SIZE) + 1;
        int endIndex = Math.min(total, startIndex + rowsToDraw * RECIPES_PER_ROW);

        boolean mouseInGrid = isMouseWithinBounds(mouseX, mouseY, clipX, clipY, WINDOW_WIDTH, WINDOW_HEIGHT);

        for (int vis = startIndex; vis < endIndex; vis++) {
            int originalIndex = visibleIndices.get(vis);
            int row = vis / RECIPES_PER_ROW;
            int col = vis % RECIPES_PER_ROW;
            int x = leftPos + GRID_X_OFFSET + col * BUTTON_SIZE;
            int y = topPos + GRID_Y_OFFSET + row * BUTTON_SIZE - (int) scroll - Y_OFFSET_CORRECTION;

            boolean canCraft = menu.isCraftable(originalIndex) || menu.canCraft(menu.getAvailableRecipes().get(originalIndex));
            ItemStack result = menu.getResultStack(originalIndex);

            int textureU = 176 + (!canCraft ? BUTTON_SIZE : 0);
            graphics.blit(GuiPipeline.TEXTURED, TEXTURE, x, y, textureU, 0, BUTTON_SIZE, BUTTON_SIZE, 256, 256);
            graphics.fakeItem(result, x + 2, y + 2);

            if (mouseInGrid && mouseX >= x && mouseX < x + BUTTON_SIZE && mouseY >= y && mouseY < y + BUTTON_SIZE) {
                hoveredRecipeIndex = vis;
            }
        }
        graphics.disableScissor();
    }

    private void renderScrollbar(GuiGraphicsExtractor graphics) {
        int maxScroll = getMaxScroll();
        int scrollbarX = leftPos + GRID_X_OFFSET + WINDOW_WIDTH + 3;
        int scrollbarY = topPos + GRID_Y_OFFSET - Y_OFFSET_CORRECTION;
        int trackHeight = SCROLLBAR_AREA - SCROLLBAR_HEIGHT;
        int currentHandlePos = maxScroll > 0 ? (int) ((scroll / (double) maxScroll) * trackHeight) : 0;
        int textureX = maxScroll > 0 ? SCROLLBAR_TEXTURE_ENABLED_X : SCROLLBAR_TEXTURE_DISABLED_X;
        graphics.blit(GuiPipeline.TEXTURED, TEXTURE, scrollbarX, scrollbarY + currentHandlePos, textureX, SCROLLBAR_TEXTURE_Y, 12, SCROLLBAR_HEIGHT, 256, 256);
    }

    private int getMaxScroll() {
        int totalRows = (int) Math.ceil(visibleIndices.size() / (double) RECIPES_PER_ROW);
        return Math.max(0, totalRows * BUTTON_SIZE - WINDOW_HEIGHT);
    }

    private boolean isMouseWithinBounds(double mouseX, double mouseY, int x, int y, int width, int height) {
        return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == InputConstants.MOUSE_BUTTON_LEFT) {
            int tbX = getToggleButtonX();
            int tbY = getToggleButtonY();
            if (isMouseWithinBounds(event.x(), event.y(), tbX, tbY, TOGGLE_BUTTON_WIDTH, TOGGLE_BUTTON_HEIGHT)) {
                filterCraftable = !filterCraftable;
                this.scroll = 0;
                applySearchFilter();
                Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_BUTTON_CLICK.value())));
                return true;
            }

            if (hoveredRecipeIndex != -1) {
                int amountDelta = Minecraft.getInstance().hasShiftDown() ? 16 : 1;
                sendSelectRecipe(hoveredRecipeIndex, amountDelta);
                Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.UI_BUTTON_CLICK.value())));
                return true;
            }

            int scrollbarX = leftPos + GRID_X_OFFSET + WINDOW_WIDTH + 3;
            int scrollbarY = topPos + GRID_Y_OFFSET - Y_OFFSET_CORRECTION;
            int maxScroll = getMaxScroll();
            int trackHeight = SCROLLBAR_AREA - SCROLLBAR_HEIGHT;
            int currentHandlePos = maxScroll > 0 ? (int) ((scroll / (double) maxScroll) * trackHeight) : 0;
            if (isMouseWithinBounds(event.x(), event.y(), scrollbarX, scrollbarY + currentHandlePos, 12, SCROLLBAR_HEIGHT)) {
                scrollbarDragOffset = (int) event.y() - (scrollbarY + currentHandlePos);
                clickedY = (int) event.y();
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (this.searchBox != null && this.searchBox.isFocused()) {
            if (event.key() == InputConstants.KEY_ESCAPE) {
                this.searchBox.setFocused(false);
                return true;
            }
            if (this.minecraft != null
                    && this.minecraft.options != null
                    && this.minecraft.options.keyInventory.matches(event)) {
                return true;
            }
            if (this.searchBox.keyPressed(event)) {
                return true;
            }
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (this.searchBox != null && this.searchBox.isFocused()) {
            if (this.searchBox.charTyped(event)) {
                return true;
            }
        }
        return super.charTyped(event);
    }

    private void sendSelectRecipe(int visibleIndex, int amountDelta) {
        if (visibleIndex < 0 || visibleIndex >= visibleIndices.size()) return;

        int serverIndex = visibleIndices.get(visibleIndex);
        menu.selectRecipe(serverIndex);
        ModPackets.sendToServer(new SelectRecipePayload(menu.containerId, serverIndex));
    }

    private boolean isSelectedRecipe(int visibleIndex) {
        int selected = menu.getSelectedRecipe();
        if (selected == -1 || visibleIndex < 0 || visibleIndex >= visibleIndices.size()) return false;
        return visibleIndices.get(visibleIndex) == selected;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dx, double dy) {
        if (clickedY != -1) {
            int scrollbarY = topPos + GRID_Y_OFFSET - Y_OFFSET_CORRECTION;
            int trackHeight = SCROLLBAR_AREA - SCROLLBAR_HEIGHT;
            // event.y() is absolute mouse Y (dy is only the delta)
            int newHandlePos = (int) event.y() - scrollbarY - scrollbarDragOffset;
            newHandlePos = Math.clamp(newHandlePos, 0, trackHeight);
            scroll = (newHandlePos / (double) trackHeight) * getMaxScroll();
            return true;
        }
        return super.mouseDragged(event, dx, dy);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (event.button() == InputConstants.MOUSE_BUTTON_LEFT && clickedY != -1) {
            clickedY = -1;
            return true;
        }
        return super.mouseReleased(event);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double deltaX, double deltaY) {
        int selected = menu.getSelectedRecipe();

        boolean overSelectedRecipe = hoveredRecipeIndex != -1 && isSelectedRecipe(hoveredRecipeIndex);

        int outputX = leftPos + OUTPUT_SLOT_X;
        int outputY = topPos + OUTPUT_SLOT_Y;
        boolean overOutputSlot = isMouseWithinBounds(mouseX, mouseY, outputX, outputY, SLOT_SIZE, SLOT_SIZE);

        if (selected != -1 && (overSelectedRecipe || overOutputSlot)) {
            menu.selectRecipe(selected);
            ModPackets.sendToServer(new SelectRecipePayload(menu.containerId, selected));
            return true;
        }

        if (clickedY == -1 && isMouseWithinBounds(mouseX, mouseY, leftPos + GRID_X_OFFSET, topPos + GRID_Y_OFFSET, WINDOW_WIDTH + 15, WINDOW_HEIGHT)) {
            scroll = Math.clamp(scroll - deltaY * SCROLL_SPEED, 0, getMaxScroll());
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, deltaX, deltaY);
    }

    public void updateRecipeButtons() {
        updateRecipes();
    }
}