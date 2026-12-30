package net.tearpelato.better_deco.block;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.tearpelato.better_deco.blockentity.CalendarBlockEntity;
import net.tearpelato.craftcorelib.api.world.level.blockentity.CoreHorizontalBlockEntity;
import net.tearpelato.craftcorelib.api.world.level.client.shape.VoxelShapeHelper;
import org.jetbrains.annotations.Nullable;

public class CalendarBlock extends CoreHorizontalBlockEntity {

    public static final MapCodec<CalendarBlock> CODEC = RecordCodecBuilder.mapCodec(builder-> {
        return builder.group(DyeColor.CODEC.fieldOf("color").forGetter(block-> {
            return block.color;
        }), propertiesCodec()).apply(builder, CalendarBlock::new);
    });

    public final DyeColor color;


    public CalendarBlock(DyeColor color, Properties properties) {
        super(properties);
        this.color = color;
    }

    public DyeColor getColor() {
        return color;
    }

    @Override
    protected ImmutableMap<BlockState, VoxelShape> generateShapes(ImmutableList<BlockState> states) {
       final VoxelShape[] SHAPE = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(2,0,15,14,10,16), Direction.NORTH));

        ImmutableMap.Builder<BlockState, VoxelShape> builder = new ImmutableMap.Builder<>();

        for(BlockState state : states) {

            Direction direction = state.getValue(DIRECTION);
            builder.put(state, SHAPE[direction.get2DDataValue()]);
        }

        return builder.build();
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new CalendarBlockEntity(blockPos, blockState);
    }
}
