package net.tearpelato.better_deco.block;


import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.tearpelato.better_deco.entity.custom.SeatEntity;
import net.tearpelato.craftcorelib.api.world.level.block.BaseHorizontalBlock;
import net.tearpelato.craftcorelib.api.world.level.client.shape.VoxelShapeHelper;

import java.util.ArrayList;
import java.util.List;

public class StoolBlock extends BaseHorizontalBlock {
    public final ImmutableMap<BlockState, VoxelShape> SHAPES;

    private DyeColor color;
    public StoolBlock(DyeColor color,Properties properties) {
        super(properties);
        this.color = color;
        this.registerDefaultState(this.getStateDefinition().any().setValue(DIRECTION, Direction.NORTH));
        SHAPES = this.generateShapes(this.getStateDefinition().getPossibleStates());
    }

    public DyeColor getColor() {
        return color;
    }

    @Override
    protected ImmutableMap<BlockState, VoxelShape> generateShapes(ImmutableList<BlockState> states) {
        final VoxelShape[] SEAT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(2,10,2,14,12,14), Direction.NORTH));
        final VoxelShape[] LEFT_LEG_1 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(11,0,11,13,10,13), Direction.NORTH));
        final VoxelShape[] LEFT_LEG_2 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(11,0,3,13,10,5), Direction.NORTH));
        final VoxelShape[] RIGHT_LEG_1 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(3,0,11,5,10,13), Direction.NORTH));
        final VoxelShape[] RIGHT_LEG_2 = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(3,0,3,5,10,5), Direction.NORTH));


        ImmutableMap.Builder<BlockState, VoxelShape> builder = new ImmutableMap.Builder<>();
        for(BlockState state : states)
        {
            Direction direction = state.getValue(DIRECTION);
            List<VoxelShape> shapes = new ArrayList<>();
            shapes.add(SEAT[direction.get2DDataValue()]);
            shapes.add(LEFT_LEG_1[direction.get2DDataValue()]);
            shapes.add(LEFT_LEG_2[direction.get2DDataValue()]);
            shapes.add(RIGHT_LEG_1[direction.get2DDataValue()]);
            shapes.add(RIGHT_LEG_2[direction.get2DDataValue()]);
            builder.put(state, VoxelShapeHelper.combineAll(shapes));
        }
        return builder.build();
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
       return SeatEntity.create(level,pos,0.3, player, state.getValue(DIRECTION));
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


}

