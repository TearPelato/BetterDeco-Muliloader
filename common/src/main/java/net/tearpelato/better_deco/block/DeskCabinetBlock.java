package net.tearpelato.better_deco.block;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.tearpelato.better_deco.blockentity.DeskCabinetBlockEntity;
import net.tearpelato.craftcorelib.api.world.level.blockentity.BasicLootBlockEntity;
import net.tearpelato.craftcorelib.api.world.level.client.shape.VoxelShapeHelper;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DeskCabinetBlock extends DeskBlock implements EntityBlock {

    private WoodType woodType;

    public DeskCabinetBlock(Properties properties, WoodType type)
    {
        super(properties,type);
        this.woodType = type;
        this.registerDefaultState(this.getStateDefinition().any().setValue(DIRECTION, Direction.NORTH).setValue(TYPE, Type.SINGLE));
    }

    public WoodType getWoodType() {
        return woodType;
    }

    @Override
    protected ImmutableMap<BlockState, VoxelShape> generateShapes(ImmutableList<BlockState> states)
    {
        final VoxelShape[] DESK_TOP = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(0, 14, 0, 16, 16, 16), Direction.SOUTH));
        final VoxelShape[] DESK_DRAWER = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(3,3,2, 13, 14, 13), Direction.SOUTH));
        final VoxelShape[] DESK_LEFT_1 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(13, 0, 13, 15, 14, 15), Direction.SOUTH));
        final VoxelShape[] DESK_LEFT_2 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(13, 0, 1, 15, 14, 3), Direction.SOUTH));
        final VoxelShape[] DESK_RIGHT_1 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(1,0,13, 3, 14, 15), Direction.SOUTH));
        final VoxelShape[] DESK_RIGHT_2 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(1,0,1, 3, 14, 3), Direction.SOUTH));

        ImmutableMap.Builder<BlockState, VoxelShape> builder = new ImmutableMap.Builder<>();
        for(BlockState state : states)
        {
            Direction direction = state.getValue(DIRECTION);
            Type type = state.getValue(TYPE);
            List<VoxelShape> shapes = new ArrayList<>();
            shapes.add(DESK_TOP[direction.get2DDataValue()]);
            shapes.add(DESK_DRAWER[direction.get2DDataValue()]);

            switch(type)
            {
                case SINGLE:
                    shapes.add(DESK_TOP[direction.get2DDataValue()]);
                    shapes.add(DESK_DRAWER[direction.get2DDataValue()]);
                    shapes.add(DESK_LEFT_1[direction.get2DDataValue()]);
                    shapes.add(DESK_LEFT_2[direction.get2DDataValue()]);
                    shapes.add(DESK_RIGHT_1[direction.get2DDataValue()]);
                    shapes.add(DESK_RIGHT_2[direction.get2DDataValue()]);
                    break;
                case LEFT:
                    shapes.add(DESK_RIGHT_1[direction.get2DDataValue()]);
                    shapes.add(DESK_RIGHT_2[direction.get2DDataValue()]);
                    break;
                case RIGHT:
                    shapes.add(DESK_LEFT_1[direction.get2DDataValue()]);
                    shapes.add(DESK_LEFT_2[direction.get2DDataValue()]);
                    break;
            }
            builder.put(state, VoxelShapeHelper.combineAll(shapes));
        }
        return builder.build();
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult result)
    {
        if(state.getValue(DIRECTION).getOpposite() == result.getDirection())
        {
            if(!level.isClientSide())
            {
                if(level.getBlockEntity(pos) instanceof DeskCabinetBlockEntity blockEntity)
                {
                    player.openMenu(blockEntity);
                }
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
    {
        if(level.getBlockEntity(pos) instanceof BasicLootBlockEntity blockEntity)
        {
            blockEntity.updateOpenerCount();
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        super.createBlockStateDefinition(builder);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state)
    {
        return new DeskCabinetBlockEntity(pos, state);
    }
}