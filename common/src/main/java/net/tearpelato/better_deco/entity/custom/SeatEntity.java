package net.tearpelato.better_deco.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.DismountHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.tearpelato.better_deco.ModConfigs;
import net.tearpelato.better_deco.block.OfficeChairBlock;
import net.tearpelato.better_deco.blockentity.OfficeChairBlockEntity;
import net.tearpelato.better_deco.registries.ModEntities;

import java.util.List;

public class SeatEntity extends Entity
{
    public SeatEntity(Level level)
    {
        super(ModEntities.SEAT_ENTITY.get(), level);
        this.noPhysics = true;
    }

    private SeatEntity(Level level, BlockPos source, double yOffset, Direction direction)
    {
        this(level);
        this.setPos(source.getX() + 0.5, source.getY() + yOffset, source.getZ() + 0.5);
        this.setRot(direction.getOpposite().toYRot(), 0F);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

    @Override
    public void tick()
    {
        super.tick();
        if(!this.level().isClientSide)
        {
            if(this.getPassengers().isEmpty() || this.level().isEmptyBlock(this.blockPosition()))
            {
                this.remove(RemovalReason.DISCARDED);
                this.level().updateNeighbourForOutputSignal(blockPosition(), this.level().getBlockState(blockPosition()).getBlock());
            }
        }

        if(!level().isClientSide && getFirstPassenger() instanceof ServerPlayer player)  {
            float strafe = player.xxa;
            if(strafe!= 0 && level().getBlockEntity(blockPosition()) instanceof OfficeChairBlockEntity chair) {
                chair.rotate((float)(strafe * ModConfigs.rotationSpeedOfficeChair.get()));
            }
        }
    }



    @Override
    protected void readAdditionalSaveData(CompoundTag compound) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag compound) {}

    @Override
    protected boolean canRide(Entity entity)
    {
        return true;
    }

    public static InteractionResult create(Level level, BlockPos pos, double yOffset, Player player, Direction direction)
    {
        if(!level.isClientSide())
        {
            List<SeatEntity> seats = level.getEntitiesOfClass(SeatEntity.class, new AABB(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1.0, pos.getY() + 1.0, pos.getZ() + 1.0));
            if(seats.isEmpty())
            {
                SeatEntity seat = new SeatEntity(level, pos, yOffset, direction);
                level.addFreshEntity(seat);
                player.startRiding(seat, false);
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public Vec3 getDismountLocationForPassenger(LivingEntity entity)
    {
        Direction original = this.getDirection();
        Direction[] offsets = {original, original.getClockWise(), original.getCounterClockWise(), original.getOpposite()};
        for(Direction dir : offsets)
        {
            Vec3 safeVec = DismountHelper.findSafeDismountLocation(entity.getType(), this.level(), this.blockPosition().relative(dir), false);
            if(safeVec != null)
            {
                return safeVec.add(0, 0.25, 0);
            }
        }
        return super.getDismountLocationForPassenger(entity);
    }

    @Override
    protected void addPassenger(Entity entity)
    {
        super.addPassenger(entity);
        entity.setYRot(this.getYRot());
    }

    @Override
    public void positionRider(Entity entity, Entity.MoveFunction function)
    {
        super.positionRider(entity, function);
        this.updateBody(entity);
    }

    @Override
    public void onPassengerTurned(Entity entity)
    {
        this.updateBody(entity);
    }

    private void updateBody(Entity passenger)
    {
        BlockPos pos = this.blockPosition();
        BlockState state = this.level().getBlockState(pos);

        if (state.getBlock() instanceof OfficeChairBlock
                && this.level().getBlockEntity(pos) instanceof OfficeChairBlockEntity chair)
        {
            float base = state.getValue(OfficeChairBlock.DIRECTION).getOpposite().toYRot();
            float swivel = this.level().isClientSide ? chair.getVisualRotation() : chair.getRawRotation();
            passenger.setYBodyRot(base - swivel);
            return;
        }

        float wrapped = Mth.wrapDegrees(passenger.getYRot() - this.getYRot());
        float clamped = Mth.clamp(wrapped, -90.0F, 90.0F);
        passenger.yRotO += clamped - wrapped;
        passenger.setYRot(passenger.getYRot() + clamped - wrapped);
        passenger.setYHeadRot(passenger.getYRot());
        passenger.setYBodyRot(this.getYRot() + clamped);
    }

}