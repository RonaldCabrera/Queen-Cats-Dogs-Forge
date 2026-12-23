package net.pevori.queencats.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.custom.*;

public class ModEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, QueenCats.MOD_ID);

    public static final float queenSizeHeight = 1.9f;
    public static final float queenSizeWidth = 0.5f;
    public static final float princessSizeHeight = 1.7f;
    public static final float princessSizeWidth = 0.5f;

    public static final DeferredHolder<EntityType<?>, EntityType<QueenCatEntity>> QUEEN_CAT = ENTITY_TYPES.register("queen_cat",
            () -> EntityType.Builder.of(QueenCatEntity::new, MobCategory.CREATURE)
                    .sized(queenSizeWidth, queenSizeHeight)
                    .build(ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "queen_cat").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<QueenDogEntity>> QUEEN_DOG = ENTITY_TYPES.register("queen_dog",
            () -> EntityType.Builder.of(QueenDogEntity::new, MobCategory.CREATURE)
                    .sized(queenSizeWidth, queenSizeHeight)
                    .build(ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "queen_dog").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<QueenBunnyEntity>> QUEEN_BUNNY = ENTITY_TYPES.register("queen_bunny",
            () -> EntityType.Builder.of(QueenBunnyEntity::new, MobCategory.CREATURE)
                    .sized(queenSizeWidth, queenSizeHeight)
                    .build(ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "queen_bunny").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<QueenCowEntity>> QUEEN_COW = ENTITY_TYPES.register("queen_cow",
            () -> EntityType.Builder.of(QueenCowEntity::new, MobCategory.CREATURE)
                    .sized(queenSizeWidth, queenSizeHeight)
                    .build(ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "queen_cow").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<QueenSheepEntity>> QUEEN_SHEEP = ENTITY_TYPES.register("queen_sheep",
            () -> EntityType.Builder.of(QueenSheepEntity::new, MobCategory.CREATURE)
                    .sized(queenSizeWidth, queenSizeHeight)
                    .build(ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "queen_sheep").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<PrincessCatEntity>> PRINCESS_CAT = ENTITY_TYPES.register("princess_cat",
            () -> EntityType.Builder.of(PrincessCatEntity::new, MobCategory.CREATURE)
                    .sized(princessSizeWidth, princessSizeHeight)
                    .build(ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "princess_cat").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<PrincessDogEntity>> PRINCESS_DOG = ENTITY_TYPES.register("princess_dog",
            () -> EntityType.Builder.of(PrincessDogEntity::new, MobCategory.CREATURE)
                    .sized(princessSizeWidth, princessSizeHeight)
                    .build(ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "princess_dog").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<PrincessBunnyEntity>> PRINCESS_BUNNY = ENTITY_TYPES.register("princess_bunny",
            () -> EntityType.Builder.of(PrincessBunnyEntity::new, MobCategory.CREATURE)
                    .sized(princessSizeWidth, princessSizeHeight)
                    .build(ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "princess_bunny").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<PrincessCowEntity>> PRINCESS_COW = ENTITY_TYPES.register("princess_cow",
            () -> EntityType.Builder.of(PrincessCowEntity::new, MobCategory.CREATURE)
                    .sized(princessSizeWidth, princessSizeHeight)
                    .build(ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "princess_cow").toString()));

    public static final DeferredHolder<EntityType<?>, EntityType<PrincessSheepEntity>> PRINCESS_SHEEP = ENTITY_TYPES.register("princess_sheep",
            () -> EntityType.Builder.of(PrincessSheepEntity::new, MobCategory.CREATURE)
                    .sized(princessSizeWidth, princessSizeHeight)
                    .build(ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "princess_sheep").toString()));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}