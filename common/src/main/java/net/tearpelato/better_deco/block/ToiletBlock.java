package net.tearpelato.better_deco.block;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.tearpelato.craftcorelib.api.world.level.block.BaseHorizontalBlock;
import net.tearpelato.better_deco.blockentity.ToiletBlockEntity;
import net.tearpelato.better_deco.entity.custom.SeatEntity;
import net.tearpelato.better_deco.registries.ModEntities;
import net.tearpelato.craftcorelib.api.world.level.blockentity.fluid.FluidContainerBlockEntity;
import net.tearpelato.craftcorelib.api.world.level.client.shape.VoxelShapeHelper;
import net.tearpelato.craftcorelib.api.world.level.client.util.fluid.FluidInteractionUtil;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

public class ToiletBlock extends BaseHorizontalBlock implements SimpleWaterloggedBlock, EntityBlock {
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final BooleanProperty HAS_WATER = ModBlockStateProperties.HAS_WATER;
    private WoodType woodType;
    private final ImmutableMap<BlockState, VoxelShape> shapesByState;


    public ToiletBlock(WoodType type,Properties properties) {
        super(properties);
        this.woodType = type;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(DIRECTION, Direction.SOUTH)
                .setValue(HAS_WATER, false));
        this.shapesByState = generateShapes(this.getStateDefinition().getPossibleStates());
    }

    public WoodType getWoodType() {
        return woodType;
    }

    @Override
    protected ImmutableMap<BlockState, VoxelShape> generateShapes(ImmutableList<BlockState> states) {
        ImmutableMap.Builder<BlockState, VoxelShape> builder = ImmutableMap.builder();
        for (BlockState state : states) {
            Direction dir = state.getValue(DIRECTION);

            VoxelShape base = createShape(3, 0, 7, 13, 3, 16, dir);   // piedistallo
            VoxelShape bowlLower = createShape(3, 3, 4, 13, 6, 13, dir);   // corpo/vaso basso
            VoxelShape tankBack = createShape(3, 3, 13, 13, 14, 16, dir); // schienale/cassetta
            VoxelShape tankTop = createShape(2, 14, 12, 14, 16, 17, dir);// coperchio cassetta
            VoxelShape seatRimRight = createShape(10, 6, 4, 13, 8, 13, dir);  // bordo sedile destro
            VoxelShape seatRimLeft = createShape(3, 6, 4, 6, 8, 13, dir);    // bordo sedile sinistro
            VoxelShape seatRimFront = createShape(6, 6, 4, 10, 8, 7, dir);    // bordo sedile frontale

            builder.put(state, VoxelShapeHelper.combineAll(Arrays.asList(base, bowlLower, tankBack, tankTop, seatRimRight, seatRimLeft, seatRimFront)));
        }
        return builder.build();
    }

    private VoxelShape createShape(double x1, double y1, double z1, double x2, double y2, double z2, Direction dir) {
        VoxelShape[] rotated = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(x1, y1, z1, x2, y2, z2), Direction.NORTH));
        return rotated[dir.get2DDataValue()];
    }


    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if(!level.isClientSide()) {
            Entity entity = null;
            List<SeatEntity> entities = level.getEntities(ModEntities.SEAT_ENTITY.get(), new AABB(pos), toilet -> true);
            if(entities.isEmpty()) {
                entity = ModEntities.SEAT_ENTITY.get().spawn(((ServerLevel) level), pos, MobSpawnType.TRIGGERED);
            } else {
                entity = entities.get(0);
            }

            player.startRiding(entity);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        Item item = stack.getItem();
        Fluid fluidInStack = FluidInteractionUtil.getFluidFromItemStack(stack);
        boolean isEmptyBucket = item == Items.BUCKET;
        boolean isFilledFluidBucket = fluidInStack != Fluids.EMPTY;

        if (!isEmptyBucket && !isFilledFluidBucket) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (world.isClientSide) return ItemInteractionResult.SUCCESS;
        BlockEntity be = world.getBlockEntity(pos);
        if (!(be instanceof ToiletBlockEntity sink)) return ItemInteractionResult.FAIL;
        if (stack.isEmpty() && player.isCrouching()) {
            sink.drain();
            return ItemInteractionResult.sidedSuccess(world.isClientSide);
        }

        if (isEmptyBucket) return handleBucket(sink, player, hand, stack);
        return fillFromItemStack(sink, player, hand, stack);
    }

    private ItemInteractionResult fillFromNearbyFluid(ToiletBlockEntity sink, Level world, BlockPos pos) {
        FluidState fs = world.getFluidState(pos.below(2));
        if (!fs.isSource() || fs.isEmpty()) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        Fluid fluid = fs.getType();
        if (fluid != Fluids.WATER) return ItemInteractionResult.FAIL;
        return sink.addFluid(fluid) ? ItemInteractionResult.SUCCESS : ItemInteractionResult.FAIL;

    }

    private ItemInteractionResult fillFromItemStack(ToiletBlockEntity sink, Player player, InteractionHand hand, ItemStack stack) {
        Fluid fluid = FluidInteractionUtil.getFluidFromItemStack(stack);
        if (fluid == Fluids.EMPTY || stack.getItem() == Items.BUCKET) return ItemInteractionResult.FAIL;
        if (fluid != Fluids.WATER) return ItemInteractionResult.FAIL;
        boolean success = sink.addFluid(fluid);
        if (success && !player.isCreative()) player.setItemInHand(hand, Items.BUCKET.getDefaultInstance());
        return success ? ItemInteractionResult.SUCCESS : ItemInteractionResult.FAIL;
    }

    private ItemInteractionResult handleBucket(ToiletBlockEntity sink, Player player, InteractionHand hand, ItemStack stack) {
        if (sink.isEmpty() || sink.getAmount() < FluidContainerBlockEntity.BUCKET_VOLUME) return ItemInteractionResult.FAIL;
        Fluid fluid = sink.getFluid();
        Item filledBucket = fluid.getBucket();
        if (filledBucket == Items.AIR) return ItemInteractionResult.FAIL;
        sink.removeFluid(FluidContainerBlockEntity.BUCKET_VOLUME);
        if (!player.isCreative()) {
            ItemStack newStack = filledBucket.getDefaultInstance();
            stack.shrink(1);
            if (stack.isEmpty()) player.setItemInHand(hand, newStack);
            else if (!player.getInventory().add(newStack)) player.drop(newStack, false);
        }
        return ItemInteractionResult.SUCCESS;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new ToiletBlockEntity(blockPos, blockState);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shapesByState.get(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(DIRECTION, WATERLOGGED, HAS_WATER);
    }

}