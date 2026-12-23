package net.pevori.queencats.entity.custom;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.pevori.queencats.item.ModItems;

public class PrincessSheepEntity extends HumanoidSheepEntity {
    public PrincessSheepEntity(EntityType<? extends HumanoidSheepEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public boolean isBaby() {
        return true;
    }

    public static AttributeSupplier setAttributes() {
        return TamableAnimal.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.ATTACK_DAMAGE, 4.0f)
                .add(Attributes.ATTACK_SPEED, 1.0f)
                .add(Attributes.MOVEMENT_SPEED, 0.3f).build();
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();

        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.25D, false));
        this.goalSelector.addGoal(3, new FollowOwnerGoal(this, 1.0D, 10.0f, 2.0f));
        this.goalSelector.addGoal(5, new TemptGoal(this, 1.0D, Ingredient.of(ModItems.GOLDEN_WHEAT.get()), false));
        this.goalSelector.addGoal(5, new MoveBackToVillageGoal(this, 1.0D, false));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D, 1.0f));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0f));

        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
    }

    @Override
    public void setTame(boolean tame, boolean applyTamingSideEffects) {
        super.setTame(tame, applyTamingSideEffects);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(tame ? 40.0D : 20.0D);
        getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(tame ? 3.5D : 2.0D);
        getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.3f);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        Item item = itemStack.getItem();

        if (item == itemForGrowth && isTame() && this.isOwnedBy(player) && !player.isShiftKeyDown()) {
            if (!player.getAbilities().instabuild) {
                itemStack.shrink(1);
            }
            startGrowth();
            return InteractionResult.CONSUME;
        }

        if (itemForHealing.test(itemStack) && isTame() && !player.isShiftKeyDown() && this.getHealth() < getMaxHealth()) {
            if (this.getCommandSenderWorld().isClientSide) {
                return InteractionResult.CONSUME;
            }

            if (!player.getAbilities().instabuild) {
                itemStack.shrink(1);
            }
            this.heal(10.0f);
            this.playSound(this.getEatingSound(itemStack), 1.0f, 1.0f);
            return InteractionResult.SUCCESS;
        }

        if (item == itemForTaming && !isTame()) {
            if (this.getCommandSenderWorld().isClientSide) {
                return InteractionResult.CONSUME;
            }

            if (!player.getAbilities().instabuild) {
                itemStack.shrink(1);
            }
            this.tame(player);
            this.navigation.recomputePath();
            this.setTarget(null);
            this.getCommandSenderWorld().broadcastEntityEvent(this, (byte) 7);
            setSitting(true);
            this.setHealth(getMaxHealth());
            return InteractionResult.SUCCESS;
        }

        if (item == itemForTaming) {
            return InteractionResult.PASS;
        }

        return super.mobInteract(player, hand);
    }
}