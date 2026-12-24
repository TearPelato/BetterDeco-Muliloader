package net.tearpelato.better_deco.block;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.tearpelato.craftcorelib.api.world.level.block.BaseHorizontalBlock;
import net.tearpelato.craftcorelib.api.world.level.client.shape.VoxelShapeHelper;

import java.util.ArrayList;
import java.util.List;

public class DeskBlock extends BaseHorizontalBlock
{
    public static final EnumProperty<Type> TYPE = EnumProperty.create("type", Type.class);

    private final WoodType woodType;
    public final ImmutableMap<BlockState, VoxelShape> SHAPES;

    public DeskBlock(Properties properties, WoodType type)
    {
        super(properties);
        this.woodType = type;
        this.registerDefaultState(this.getStateDefinition().any().setValue(DIRECTION, Direction.NORTH).setValue(TYPE, Type.SINGLE));
        SHAPES = this.generateShapes(this.getStateDefinition().getPossibleStates());
    }

    public WoodType getWoodType() {
        return woodType;
    }

    protected ImmutableMap<BlockState, VoxelShape> generateShapes(ImmutableList<BlockState> states)
    {
        final VoxelShape[] DESK_TOP = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(0, 14, 0, 16, 16, 16), Direction.NORTH));
        final VoxelShape[] DESK_BACK_SINGLE = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(3, 7, 13, 13, 14, 14), Direction.NORTH));
        final VoxelShape[] DESK_BACK_MIDDLE = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(0,7,13,16,14,14),Direction.NORTH));
        final VoxelShape[] DESK_BACK_LEFT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(0,7,13,13,14,14),Direction.NORTH));
            final VoxelShape[] DESK_BACK_RIGHT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(2,7,13,16,14,14),Direction.NORTH));
        final VoxelShape[] DESK_LEFT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(13, 10, 3, 14, 14, 13), Direction.NORTH));
        final VoxelShape[] DESK_RIGHT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(2,10,3, 3, 14, 13), Direction.NORTH));

        final VoxelShape[] DESK_LEG_LEFT_1 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(13, 0, 13, 15, 14, 15), Direction.NORTH));
        final VoxelShape[] DESK_LEG_LEFT_2 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(13, 0, 1, 15,14, 3), Direction.NORTH));

        final VoxelShape[] DESK_LEG_RIGHT_1 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(1,0,13,3,14,15),Direction.NORTH));
        final VoxelShape[] DESK_LEG_RIGHT_2 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(1,0,1,3,14,3),Direction.NORTH));


        ImmutableMap.Builder<BlockState, VoxelShape> builder = new ImmutableMap.Builder<>();
        for(BlockState state : states)
        {
            Direction direction = state.getValue(DIRECTION);
            Type type = state.getValue(TYPE);
            List<VoxelShape> shapes = new ArrayList<>();
            shapes.add(DESK_TOP[direction.get2DDataValue()]);
            switch(type)
            {
                case SINGLE:
                    shapes.add(DESK_LEFT[direction.get2DDataValue()]);
                    shapes.add(DESK_RIGHT[direction.get2DDataValue()]);
                    shapes.add(DESK_LEG_LEFT_1[direction.get2DDataValue()]);
                    shapes.add(DESK_LEG_LEFT_2[direction.get2DDataValue()]);
                    shapes.add(DESK_LEG_RIGHT_1[direction.get2DDataValue()]);
                    shapes.add(DESK_LEG_RIGHT_2[direction.get2DDataValue()]);
                    shapes.add(DESK_BACK_SINGLE[direction.get2DDataValue()]);
                    break;
                case LEFT:
                    shapes.add(DESK_LEFT[direction.get2DDataValue()]);
                    shapes.add(DESK_LEG_LEFT_1[direction.get2DDataValue()]);
                    shapes.add(DESK_LEG_LEFT_2[direction.get2DDataValue()]);
                    shapes.add(DESK_BACK_LEFT[direction.get2DDataValue()]);
                    break;
                case RIGHT:
                    shapes.add(DESK_RIGHT[direction.get2DDataValue()]);
                    shapes.add(DESK_LEG_RIGHT_1[direction.get2DDataValue()]);
                    shapes.add(DESK_LEG_RIGHT_2[direction.get2DDataValue()]);
                    shapes.add(DESK_BACK_RIGHT[direction.get2DDataValue()]);
                    break;
                case MIDDLE:
                    shapes.add(DESK_BACK_MIDDLE[direction.get2DDataValue()]);
                    break;
            }
            builder.put(state, VoxelShapeHelper.combineAll(shapes));
        }
        return builder.build();
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter reader, BlockPos pos, CollisionContext context)
    {
        return SHAPES.get(state);
    }

    @Override
    public VoxelShape getOcclusionShape(BlockState state, BlockGetter reader, BlockPos pos)
    {
        return SHAPES.get(state);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState newState, LevelAccessor level, BlockPos pos, BlockPos newPos)
    {
        Direction dir = state.getValue(DIRECTION);
        boolean left = this.isDesk(level, pos, dir.getCounterClockWise(), dir);
        boolean right = this.isDesk(level, pos, dir.getClockWise(), dir);
        if(left && right)
        {
            return state.setValue(TYPE, Type.MIDDLE);
        }
        if(left)
        {
            return state.setValue(TYPE, Type.RIGHT);
        }
        if(right)
        {
            return state.setValue(TYPE, Type.LEFT);
        }
        return state.setValue(TYPE, Type.SINGLE);
    }

    private boolean isDesk(LevelAccessor level, BlockPos source, Direction checkDirection, Direction tableDirection)
    {
        BlockState state = level.getBlockState(source.relative(checkDirection));
        return state.getBlock() instanceof DeskBlock;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        super.createBlockStateDefinition(builder);
        builder.add(TYPE);
    }

    public enum Type implements StringRepresentable
    {
        SINGLE("single"),
        LEFT("left"),
        RIGHT("right"),
        MIDDLE("middle");

        private final String id;

        Type(String id)
        {
            this.id = id;
        }

        @Override
        public String getSerializedName()
        {
            return id;
        }

        @Override
        public String toString()
        {
            return id;
        }
    }

}
