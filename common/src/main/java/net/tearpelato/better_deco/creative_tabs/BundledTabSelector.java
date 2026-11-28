package net.tearpelato.better_deco.creative_tabs;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.tearpelato.craftcorelib.api.event.screen.ScreenRenderEvent;
import net.tearpelato.craftcorelib.mixin.ScreenAccessor;
import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.mixin.access.CreativeModeInventoryScreenAccessor;
import net.tearpelato.better_deco.platform.Services;
import net.tearpelato.better_deco.registries.ModBundledTabs;
import net.tearpelato.better_deco.registries.ModCreativeTabs;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;

/**
 * BundledTabs from VanillaBackport, used with BlackGear's permission.
 * @author BlackGear
 */
public class BundledTabSelector {
    private static final Identifier SELECTOR_BAR =
            Constants.id("textures/gui/tab_selector/interface.png");
    private static final int VISIBLE_CATEGORIES = 5;

    private static BundledTabSelector instance;

    public static BundledTabSelector bootstrap() {
        if (instance == null) instance = new BundledTabSelector();
        return instance;
    }

    private int guiLeft;
    private int guiTop;
    private int scroll;

    private AbstractWidget scrollUpButton;
    private AbstractWidget scrollDownButton;

    private List<BundledTabs> bundles = new ArrayList<>();
    private CreativeModeTab lastTab;
    private int itemCount;

    private BundledTabSelector() {

        this.bundles = ModBundledTabs.getFilters();

        ScreenRenderEvent.INIT.register(screen -> {
            if (screen instanceof CreativeModeInventoryScreen creativeScreen) {
                this.guiLeft = Services.CLIENT.getGuiLeft(creativeScreen);
                this.guiTop = Services.CLIENT.getGuiTop(creativeScreen);
                this.bundles.forEach(BundledTabs::deselect);
                this.injectWidgets(creativeScreen);
            }
        });

        ScreenRenderEvent.AFTER_RENDER_BACKGROUND.register(((screen, graphics, x, y, partialTicks) -> {
            if (screen instanceof CreativeModeInventoryScreen creativeScreen) {
                CreativeModeTab tab = CreativeModeInventoryScreenAccessor.getSelectedTab();
                if (this.lastTab != tab) {
                    this.onSwitchCreativeTab(tab,creativeScreen);
                    this.lastTab = tab;
                }

            }
        }));

        ScreenRenderEvent.BEFORE_RENDER_BACKGROUND.register((screen, graphics, mouseX, mouseY,partialTicks) -> {
            if (screen instanceof CreativeModeInventoryScreen creativeScreen) {
                this.renderBackground(creativeScreen, graphics);
            }
        });


        ScreenRenderEvent.SCROLL.register(this::onScroll);

        ScreenRenderEvent.ON_CLOSE.register(screen -> {
            if (screen instanceof CreativeModeInventoryScreen) {
                this.scrollUpButton = null;
                this.scrollDownButton = null;
                this.lastTab = null;
                this.bundles.forEach(bundle -> bundle.setVisible(false));
            }
        });

    }


    public boolean onScroll(double mouseX, double mouseY, double scrollY)
    {
        CreativeModeTab selectedTab = CreativeModeInventoryScreenAccessor.getSelectedTab();
        if(!this.isValidTab(selectedTab)) return false;
        if (mouseX >= this.guiLeft - 30 && mouseY >= this.guiTop + 2 && mouseX <= this.guiLeft && mouseY <= this.guiTop + 122) {
            if (!(scrollY < 0)) {
                if (this.scroll > 0) this.scroll--;
            } else {
                if (this.scroll < this.getMaxScroll()) this.scroll++;
            }

            this.updateWidgets();
            return true;
        }
        return false;
    }


    private void renderBackground(Screen screen, GuiGraphicsExtractor graphics) {
        if (screen instanceof CreativeModeInventoryScreen creativeScreen) {
            CreativeModeTab tab = CreativeModeInventoryScreenAccessor.getSelectedTab();

            if (this.isValidTab(tab)) {
                graphics.blit(RenderPipelines.GUI_TEXTURED,SELECTOR_BAR, this.guiLeft - 31, this.guiTop + 2, 5, 0, 27, 121,256,256);

            }

            if (this.lastTab != tab) {
                if (this.isValidTab(tab) && !this.isValidTab(this.lastTab)) {
                    this.bundles.forEach(BundledTabs::deselect);
                }

                this.onSwitchCreativeTab(tab, creativeScreen);
                this.lastTab = tab;
            }
        }
    }

    private List<BundledTabs> getActiveBundles() {
        return this.bundles.stream()
                .filter(tab -> !tab.isEmpty())
                .collect(Collectors.toList());
    }

    private void injectWidgets(CreativeModeInventoryScreen screen) {
        ScreenAccessor widgets = (ScreenAccessor) screen;

        this.bundles.forEach(bundle -> {
            Tab tab = new Tab(this.guiLeft - 26, this.guiTop + 7, bundle, button -> {
                if (bundle.isSelected()) {
                    bundle.deselect();
                } else {
                    this.bundles.forEach(BundledTabs::deselect);
                    bundle.select();
                }
                this.updateItems(screen);
            });

            tab.visible = false;
            widgets.callAddRenderableWidget(tab);
        });

        this.scrollUpButton = new ScrollButton(this.guiLeft - 27, this.guiTop + 6, 34, button -> {
            if (this.scroll > 0) this.scroll--;
            this.updateWidgets();
        });
        this.scrollDownButton = new ScrollButton(this.guiLeft - 27, this.guiTop + 107, 54, button -> {
            if (this.scroll < this.getMaxScroll()) this.scroll++;
            this.updateWidgets();
        });

        widgets.callAddRenderableWidget(this.scrollUpButton);
        widgets.callAddRenderableWidget(this.scrollDownButton);

        this.onSwitchCreativeTab(CreativeModeInventoryScreenAccessor.getSelectedTab(), screen);
    }


    private int getMaxScroll() {
        return Math.max(0, this.getActiveBundles().size() - VISIBLE_CATEGORIES);
    }

    private void updateItems(CreativeModeInventoryScreen screen) {
        LinkedHashSet<ItemStack> display = new LinkedHashSet<>();

        if (!this.hasSelectedBundle()) {
            ModCreativeTabs.BETTER_DECO.get().getDisplayItems().forEach(stack -> display.add(stack.copy()));
        } else {
            this.bundles.stream()
                    .filter(BundledTabs::isSelected)
                    .forEach(bundle -> {
                        for (ItemStack stack : bundle.getDisplayItems()) {
                            if (!stack.isEmpty()) {
                                display.add(stack.copy());
                            }
                        }
                    });
        }

        NonNullList<ItemStack> items = screen.getMenu().items;
        items.clear();
        items.addAll(display);
        screen.getMenu().scrollTo(0);
    }

    private void updateWidgets() {
        this.getActiveBundles().forEach(bundle -> bundle.setVisible(false));

        for (int i = this.scroll; i < this.scroll + VISIBLE_CATEGORIES && i < this.bundles.size(); i++) {
            BundledTabs bundle = this.getActiveBundles().get(i);
            bundle.setY(this.guiTop + 18 * (i - this.scroll) + 18);
            bundle.setVisible(true);
        }

        boolean isValidTab = this.isValidTab(CreativeModeInventoryScreenAccessor.getSelectedTab());

        this.scrollUpButton.visible = isValidTab && this.scroll > 0;
        this.scrollDownButton.visible = isValidTab && this.scroll < this.getMaxScroll();
    }

    private void onSwitchCreativeTab(CreativeModeTab tab, CreativeModeInventoryScreen screen) {
        if (this.isValidTab(tab)) {
            this.updateWidgets();
            this.updateItems(screen);
        } else {
            this.scrollUpButton.visible = false;
            this.scrollDownButton.visible = false;
            this.bundles.forEach(bundle -> bundle.setVisible(false));
        }
    }

    private boolean isValidTab(CreativeModeTab tab) {
        return tab == ModCreativeTabs.BETTER_DECO.get();
    }

    private boolean hasSelectedBundle() {
        return this.bundles.stream().anyMatch(BundledTabs::isSelected);
    }

    public static class Tab extends Button {
        private final BundledTabs bundle;

        public Tab(int x, int y, BundledTabs bundle, OnPress onPress) {
            super(x, y, 16, 16, Component.empty(), onPress, DEFAULT_NARRATION);
            this.bundle = bundle;
            bundle.setContentTab(this);
            this.setTooltip(Tooltip.create(bundle.getTooltip()));
        }

        @Override
        protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
            graphics.pose().pushMatrix();
            graphics.pose().translate(0.0F, 0.0F);
            this.renderSelected(graphics);
            graphics.item(this.bundle.getIcon(), this.getX(), this.getY());
            graphics.pose().popMatrix();
            this.renderHighlight(graphics);
        }


        private void renderSelected(GuiGraphicsExtractor graphics) {
            if (this.bundle.isSelected()) {
                graphics.blit(RenderPipelines.GUI_TEXTURED,SELECTOR_BAR, this.getX() - 8, this.getY() - 1, 38, 24, 30, 19,256,256);
            }
        }

        private void renderHighlight(GuiGraphicsExtractor graphics) {
            if (this.isHovered() && !this.bundle.isSelected()) {
                graphics.pose().pushMatrix();
                graphics.pose().translate(0.0F, 0.0F);
                RenderSystem.disableScissorForRenderTypeDraws();
                graphics.blit(RenderPipelines.GUI_TEXTURED,SELECTOR_BAR, this.getX(), this.getY(), 33,44, 16, 16,256,256);
                RenderSystem.disableScissorForRenderTypeDraws();
                graphics.pose().popMatrix();
            }
        }


    }

    public static class ScrollButton extends Button {
        private final int uOffset;

        private ScrollButton(int x, int y, int uOffset, OnPress onPress) {
            super(x, y, 18, 11, Component.empty(), onPress, DEFAULT_NARRATION);
            this.uOffset = uOffset;
        }

        @Override
        protected void extractContents(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i1, float v) {
            int textureY = this.isHovered ? 12:0;
            guiGraphicsExtractor.pose().pushMatrix();
            guiGraphicsExtractor.pose().translate(0.0F, 0.0F);
            guiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED,SELECTOR_BAR, this.getX(), this.getY(), this.uOffset, textureY, 18, 11,256,256);
            guiGraphicsExtractor.pose().popMatrix();
        }
    }
}