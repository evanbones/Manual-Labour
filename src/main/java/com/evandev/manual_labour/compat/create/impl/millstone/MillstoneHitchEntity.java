package com.evandev.manual_labour.compat.create.impl.millstone;

import com.evandev.manual_labour.registry.ModCriteria;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class MillstoneHitchEntity extends Entity {
    private static final double HITCH_RANGE = 7.0;
    private static final double RING_GAP = 0.9;
    private static final double CORNER_CLEARANCE = 0.25;
    private static final double RING_TOLERANCE = 0.75;
    private static final float DEGREES_PER_RPM = 0.3F;
    private static final float TURN_RATE = 20.0F;
    private static final int SEARCH_INTERVAL = 20;
    private static final int ORPHAN_TICKS = 200;
    private static final int STALL_TICKS = 10;

    @Nullable
    private Mob turner;
    private int orphanTicks;
    private int stallTicks;

    public MillstoneHitchEntity(EntityType<? extends MillstoneHitchEntity> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public static boolean tryHitch(MillstoneBlockEntity millstone, Player player) {
        if (!(millstone.getLevel() instanceof ServerLevel level)) {
            return false;
        }
        BlockPos master = millstone.getBlockPos();
        if (find(level, master) != null) {
            return false;
        }
        List<Mob> candidates = level.getEntitiesOfClass(Mob.class, new AABB(master).inflate(HITCH_RANGE),
                mob -> mob.getLeashHolder() == player && MillstoneTurner.speedOf(mob) > 0.0F);
        if (candidates.isEmpty()) {
            return false;
        }
        Mob mob = candidates.getFirst();
        MillstoneHitchEntity hitch = new MillstoneHitchEntity(CreateContent.MILLSTONE_HITCH.get(), level);
        hitch.setPos(master.getX() + 0.5, master.getY() + 1.0, master.getZ() + 0.5);
        level.addFreshEntity(hitch);
        mob.setLeashedTo(hitch, true);
        hitch.turner = mob;
        level.playSound(null, hitch.getX(), hitch.getY(), hitch.getZ(), SoundEvents.LEASH_KNOT_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
        if (player instanceof ServerPlayer serverPlayer) {
            ModCriteria.HITCH_MILLSTONE.get().trigger(serverPlayer, mob);
        }
        return true;
    }

    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof Mob mob) || !(mob.getLeashHolder() instanceof MillstoneHitchEntity hitch)) {
            return;
        }
        Player player = event.getEntity();
        if (player.isSecondaryUseActive()) {
            return;
        }
        if (!event.getLevel().isClientSide) {
            mob.setLeashedTo(player, true);
            hitch.discard();
        }
        event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide));
        event.setCanceled(true);
    }

    @Nullable
    private static MillstoneHitchEntity find(Level level, BlockPos master) {
        List<MillstoneHitchEntity> hitches = level.getEntitiesOfClass(MillstoneHitchEntity.class, new AABB(master).expandTowards(0.0, 1.0, 0.0), Entity::isAlive);
        return hitches.isEmpty() ? null : hitches.getFirst();
    }

    private static double ringRadius(Mob mob) {
        double halfWidth = mob.getBbWidth() / 2.0;
        double edgeRadius = 1.5 + RING_GAP + halfWidth;
        double cornerRadius = Math.sqrt(2.0) * (1.5 + halfWidth) + CORNER_CLEARANCE;
        return Math.max(edgeRadius, cornerRadius);
    }

    private static double angleAround(double centerX, double centerZ, Vec3 position) {
        return Mth.atan2(position.z - centerZ, position.x - centerX);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            return;
        }
        BlockPos master = BlockPos.containing(getX(), getY() - 0.5, getZ());
        if (!(level().getBlockEntity(master) instanceof MillstoneBlockEntity millstone)) {
            discard();
            return;
        }
        if (turner != null && (!turner.isAlive() || turner.getLeashHolder() != this)) {
            discard();
            return;
        }
        if (turner == null) {
            if (tickCount % SEARCH_INTERVAL == 0) {
                turner = findTurner();
            }
            if (turner == null) {
                if (++orphanTicks > ORPHAN_TICKS) {
                    discard();
                }
                return;
            }
        }
        orphanTicks = 0;
        millstone.driveByAnimal(walk(millstone, turner));
    }

    @Nullable
    private Mob findTurner() {
        List<Mob> mobs = level().getEntitiesOfClass(Mob.class, getBoundingBox().inflate(HITCH_RANGE + 4.0), mob -> mob.getLeashHolder() == this);
        return mobs.isEmpty() ? null : mobs.getFirst();
    }

    private float walk(MillstoneBlockEntity millstone, Mob mob) {
        float rpm = MillstoneTurner.speedOf(mob);
        boolean resting = rpm <= 0.0F || mob.isBaby() || mob.isNoAi() || mob.isPassenger() || mob.hasControllingPassenger()
                || (mob instanceof TamableAnimal tamable && tamable.isOrderedToSit());
        if (resting || !millstone.wantsTurning()) {
            stallTicks = 0;
            return 0.0F;
        }

        double radius = ringRadius(mob);
        Vec3 offset = new Vec3(mob.getX() - getX(), 0.0, mob.getZ() - getZ());
        double distance = offset.length();
        Vec3 onRing = distance < 1.0E-3 ? new Vec3(radius, 0.0, 0.0) : offset.scale(radius / distance);
        float degrees = rpm * DEGREES_PER_RPM;
        Vec3 next = VecHelper.rotate(onRing, degrees, Direction.Axis.Y);
        Vec3 movement = new Vec3(getX() + next.x - mob.getX(), 0.0, getZ() + next.z - mob.getZ());
        double stride = radius * Math.toRadians(degrees);
        double maxStep = stride * 1.5;
        if (movement.length() > maxStep) {
            movement = movement.scale(maxStep / movement.length());
        }

        Vec3 before = mob.position();
        mob.getNavigation().stop();
        mob.move(MoverType.SELF, movement);
        Vec3 moved = mob.position().subtract(before);

        float yaw = (float) (Mth.atan2(movement.z, movement.x) * Mth.RAD_TO_DEG) - 90.0F;
        float turned = Mth.approachDegrees(mob.getYRot(), yaw, TURN_RATE);
        mob.setYRot(turned);
        mob.setYBodyRot(turned);
        mob.setYHeadRot(Mth.approachDegrees(mob.getYHeadRot(), yaw, TURN_RATE));

        double swept = Mth.wrapDegrees((angleAround(getX(), getZ(), mob.position()) - angleAround(getX(), getZ(), before)) * Mth.RAD_TO_DEG);
        boolean onTrack = Math.abs(distance - radius) < RING_TOLERANCE;
        boolean advancing = moved.horizontalDistance() > stride * 0.5 && Math.abs(swept) > degrees * 0.4F;
        stallTicks = onTrack && advancing ? 0 : stallTicks + 1;
        return stallTicks < STALL_TICKS && onTrack ? rpm : 0.0F;
    }

    @Override
    public @NotNull Vec3 getRopeHoldPosition(float partialTick) {
        return position();
    }

    @Override
    public @NotNull PushReaction getPistonPushReaction() {
        return PushReaction.IGNORE;
    }

    @Override
    public boolean isIgnoringBlockTriggers() {
        return true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
    }
}
