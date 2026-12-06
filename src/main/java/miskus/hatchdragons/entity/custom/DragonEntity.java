package miskus.hatchdragons.entity.custom;

import miskus.hatchdragons.item.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

public abstract class DragonEntity extends TameableEntity implements GeoEntity {

    private static final TrackedData<Integer> DRAGON_STATE =
            DataTracker.registerData(DragonEntity.class, TrackedDataHandlerRegistry.INTEGER);

    private static final TrackedData<Integer> COMMAND_MODE =
            DataTracker.registerData(DragonEntity.class, TrackedDataHandlerRegistry.INTEGER);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private int roarTicks = 0;
    private int roarCooldown = 300;
    private int zoomiesTicks = 0;
    private int zoomiesCooldown = 0;
    private Vec3d zoomiesTarget = null;
    private int requiredTameFruit = -1;
    private int fedTameFruit = 0;
    private int attackAnimTicks = 0;
    private int pendingHitTicks = -1;
    @Nullable
    private LivingEntity pendingAttackTarget = null;

    private int sleepSuppressTicks = 0;
    private Vec3d riderSeatOffset = new Vec3d(0.0D, 1.6D, 0.0D);
    private int riderJumpTicks = 0;
    protected DragonEntity(EntityType<? extends TameableEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(DRAGON_STATE, DragonState.IDLE.ordinal());
        builder.add(COMMAND_MODE, CommandMode.WANDER.ordinal());
    }

    public static DefaultAttributeContainer.Builder baseDragonAttributes() {
        return TameableEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE)
                .add(EntityAttributes.GENERIC_STEP_HEIGHT, 0.6D);
    }

    //===================================================
    // Characteristics
    //===================================================
    protected abstract DragonCharacteristics.AnimationSet getAnimations();

    protected abstract DragonCharacteristics.Temperament getTemperament();

    protected abstract DragonCharacteristics.ActivityType getActivityType();

    protected abstract DragonCharacteristics.HabitatType getHabitatType();

    protected abstract DragonCharacteristics.DietType getDietType();

    protected abstract DragonCharacteristics.SocialType getSocialType();

    protected abstract DragonCharacteristics.SizeCategory getSizeCategory();

    protected abstract boolean canFly();

    protected int getRoarDurationTicks() {return 40;}

    protected int getAttackDurationTicks() {return 24;}

    protected abstract int getBaseTameFruitCount();

    public abstract boolean isTameFood(ItemStack stack);

    public boolean canBeRidden() {return this.getSizeCategory().canBeRidden();}

    public boolean canSitOnShoulder() {
        return this.getSizeCategory().canSitOnShoulder();
    }

    public CommandMode getCommandMode() {
        CommandMode[] values = CommandMode.values();
        int ordinal = this.dataTracker.get(COMMAND_MODE);
        if (ordinal < 0 || ordinal >= values.length) {
            return CommandMode.WANDER;
        }
        return values[ordinal];
    }

    public void setCommandMode(CommandMode mode) {
        this.dataTracker.set(COMMAND_MODE, mode.ordinal());
        if (mode == CommandMode.STAY) {
            this.setSitting(true);
            this.getNavigation().stop();
            this.setTarget(null);
        } else {
            this.setSitting(false);
        }
    }

    //===================================================
    // AI Goals & Interaction
    //===================================================
    @Override
    protected void initGoals() {
        if (this.getHabitatType() == DragonCharacteristics.HabitatType.TERRESTRIAL) {
            this.goalSelector.add(0, new SwimGoal(this));
        }

        this.goalSelector.add(1, new SitGoal(this));
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.25D, true) {
            @Override
            public boolean canStart() {
                return !DragonEntity.this.hasControllingPassenger() && super.canStart();
            }
        });
        this.goalSelector.add(3, new FollowOwnerGoal(this, 1.15D, 8.0F, 2.5F) {
            @Override
            public boolean canStart() {
                return !DragonEntity.this.hasControllingPassenger()
                        && DragonEntity.this.getCommandMode() == CommandMode.FOLLOW
                        && super.canStart();
            }

            @Override
            public boolean shouldContinue() {
                return !DragonEntity.this.hasControllingPassenger()
                        && DragonEntity.this.getCommandMode() == CommandMode.FOLLOW
                        && super.shouldContinue();
            }
        });
        this.goalSelector.add(4, new TemptGoal(
                this,
                this.getAnimations().runSpeedMultiplier(),
                this::isTameFood,
                false
        ) {
            @Override
            public boolean canStart() {
                return !DragonEntity.this.hasControllingPassenger() && super.canStart();
            }
        });
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 1.0D) {
            @Override
            public boolean canStart() {
                return !DragonEntity.this.hasControllingPassenger()
                        && DragonEntity.this.getCommandMode() != CommandMode.STAY
                        && super.canStart();
            }
        });
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F) {
            @Override
            public boolean canStart() {
                return !DragonEntity.this.hasControllingPassenger() && super.canStart();
            }
        });
        this.goalSelector.add(7, new LookAroundGoal(this) {
            @Override
            public boolean canStart() {
                return !DragonEntity.this.hasControllingPassenger() && super.canStart();
            }
        });

        this.targetSelector.add(1, new TrackOwnerAttackerGoal(this) {
            @Override
            public boolean canStart() {
                return !DragonEntity.this.hasControllingPassenger()
                        && DragonEntity.this.getCommandMode() != CommandMode.STAY
                        && super.canStart();
            }
        });
        this.targetSelector.add(2, new AttackWithOwnerGoal(this) {
            @Override
            public boolean canStart() {
                return !DragonEntity.this.hasControllingPassenger()
                        && DragonEntity.this.getCommandMode() != CommandMode.STAY
                        && super.canStart();
            }
        });
        this.targetSelector.add(3, new RevengeGoal(this) {
            @Override
            public boolean canStart() {
                return !DragonEntity.this.hasControllingPassenger() && super.canStart();
            }
        });
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return this.isTameFood(stack);
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return null;
    }

    private int getOrInitRequiredTameFruit() {
        if (this.requiredTameFruit <= 0) {
            int base = Math.max(1, this.getBaseTameFruitCount());
            int offset = this.random.nextInt(5) - 2;
            this.requiredTameFruit = Math.max(1, base + offset);
        }
        return this.requiredTameFruit;
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (!this.getWorld().isClient) {
            this.wakeUp(240);
            if (this.getDragonState() == DragonState.SLEEPING) {
                setDragonState(DragonState.IDLE);
            }
        }

        ItemStack stack = player.getStackInHand(hand);

        if (!this.isTamed()) {
            if (stack.isOf(ModItems.DRAGON_FRUIT)) {
                if (!this.getWorld().isClient) {
                    this.eat(player, hand, stack);
                    this.fedTameFruit++;
                    int needed = this.getOrInitRequiredTameFruit();
                    this.getWorld().sendEntityStatus(this, EntityStatuses.ADD_NEGATIVE_PLAYER_REACTION_PARTICLES);

                    if (this.fedTameFruit >= needed) {
                        this.setOwner(player);
                        this.navigation.stop();
                        this.setTarget(null);
                        setCommandMode(CommandMode.STAY);
                        this.getWorld().sendEntityStatus(this, EntityStatuses.ADD_POSITIVE_PLAYER_REACTION_PARTICLES);
                    }
                }
                return ActionResult.success(this.getWorld().isClient);
            }
            return super.interactMob(player, hand);
        }

        if (this.isOwner(player)) {
            if (stack.isOf(Items.STICK)) {
                if (!this.getWorld().isClient) {
                    CommandMode next = switch (this.getCommandMode()) {
                        case WANDER -> CommandMode.FOLLOW;
                        case FOLLOW -> CommandMode.STAY;
                        case STAY -> CommandMode.WANDER;
                    };
                    setCommandMode(next);
                    this.jumping = false;
                    player.sendMessage(Text.literal("Dragon is now: " + next.label), true);
                }
                return ActionResult.success(this.getWorld().isClient);
            }

            if (!stack.isOf(ModItems.DRAGON_FRUIT)) {
                if (!this.getWorld().isClient) {
                    if (this.canBeRidden() && !this.hasPassenger(player)) {
                        if (this.isSitting()) {
                            setCommandMode(CommandMode.WANDER);
                        }
                        this.wakeUp(240);
                        player.startRiding(this);
                    } else {
                        boolean nextSitting = !this.isSitting();
                        setCommandMode(nextSitting ? CommandMode.STAY : CommandMode.WANDER);
                        this.jumping = false;
                        this.navigation.stop();
                    }
                }
                return ActionResult.success(this.getWorld().isClient);
            }
        }

        return super.interactMob(player, hand);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        boolean damaged = super.damage(source, amount);
        if (!this.getWorld().isClient && damaged) {
            this.wakeUp(240);
            if (this.isSitting() && this.getCommandMode() != CommandMode.STAY) {
                this.setSitting(false);
            }
        }
        return damaged;
    }

    //===================================================
    // Attack
    //===================================================
    @Override
    public boolean tryAttack(Entity target) {
        if (this.getWorld().isClient || this.hasControllingPassenger()) {
            return false;
        }

        if (this.attackAnimTicks > 0) {
            return false;
        }

        if (target instanceof LivingEntity livingTarget && livingTarget.isAlive() && this.canSee(livingTarget)) {
            int duration = Math.max(4, this.getAttackDurationTicks());
            this.attackAnimTicks = duration;
            this.pendingHitTicks = Math.max(1, (int) (duration * 0.65F));
            this.pendingAttackTarget = livingTarget;
            setDragonState(DragonState.ATTACKING);
            return true;
        }

        return false;
    }

    //===================================================
    // Riding
    //===================================================
    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return this.canBeRidden() && this.isTamed() && this.getPassengerList().isEmpty();
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        Entity first = this.getFirstPassenger();
        if (first instanceof PlayerEntity player && this.isOwner(player)) {
            return player;
        }
        return null;
    }

    public void setRiderSeatOffset(Vec3d offset) {
        this.riderSeatOffset = offset;
    }

    public void wakeUp(int ticks) {
        this.sleepSuppressTicks = Math.max(this.sleepSuppressTicks, ticks);
        if (this.isSitting() && this.getCommandMode() != CommandMode.STAY) {
            this.setSitting(false);
        }
    }
    private boolean riderSprinting = false;
    public void setRiderInput(
            boolean jumpPressed,
            boolean sprintHeld
    ) {
        this.riderSprinting = sprintHeld;

        if (jumpPressed && this.isOnGround()) {
            this.riderJumpTicks = 4;
        }
    }

    @Override
    public Vec3d getPassengerRidingPos(Entity passenger) {
        Vec3d rotatedOffset = this.riderSeatOffset.rotateY((float) Math.toRadians(-this.bodyYaw));
        return this.getPos().add(rotatedOffset);
    }
    //===================================================
    // Rider
    //===================================================
    @Override
    public void travel(Vec3d movementInput) {
        LivingEntity controller = this.getControllingPassenger();
        if (this.riderSprinting) {
            System.out.println("SPRINT PACKET OK");
        }
        if (controller instanceof PlayerEntity player
                && this.isAlive()
                && this.hasPassenger(player)) {
            if (this.riderJumpTicks > 0) {

                this.riderJumpTicks--;

                this.addVelocity(
                        0.0D,
                        0.20D,
                        0.0D
                );
            }
            this.setYaw(player.getYaw());
            this.prevYaw = this.getYaw();
            this.bodyYaw = this.getYaw();
            this.headYaw = this.getYaw();

            this.setMovementSpeed(
                    (float)this.getAttributeValue(
                            EntityAttributes.GENERIC_MOVEMENT_SPEED
                    )
            );

            super.travel(new Vec3d(
                    player.sidewaysSpeed,
                    movementInput.y,
                    player.forwardSpeed
            ));

            return;
        }


        super.travel(movementInput);
    }

    //===================================================
    // Sleeping time
    //===================================================
    protected boolean isSleepTime() {
        if (this.sleepSuppressTicks > 0 || this.hasControllingPassenger()) {
            return false;
        }
        long time = this.getWorld().getTimeOfDay() % 24000L;
        boolean isNight = time >= 13000L && time < 23000L;
        boolean isDawnOrDusk = (time >= 22500L || time < 1000L) || (time >= 12000L && time < 13500L);

        return switch (this.getActivityType()) {
            case DIURNAL -> isNight;
            case NOCTURNAL -> !isNight;
            case CREPUSCULAR -> !isDawnOrDusk;
        };
    }

    //===================================================
    // Fall damage reducer
    //===================================================
    @Override
    protected int computeFallDamage(float fallDistance, float damageMultiplier) {
        if (this.canFly()) {
            return 0;
        }
        return super.computeFallDamage(fallDistance, damageMultiplier);
    }

    //===================================================
    // Main tick and switching of states
    //===================================================
    @Override
    public void tick() {
        super.tick();

        if (!this.getWorld().isClient) {
            if (this.sleepSuppressTicks > 0) {
                this.sleepSuppressTicks--;
            }

            if (this.getHabitatType() == DragonCharacteristics.HabitatType.AMPHIBIOUS && this.isSubmergedInWater()) {
                this.setAir(this.getMaxAir());
            }
            //===================================================
            // Rider tick part
            //===================================================
            LivingEntity controller = this.getControllingPassenger();
            if (controller instanceof PlayerEntity player && this.isAlive() && this.hasPassenger(player)) {
                this.getNavigation().stop();
                this.setTarget(null);
                this.zoomiesTicks = 0;
                this.zoomiesTarget = null;
                this.roarTicks = 0;
                this.attackAnimTicks = 0;
                this.pendingHitTicks = -1;
                this.pendingAttackTarget = null;
                boolean moving =
                        Math.abs(player.forwardSpeed) > 0.01F
                                || Math.abs(player.sidewaysSpeed) > 0.01F;

                if (moving && this.riderSprinting) {
                    setDragonState(DragonState.RUNNING);
                }
                else if (moving) {
                    setDragonState(DragonState.WALKING);
                }
                else {
                    setDragonState(DragonState.IDLE);
                }
                return;
            }

            if (this.getCommandMode() == CommandMode.STAY && this.getTarget() == null) {
                this.setSitting(true);
                this.getNavigation().stop();
                setDragonState(DragonState.SITTING);
                return;
            }

            if (this.isSitting()) {
                this.zoomiesTicks = 0;
                this.zoomiesTarget = null;
                this.roarTicks = 0;
                this.attackAnimTicks = 0;
                this.pendingHitTicks = -1;
                this.pendingAttackTarget = null;
                setDragonState(DragonState.SITTING);
                return;
            }

            if (this.zoomiesTicks <= 0 && !this.isTouchingWater() && this.getTarget() == null && this.isSleepTime()) {
                this.zoomiesTicks = 0;
                this.zoomiesTarget = null;
                this.roarTicks = 0;
                this.attackAnimTicks = 0;
                this.pendingHitTicks = -1;
                this.pendingAttackTarget = null;
                this.getNavigation().stop();
                setDragonState(DragonState.SLEEPING);
                return;
            }

            if (!this.hasControllingPassenger()
                    && this.horizontalCollision
                    && this.isOnGround()) {

                this.setVelocity(
                        this.getVelocity().x,
                        0.45D,
                        this.getVelocity().z
                );
            }

            updateRoarOnServer();
            if (this.roarTicks > 0) {
                setDragonState(DragonState.ROARING);
                return;
            }

            updateAttackOnServer();
            if (this.attackAnimTicks > 0) {
                setDragonState(DragonState.ATTACKING);
                return;
            }

            updateZoomiesOnServer();

            double horizontalSpeedSq = this.getVelocity().horizontalLengthSquared();
            if (this.zoomiesTicks > 0 || horizontalSpeedSq > 0.012D) {
                setDragonState(DragonState.RUNNING);
            } else if (horizontalSpeedSq > 0.0004D) {
                setDragonState(DragonState.WALKING);
            } else {
                setDragonState(DragonState.IDLE);
            }
        }
    }

    private void updateRoarOnServer() {
        if (this.roarCooldown > 0) {
            this.roarCooldown--;
        }

        if (this.roarTicks > 0) {
            this.roarTicks--;
            if (this.roarTicks == 0) {
                this.roarCooldown = 350 + this.random.nextInt(400);
            }
            return;
        }

        if (this.roarCooldown <= 0
                && this.isOnGround()
                && !this.isSitting()
                && !this.isSleepTime()
                && !this.isTouchingWater()
                && this.zoomiesTicks <= 0
                && this.attackAnimTicks <= 0) {
            if (this.random.nextInt(300) == 0) {
                this.roarTicks = this.getRoarDurationTicks();
            }
        }
    }

    private void updateAttackOnServer() {
        if (this.attackAnimTicks > 0) {
            this.attackAnimTicks--;
            if (this.attackAnimTicks == 0) {
                this.pendingAttackTarget = null;
                this.pendingHitTicks = -1;
            }
        }

        if (this.pendingHitTicks > 0) {
            this.pendingHitTicks--;

            if (this.pendingAttackTarget != null && this.pendingAttackTarget.isAlive()) {
                this.getLookControl().lookAt(this.pendingAttackTarget, 30.0F, 30.0F);
            }

            if (this.pendingHitTicks == 0) {
                LivingEntity target = this.pendingAttackTarget;
                this.pendingAttackTarget = null;
                this.pendingHitTicks = -1;

                if (target != null && target.isAlive() && this.isAlive() && this.isInAttackRange(target)) {
                    super.tryAttack(target);
                }
            }
        }
    }

    private void updateZoomiesOnServer() {
        if (this.zoomiesCooldown > 0) {
            this.zoomiesCooldown--;
        }

        if (this.zoomiesTicks > 0) {
            this.zoomiesTicks--;
            double runMultiplier = this.getAnimations().runSpeedMultiplier();
            if (this.zoomiesTarget != null) {
                this.getNavigation().startMovingTo(
                        this.zoomiesTarget.x,
                        this.zoomiesTarget.y,
                        this.zoomiesTarget.z,
                        runMultiplier
                );
            }
            if (this.zoomiesTicks == 0) {
                this.zoomiesTarget = null;
                this.zoomiesCooldown = 200;
            }
            return;
        }

        if (this.zoomiesCooldown <= 0 && this.isOnGround() && !this.isTouchingWater() && this.getTarget() == null) {
            if (this.random.nextInt(400) == 0) {
                double angle = this.random.nextDouble() * Math.PI * 2.0D;
                double distance = 4.0D + this.random.nextDouble() * 5.0D;
                this.zoomiesTarget = new Vec3d(
                        this.getX() + Math.cos(angle) * distance,
                        this.getY(),
                        this.getZ() + Math.sin(angle) * distance
                );
                this.zoomiesTicks = 30 + this.random.nextInt(25);
            }
        }
    }

    public DragonState getDragonState() {
        DragonState[] values = DragonState.values();
        int ordinal = this.dataTracker.get(DRAGON_STATE);
        if (ordinal < 0 || ordinal >= values.length) {
            return DragonState.IDLE;
        }
        return values[ordinal];
    }

    public void setDragonState(DragonState state) {


        this.dataTracker.set(DRAGON_STATE, state.ordinal());
    }

    //===================================================
    // Geckolib Animations
    //===================================================
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "main", 5, this::mainController));
    }

    private PlayState mainController(AnimationState<DragonEntity> state) {
        DragonCharacteristics.AnimationSet anims = this.getAnimations();
        return switch (this.getDragonState()) {
            case SITTING -> state.setAndContinue(anims.sit());
            case SLEEPING -> state.setAndContinue(anims.sleep());
            case RUNNING -> state.setAndContinue(anims.run());
            case WALKING -> state.setAndContinue(anims.walk());
            case HOVERING -> state.setAndContinue(anims.hover());
            case FLYING -> state.setAndContinue(anims.fly());
            case IDLE -> state.setAndContinue(anims.idle());
            case ATTACKING -> state.setAndContinue(anims.attack());
            case ROARING -> state.setAndContinue(anims.roar());
        };
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    public enum CommandMode {
        WANDER("wandering"),
        FOLLOW("following"),
        STAY("sitting");

        public final String label;

        CommandMode(String label) {
            this.label = label;
        }
    }

    public enum DragonState {
        IDLE,
        WALKING,
        RUNNING,
        SITTING,
        SLEEPING,
        HOVERING,
        FLYING,
        ATTACKING,
        ROARING
    }
}