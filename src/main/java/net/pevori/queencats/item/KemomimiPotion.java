package net.pevori.queencats.item;

import net.minecraft.Util;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.pevori.queencats.entity.ModEntityTypes;
import net.pevori.queencats.entity.custom.*;
import net.pevori.queencats.entity.variants.*;

public class KemomimiPotion extends GlintedItem {

    public KemomimiPotion(Properties itemProperties) {
        super(itemProperties);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity, InteractionHand hand) {
        if (player.getCommandSenderWorld().isClientSide || !entity.isAlive()) {
            return InteractionResult.PASS;
        }

        if (entity instanceof Cat cat) {
            HumanoidCatEntity humanoid = cat.isBaby()
                    ? ModEntityTypes.PRINCESS_CAT.get().create(cat.getCommandSenderWorld())
                    : ModEntityTypes.QUEEN_CAT.get().create(cat.getCommandSenderWorld());

            var variant = Util.getRandom(HumanoidCatVariant.values(), player.getRandom());
            spawnHumanoidAnimal(humanoid, cat, player, variant);
        } else if (entity instanceof Wolf wolf) {
            HumanoidDogEntity humanoid = wolf.isBaby()
                    ? ModEntityTypes.PRINCESS_DOG.get().create(wolf.getCommandSenderWorld())
                    : ModEntityTypes.QUEEN_DOG.get().create(wolf.getCommandSenderWorld());

            var variant = Util.getRandom(HumanoidDogVariant.values(), player.getRandom());
            spawnHumanoidAnimal(humanoid, wolf, player, variant);
        } else if (entity instanceof Rabbit rabbit) {
            HumanoidBunnyEntity humanoid = rabbit.isBaby()
                    ? ModEntityTypes.PRINCESS_BUNNY.get().create(rabbit.getCommandSenderWorld())
                    : ModEntityTypes.QUEEN_BUNNY.get().create(rabbit.getCommandSenderWorld());

            var variant = Util.getRandom(HumanoidBunnyVariant.values(), player.getRandom());
            spawnHumanoidAnimal(humanoid, rabbit, player, variant);
        } else if (entity instanceof Cow cow) {
            HumanoidCowEntity humanoid = cow.isBaby()
                    ? ModEntityTypes.PRINCESS_COW.get().create(cow.getCommandSenderWorld())
                    : ModEntityTypes.QUEEN_COW.get().create(cow.getCommandSenderWorld());

            var variant = Util.getRandom(HumanoidCowVariant.values(), player.getRandom());
            spawnHumanoidAnimal(humanoid, cow, player, variant);
        } else if (entity instanceof Sheep sheep) {
            HumanoidSheepEntity humanoid = sheep.isBaby()
                    ? ModEntityTypes.PRINCESS_SHEEP.get().create(sheep.getCommandSenderWorld())
                    : ModEntityTypes.QUEEN_SHEEP.get().create(sheep.getCommandSenderWorld());

            humanoid.setColor(sheep.getColor());
            spawnHumanoidAnimal(humanoid, sheep, player);
        }

        return InteractionResult.SUCCESS;
    }

    public void spawnHumanoidAnimal(HumanoidAnimalEntity humanoid, Animal animal, Player player) {
        humanoid.moveTo(animal.getX(), animal.getY(), animal.getZ(), animal.getYRot(), animal.getXRot());
        humanoid.setNoAi(animal.isNoAi());

        if (animal.hasCustomName()) {
            humanoid.setCustomName(animal.getCustomName());
            humanoid.setCustomNameVisible(animal.isCustomNameVisible());
        }

        humanoid.setPersistenceRequired();
        humanoid.setOwnerUUID(player.getUUID());
        humanoid.setTame(true, false);
        humanoid.setOrderedToSit(true);

        animal.getCommandSenderWorld().addFreshEntity(humanoid);
        animal.discard();
    }

    public void spawnHumanoidAnimal(HumanoidAnimalEntity humanoid, Animal animal, Player player, HumanoidAnimalVariant variant) {
        humanoid.setVariant(variant);
        spawnHumanoidAnimal(humanoid, animal, player);
    }
}