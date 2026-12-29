package net.tearpelato.better_deco.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.tearpelato.better_deco.registries.ModBlockEntities;

public class PanBlockEntity extends BlockEntity {

    private final RecipeManager.CachedCheck<SingleRecipeInput, CampfireCookingRecipe> recipes = RecipeManager.createCheck(RecipeType.CAMPFIRE_COOKING);
    private ItemStack item = ItemStack.EMPTY;
    private int progress;
    private int total;

    public PanBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.PAN.get(), pos, state);
    }

    public ItemStack getItem() {
        return item;
    }

    public boolean insert(Player player, ItemStack stack) {
        if (level == null || !item.isEmpty()) return false;
        var recipe = recipes.getRecipeFor(new SingleRecipeInput(stack), level);
        if (recipe.isEmpty()) return false;
        if (!level.isClientSide) {
            total = recipe.get().value().getCookingTime();
            progress = 0;
            item = stack.consumeAndReturn(1, player);
            sync();
        }
        return true;
    }

    public ItemStack remove() {
        ItemStack result = item;
        item = ItemStack.EMPTY;
        progress = 0;
        total = 0;
        sync();
        return result;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, PanBlockEntity pan) {
        if (pan.total <= 0) return;
        pan.setChanged();
        if (++pan.progress < pan.total) return;

        SingleRecipeInput input = new SingleRecipeInput(pan.item);
        pan.recipes.getRecipeFor(input, level).ifPresent(recipe ->
                pan.item = recipe.value().assemble(input, level.registryAccess()));
        pan.total = 0;
        pan.sync();
    }

    private void sync() {
        setChanged();
        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Item", item.saveOptional(registries));
        tag.putInt("Progress", progress);
        tag.putInt("Total", total);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        item = ItemStack.parseOptional(registries, tag.getCompound("Item"));
        progress = tag.getInt("Progress");
        total = tag.getInt("Total");
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
