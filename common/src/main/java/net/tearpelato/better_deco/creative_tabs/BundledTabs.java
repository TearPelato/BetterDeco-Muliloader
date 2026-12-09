package net.tearpelato.better_deco.creative_tabs;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/**
 * BundledTabs from VanillaBackport, used with BlackGear's permission.
 * @author BlackGear
 */
public class BundledTabs {
    private final Component tooltip;
    private final Supplier<ItemStack> iconSupplier;
    private @Nullable ItemStack icon;
    private final List<ItemStack> displayItems;
    private final @Nullable BiConsumer<HolderLookup.Provider, Output> provider;
    private boolean populated;
    private @Nullable BundledTabSelector.Tab tab;
    private boolean selected;

    private BundledTabs(Component tooltip, Supplier<ItemStack> iconSupplier, List<ItemStack> staticItems, @Nullable BiConsumer<HolderLookup.Provider, Output> provider) {
        this.tooltip = tooltip;
        this.iconSupplier = iconSupplier;
        this.displayItems = staticItems;
        this.provider = provider;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Component getTooltip() {
        return this.tooltip;
    }

    public ItemStack getIcon() {
        if (this.icon == null) {
            this.icon = this.iconSupplier.get();
        }
        return this.icon;
    }

    public List<ItemStack> getDisplayItems() {
        return Collections.unmodifiableList(this.displayItems);
    }

    public boolean isEmpty() {
        return this.displayItems.isEmpty();
    }

    public void select() {
        this.selected = true;
    }

    public void deselect() {
        this.selected = false;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setContentTab(@Nullable BundledTabSelector.Tab tab) {
        this.tab = tab;
    }

    public void setVisible(boolean visible) {
        if (this.tab != null) this.tab.setVisible(visible);
    }

    public void setY(int y) {
        if (this.tab != null) this.tab.setY(y);
    }


    public void populate(HolderLookup.Provider provider) {
        if (this.populated || this.provider == null) return;
        this.provider.accept(provider, new Output() {
            @Override
            public void accept(ItemLike item) {
                displayItems.add(new ItemStack(item));
            }

            @Override
            public void accept(ItemStack stack) {
                if (stack != null && !stack.isEmpty()) {
                    displayItems.add(stack.copyWithCount(1));
                }
            }

            @Override
            public void accept(TagKey<Item> tag) {
                var opt = provider.lookupOrThrow(Registries.ITEM).get(tag);
                opt.ifPresent(holderSet -> {
                    for (Holder<Item> holder : holderSet) {
                        displayItems.add(new ItemStack(holder));
                    }
                });
            }
        });
        this.populated = true;
    }

    public static class Builder {
        private Component title;
        private Supplier<ItemStack> icon = () -> ItemStack.EMPTY;
        private BiConsumer<HolderLookup.Provider, Output> provider;

        public Builder title(Component title) {
            this.title = title;
            return this;
        }

        public Builder icon(ItemStack icon) {
            this.icon = ()-> icon;
            return this;
        }

        public Builder icon(Supplier<ItemStack> icon) {
            this.icon = icon;
            return this;
        }

        public Builder displayItems(BiConsumer<HolderLookup.Provider, Output> provider) {
            this.provider = provider;
            return this;
        }

        public BundledTabs build() {
            if (this.title == null) this.title = Component.empty();
            return new BundledTabs(this.title, this.icon, new ArrayList<>(), this.provider);
        }
    }

    public interface Output {
        void accept(ItemLike item);
        void accept(ItemStack stack);
        void accept(TagKey<Item> tag);

    }
}