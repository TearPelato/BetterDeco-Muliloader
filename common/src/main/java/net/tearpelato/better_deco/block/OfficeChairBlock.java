package net.tearpelato.better_deco.block;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.tearpelato.better_deco.blockentity.OfficeChairBlockEntity;
import net.tearpelato.better_deco.entity.custom.SeatEntity;
import net.tearpelato.better_deco.registries.ModBlockEntities;
import net.tearpelato.craftcorelib.api.world.level.blockentity.CoreHorizontalBlockEntity;
import net.tearpelato.craftcorelib.api.world.level.client.shape.VoxelShapeHelper;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class OfficeChairBlock extends CoreHorizontalBlockEntity {
    public static final MapCodec<OfficeChairBlock> CODEC = RecordCodecBuilder.mapCodec(builder->{
        return builder.group(DyeColor.CODEC.fieldOf("dye_color").forGetter(block->{
            return block.color;
        }), propertiesCodec()).apply(builder,OfficeChairBlock::new);
    });

    public final ImmutableMap<BlockState, VoxelShape> SHAPES;
    public final DyeColor color;


    public OfficeChairBlock(DyeColor color,Properties properties) {
        super(properties);
        this.color = color;
        this.SHAPES = this.generateShapes(this.getStateDefinition().getPossibleStates());
    }

    public DyeColor getColor() {
        return color;
    }

    @Override
    protected ImmutableMap<BlockState, VoxelShape> generateShapes(ImmutableList<BlockState> states) {

        final VoxelShape[] SEAT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(0,10,0,16,12,16), Direction.NORTH));
        final VoxelShape[] BACK = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(0,12,14,16,28,16), Direction.NORTH));
        final VoxelShape[] ARMREST_RIGHT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(-4,17,1,0,18,15), Direction.NORTH));
        final VoxelShape[] ARMREST_LEFT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(16,17,1,20,18,16), Direction.NORTH));
        final VoxelShape[] ARMREST_RIGHT_SUPPORT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(-2,9,7,0,17,9), Direction.NORTH));
        final VoxelShape[] ARMREST_LEFT_SUPPORT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(16,9,7,18,17,9), Direction.NORTH));
        final VoxelShape[] SUPPORT = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(0,9,7,16,10,9), Direction.NORTH));
        final VoxelShape[] BASE = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(3,7,3,13,10,13), Direction.NORTH));
        final VoxelShape[] CYLINDER = VoxelShapeHelper.getRotatedShapes(VoxelShapeHelper.rotate(Block.box(6,3,6,10,7,10), Direction.NORTH));



       ImmutableMap.Builder<BlockState, VoxelShape> builder = new ImmutableMap.Builder<>();
        for(BlockState state : states){
            Direction direction = state.getValue(DIRECTION);
            List<VoxelShape> shapes = new ArrayList<>();
            shapes.add(SEAT[direction.get2DDataValue()]);
            shapes.add(BACK[direction.get2DDataValue()]);
            shapes.add(ARMREST_RIGHT[direction.get2DDataValue()]);
            shapes.add(ARMREST_LEFT[direction.get2DDataValue()]);
            shapes.add(ARMREST_RIGHT_SUPPORT[direction.get2DDataValue()]);
            shapes.add(ARMREST_LEFT_SUPPORT[direction.get2DDataValue()]);
            shapes.add(SUPPORT[direction.get2DDataValue()]);
            shapes.add(BASE[direction.get2DDataValue()]);
            shapes.add(CYLINDER[direction.get2DDataValue()]);

            builder.put(state, VoxelShapeHelper.combine(shapes));
        }


        return builder.build();
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        return SeatEntity.create(level,pos,0.2,player,state.getValue(DIRECTION));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter getter, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected VoxelShape getOcclusionShape(BlockState state, BlockGetter level, BlockPos pos) {
        return Shapes.empty();
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new OfficeChairBlockEntity(blockPos, blockState);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (!level.isClientSide) return null;
        return type == ModBlockEntities.OFFICE_CHAIR.get()
                ? (lvl, pos, st, be) -> ((OfficeChairBlockEntity) be).clientTick()
                : null;
    }


    @Override
    protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
        return true;
    }

    @Override
    protected float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
        return 1.0F;
    }
}
