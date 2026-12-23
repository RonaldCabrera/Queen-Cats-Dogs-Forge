package net.pevori.queencats.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.scores.Team;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.variants.HumanoidCowVariant;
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

public class HumanoidCowEntity extends HumanoidAnimalEntity implements GeoEntity {
    protected AnimatableInstanceCache factory = new SingletonAnimatableInstanceCache(this);
    protected Item itemForTaming = ModItems.GOLDEN_WHEAT.get();
    protected Item itemForGrowth = ModItems.KEMOMIMI_POTION.get();
    protected Ingredient itemForHealing = Ingredient.of(Items.WHEAT, ModItems.GOLDEN_WHEAT.get());

    protected HumanoidCowEntity(EntityType<? extends HumanoidAnimalEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        return null;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.getItem() == ModItems.KEMOMIMI_POTION.get();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        if (!QueenCats.enableCowSounds) {
            return ModSounds.HUMANOID_ENTITY_SILENT.get();
        }
        return ModSounds.HUMANOID_COW_AMBIENT.get();
    }

    @Override
    public SoundEvent getEatingSound(ItemStack stack) {
        if (!QueenCats.enableCowSounds) {
            return ModSounds.HUMANOID_ENTITY_SILENT.get();
        }
        return ModSounds.HUMANOID_COW_EAT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        if (!QueenCats.enableCowSounds) {
            return ModSounds.HUMANOID_ENTITY_SILENT.get();
        }
        return ModSounds.HUMANOID_COW_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        if (!QueenCats.enableCowSounds) {
            return ModSounds.HUMANOID_ENTITY_SILENT.get();
        }
        return ModSounds.HUMANOID_COW_DEATH.get();
    }

    protected SoundEvent getMilkingSound() {
        if (!QueenCats.enableCowSounds) {
            return ModSounds.HUMANOID_ENTITY_SILENT.get();
        }
        return ModSounds.HUMANOID_COW_MILK.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.COW_STEP, 0.15f, 1.0f);
    }

    private PlayState predicate(AnimationState<HumanoidCowEntity> animationState) {
        if (this.isSitting()) {
            animationState.getController().setAnimation(RawAnimation.begin().thenLoop("animation.humanoidcow.sitting"));
            return PlayState.CONTINUE;
        }

        if (animationState.isMoving()) {
            animationState.getController().setAnimation(RawAnimation.begin().thenLoop("animation.humanoidcow.walk"));
            return PlayState.CONTINUE;
        }

        animationState.getController().setAnimation(RawAnimation.begin().thenLoop("animation.humanoidcow.idle"));
        return PlayState.CONTINUE;
    }

    private PlayState attackPredicate(AnimationState<HumanoidCowEntity> state) {
        if (this.swinging && state.getController().getAnimationState().equals(AnimationController.State.STOPPED)) {
            state.getController().forceAnimationReset();
            state.getController().setAnimation(RawAnimation.begin().thenPlay("animation.humanoidcow.attack"));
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

    /* TAMEABLE ENTITY */
    protected static final EntityDataAccessor<Boolean> SITTING = SynchedEntityData.defineId(HumanoidCowEntity.class,
            EntityDataSerializers.BOOLEAN);

    public void setSitting(boolean sitting) {
        this.entityData.set(SITTING, sitting);
        this.setOrderedToSit(sitting);
    }

    public boolean isSitting() {
        return this.entityData.get(SITTING);
    }

    public boolean isMilkableVariant() {
        HumanoidCowVariant variant = this.getVariant();
        return variant != HumanoidCowVariant.MOOSHROOM && variant != HumanoidCowVariant.MOOBLOOM;
    }

    public boolean isStewableVariant() {
        HumanoidCowVariant variant = this.getVariant();
        return variant == HumanoidCowVariant.MOOSHROOM || variant == HumanoidCowVariant.MOOBLOOM;
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setSitting(tag.getBoolean("isSitting"));
        this.entityData.set(DATA_ID_TYPE_VARIANT, tag.getInt("Variant"));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("isSitting", this.isSitting());
        tag.putInt("Variant", this.getTypeVariant());
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SITTING, false);
        builder.define(DATA_ID_TYPE_VARIANT, 0);
    }

    /* VARIANTS */
    protected static final EntityDataAccessor<Integer> DATA_ID_TYPE_VARIANT =
            SynchedEntityData.defineId(HumanoidCowEntity.class, EntityDataSerializers.INT);

    public HumanoidCowVariant getVariant() {
        return HumanoidCowVariant.byId(this.getTypeVariant() & 255);
    }

    private int getTypeVariant() {
        return this.entityData.get(DATA_ID_TYPE_VARIANT);
    }

    public void setVariant(HumanoidCowVariant variant) {
        this.entityData.set(DATA_ID_TYPE_VARIANT, variant.getId() & 255);
    }
}