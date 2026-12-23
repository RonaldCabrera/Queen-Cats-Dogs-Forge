package net.pevori.queencats.entity.custom;

import com.google.common.collect.Maps;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.EatBlockGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.ModEntityTypes;
import net.pevori.queencats.item.ModItems;
import net.pevori.queencats.sound.ModSounds;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class HumanoidSheepEntity extends HumanoidAnimalEntity implements GeoEntity, Shearable {
    protected AnimatableInstanceCache factory = new SingletonAnimatableInstanceCache(this);
    protected Item itemForTaming = ModItems.GOLDEN_WHEAT.get();
    protected Item itemForGrowth = ModItems.KEMOMIMI_POTION.get();
    protected Ingredient itemForHealing = Ingredient.of(Items.WHEAT, ModItems.GOLDEN_WHEAT.get());

    private static final EntityDataAccessor<Byte> COLOR =
            SynchedEntityData.defineId(HumanoidSheepEntity.class, EntityDataSerializers.BYTE);
    protected static final EntityDataAccessor<Boolean> SHEARED =
            SynchedEntityData.defineId(HumanoidSheepEntity.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> SITTING =
            SynchedEntityData.defineId(HumanoidSheepEntity.class, EntityDataSerializers.BOOLEAN);

    public static final Map<DyeColor, net.minecraft.world.level.ItemLike> DROPS =
            Util.make(Maps.newEnumMap(DyeColor.class), map -> {
                map.put(DyeColor.WHITE, Blocks.WHITE_WOOL);
                map.put(DyeColor.ORANGE, Blocks.ORANGE_WOOL);
                map.put(DyeColor.MAGENTA, Blocks.MAGENTA_WOOL);
                map.put(DyeColor.LIGHT_BLUE, Blocks.LIGHT_BLUE_WOOL);
                map.put(DyeColor.YELLOW, Blocks.YELLOW_WOOL);
                map.put(DyeColor.LIME, Blocks.LIME_WOOL);
                map.put(DyeColor.PINK, Blocks.PINK_WOOL);
                map.put(DyeColor.GRAY, Blocks.GRAY_WOOL);
                map.put(DyeColor.LIGHT_GRAY, Blocks.LIGHT_GRAY_WOOL);
                map.put(DyeColor.CYAN, Blocks.CYAN_WOOL);
                map.put(DyeColor.PURPLE, Blocks.PURPLE_WOOL);
                map.put(DyeColor.BLUE, Blocks.BLUE_WOOL);
                map.put(DyeColor.BROWN, Blocks.BROWN_WOOL);
                map.put(DyeColor.GREEN, Blocks.GREEN_WOOL);
                map.put(DyeColor.RED, Blocks.RED_WOOL);
                map.put(DyeColor.BLACK, Blocks.BLACK_WOOL);
            });

    // No initializers: registerGoals() runs inside the superclass constructor.
    private int eatGrassTimer;
    private EatBlockGoal eatGrassGoal;

    protected HumanoidSheepEntity(EntityType<? extends HumanoidAnimalEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.eatGrassGoal = new EatBlockGoal(this);
        this.goalSelector.addGoal(5, this.eatGrassGoal);
        super.registerGoals();
    }

    @Override
    protected void customServerAiStep() {
        this.eatGrassTimer = this.eatGrassGoal.getEatAnimationTick();
        super.customServerAiStep();
    }

    @Override
    public void aiStep() {
        if (this.level().isClientSide()) {
            this.eatGrassTimer = Math.max(0, this.eatGrassTimer - 1);
        }
        super.aiStep();
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    @Override
    public void die(DamageSource source) {
        if (this.hasItemInSlot(EquipmentSlot.CHEST)) {
            this.spawnAtLocation(this.getItemBySlot(EquipmentSlot.CHEST));
        }
        super.die(source);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.getItem() == ModItems.KEMOMIMI_POTION.get();
    }

    /* ANIMATIONS */
    private PlayState predicate(AnimationState<HumanoidSheepEntity> animationState) {
        if (this.isSitting()) {
            animationState.getController().setAnimation(RawAnimation.begin().thenLoop("animation.humanoidsheep.sitting"));
            return PlayState.CONTINUE;
        }

        if (animationState.isMoving()) {
            animationState.getController().setAnimation(RawAnimation.begin().thenLoop("animation.humanoidsheep.walk"));
            return PlayState.CONTINUE;
        }

        animationState.getController().setAnimation(RawAnimation.begin().thenLoop("animation.humanoidsheep.idle"));
        return PlayState.CONTINUE;
    }

    private PlayState attackPredicate(AnimationState<HumanoidSheepEntity> state) {
        if (this.swinging && state.getController().getAnimationState().equals(AnimationController.State.STOPPED)) {
            state.getController().forceAnimationReset();
            state.getController().setAnimation(RawAnimation.begin().thenPlay("animation.humanoidsheep.attack"));
            this.swinging = false;
        }

        return PlayState.CONTINUE;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 0, this::predicate));
        controllers.add(new AnimationController<>(this, "attackController", 0, this::attackPredicate));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return factory;
    }

    /* SOUNDS */
    @Override
    protected SoundEvent getAmbientSound() {
        if (!QueenCats.enableSheepSounds) {
            return ModSounds.HUMANOID_ENTITY_SILENT.get();
        }
        return ModSounds.HUMANOID_SHEEP_AMBIENT.get();
    }

    @Override
    public SoundEvent getEatingSound(ItemStack stack) {
        if (!QueenCats.enableSheepSounds) {
            return ModSounds.HUMANOID_ENTITY_SILENT.get();
        }
        return ModSounds.HUMANOID_SHEEP_EAT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        if (!QueenCats.enableSheepSounds) {
            return ModSounds.HUMANOID_ENTITY_SILENT.get();
        }
        return ModSounds.HUMANOID_SHEEP_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        if (!QueenCats.enableSheepSounds) {
            return ModSounds.HUMANOID_ENTITY_SILENT.get();
        }
        return ModSounds.HUMANOID_SHEEP_DEATH.get();
    }

    protected SoundEvent getShearSound() {
        if (QueenCats.enableSheepSounds) {
            return ModSounds.HUMANOID_SHEEP_SHEAR.get();
        }
        return SoundEvents.SHEEP_SHEAR;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.SHEEP_STEP, 0.15f, 1.0f);
    }

    /* INTERACTION */
    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        Level level = this.level();
        ItemStack itemStack = player.getItemInHand(hand);
        Item item = itemStack.getItem();

        if (isFood(itemStack)) {
            return super.mobInteract(player, hand);
        }

        if (item instanceof DyeItem dyeItem && (!this.isTame() || this.isOwnedBy(player))) {
            DyeColor dyeColor = dyeItem.getDyeColor();

            if (this.getColor() == dyeColor) {
                return InteractionResult.PASS;
            }

            if (!player.getAbilities().instabuild && !level.isClientSide) {
                itemStack.shrink(1);
            }

            level.playSound(player, this, SoundEvents.DYE_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
            this.setColor(dyeColor);
            return InteractionResult.CONSUME;
        }

        if (isTame() && this.isOwnedBy(player) && !player.isShiftKeyDown() && !level.isClientSide && hand == InteractionHand.MAIN_HAND) {
            setSitting(!isSitting());
            return InteractionResult.SUCCESS;
        }

        if (itemStack.is(Items.SHEARS)) {
            if (!level.isClientSide && this.readyForShearing()) {
                this.shear(SoundSource.PLAYERS);
                this.gameEvent(GameEvent.SHEAR, player);
                itemStack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.CONSUME;
        }

        return super.mobInteract(player, hand);
    }

    /* COLOR */
    public DyeColor getColor() {
        return DyeColor.byId(this.entityData.get(COLOR) & 0xF);
    }

    public void setColor(DyeColor color) {
        byte b = this.entityData.get(COLOR);
        this.entityData.set(COLOR, (byte) (b & 0xF0 | color.getId() & 0xF));
    }

    protected DyeColor getChildColor(HumanoidSheepEntity mom, HumanoidSheepEntity otherMom) {
        return this.getMixedColor(mom.getColor(), otherMom.getColor());
    }

    private DyeColor getMixedColor(DyeColor first, DyeColor second) {
        Level level = this.level();
        CraftingInput input = CraftingInput.of(2, 1, List.of(
                new ItemStack(DyeItem.byColor(first)),
                new ItemStack(DyeItem.byColor(second))
        ));

        Optional<RecipeHolder<CraftingRecipe>> recipe = level.getRecipeManager()
                .getRecipeFor(RecipeType.CRAFTING, input, level);

        if (recipe.isPresent()) {
            ItemStack result = recipe.get().value().assemble(input, level.registryAccess());

            if (result.getItem() instanceof DyeItem dye) {
                return dye.getDyeColor();
            }
        }

        // These two dyes don't mix, so the child takes after one parent.
        return level.random.nextBoolean() ? first : second;
    }

    @SuppressWarnings("unused")
    private static CraftingContainer createDyeContainer(DyeColor first, DyeColor second) {
        AbstractContainerMenu dummyMenu = new AbstractContainerMenu(null, -1) {
            @Override
            public ItemStack quickMoveStack(Player player, int slot) {
                return ItemStack.EMPTY;
            }

            @Override
            public boolean stillValid(Player player) {
                return false;
            }
        };

        CraftingContainer grid = new TransientCraftingContainer(dummyMenu, 2, 1);
        grid.setItem(0, new ItemStack(DyeItem.byColor(first)));
        grid.setItem(1, new ItemStack(DyeItem.byColor(second)));
        return grid;
    }

    public static float[] getRgbColor(DyeColor color) {
        if (color == DyeColor.WHITE) {
            return new float[]{0.9019608F, 0.9019608F, 0.9019608F};
        }
        int argb = color.getTextureDiffuseColor(); // ARGB int in 1.21.1
        float r = ((argb >> 16) & 0xFF) / 255.0F;
        float g = ((argb >> 8) & 0xFF) / 255.0F;
        float b = (argb & 0xFF) / 255.0F;
        return new float[]{r * 0.75F, g * 0.75F, b * 0.75F};
    }

    public static DyeColor generateDefaultColor(RandomSource random) {
        int i = random.nextInt(100);
        if (i < 5) return DyeColor.BLACK;
        if (i < 10) return DyeColor.GRAY;
        if (i < 15) return DyeColor.LIGHT_GRAY;
        if (i < 18) return DyeColor.BROWN;
        if (random.nextInt(500) == 0) return DyeColor.PINK;
        return DyeColor.WHITE;
    }

    /* SHEARING */
    @Override
    public void shear(SoundSource source) {
        this.level().playSound(null, this, this.getShearSound(), source, 1.0f, 1.0f);
        this.setSheared(true);
        int count = 1 + this.random.nextInt(3);

        for (int i = 0; i < count; ++i) {
            ItemEntity itemEntity = this.spawnAtLocation(DROPS.get(this.getColor()), 1);
            if (itemEntity == null) continue;
            itemEntity.setDeltaMovement(itemEntity.getDeltaMovement().add(
                    (this.random.nextFloat() - this.random.nextFloat()) * 0.1f,
                    this.random.nextFloat() * 0.05f,
                    (this.random.nextFloat() - this.random.nextFloat()) * 0.1f));
        }
    }

    @Override
    public boolean readyForShearing() {
        return this.isAlive() && !this.isSheared();
    }

    public boolean isSheared() {
        return this.entityData.get(SHEARED);
    }

    public void setSheared(boolean sheared) {
        this.entityData.set(SHEARED, sheared);
    }

    @Override
    public void ate() {
        super.ate();
        this.setSheared(false);
    }

    /* TAMEABLE ENTITY */
    public void setSitting(boolean sitting) {
        this.entityData.set(SITTING, sitting);
        this.setOrderedToSit(sitting);
    }

    public boolean isSitting() {
        return this.entityData.get(SITTING);
    }

    public void startGrowth() {
        QueenSheepEntity queen = ModEntityTypes.QUEEN_SHEEP.get().create(this.level());

        queen.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
        queen.setNoAi(this.isNoAi());
        queen.setInventory(this.inventory);
        queen.setColor(this.getColor());

        if (this.hasCustomName()) {
            queen.setCustomName(this.getCustomName());
            queen.setCustomNameVisible(this.isCustomNameVisible());
        }

        queen.setPersistenceRequired();
        queen.setOwnerUUID(this.getOwnerUUID());
        queen.setTame(true, false);
        queen.setSitting(this.isSitting());

        this.level().addFreshEntity(queen);
        this.discard();
    }

    /* DATA */
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SITTING, false);
        builder.define(SHEARED, false);
        builder.define(COLOR, (byte) 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Sheared", this.isSheared());
        tag.putBoolean("isSitting", this.isSitting());
        tag.putByte("Color", (byte) this.getColor().getId());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setSheared(tag.getBoolean("Sheared"));
        this.setSitting(tag.getBoolean("isSitting"));
        this.setColor(DyeColor.byId(tag.getByte("Color")));
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        this.setColor(generateDefaultColor(level.getRandom()));
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }
}