package net.tearpelato.better_deco.block;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.tearpelato.better_deco.block.type.MetalType;
import net.tearpelato.better_deco.util.ModTags;
import net.tearpelato.craftcorelib.api.world.level.block.BaseHorizontalBlock;

import java.util.Map;

public class StoveBlock extends BaseHorizontalBlock {
    public final MetalType type;

    public StoveBlock(MetalType type, Properties properties) {
        super(properties);
        this.type = type;
    }

    public MetalType getType() {
        return type;
    }

    @Override
    protected Map<BlockState, VoxelShape> generateShapes(ImmutableList<BlockState> states) {
        final VoxelShape SHAPE = Block.box(0,0,0,16,1,16);

        ImmutableMap.Builder<BlockState, VoxelShape> builder = new ImmutableMap.Builder<>();

        for(BlockState state : states) {
            builder.put(state, SHAPE);
        }

        return builder.build();
    }


    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return level.getBlockState(pos.below()).is(ModTags.Blocks.STOVE_PLACEABLE);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = super.getShape(state, level, pos, context);
        return level.getBlockState(pos.above()).getBlock() instanceof PanBlock
                ? Shapes.or(shape, Block.box(3, 1, 3, 13, 4, 13))
                : shape;
    }
}
