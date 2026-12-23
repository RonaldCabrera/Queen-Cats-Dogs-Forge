package net.pevori.queencats.item;

import net.minecraft.world.food.Foods;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.ModEntityTypes;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(QueenCats.MOD_ID);

    public static final DeferredItem<Item> GOLDEN_FISH = ITEMS.register("golden_fish",
            () -> new GlintedItem(new GlintedItem.Properties().food(Foods.GOLDEN_APPLE)));

    public static final DeferredItem<Item> GOLDEN_BONE = ITEMS.register("golden_bone",
            () -> new GlintedItem(new GlintedItem.Properties()));

    public static final DeferredItem<Item> GOLDEN_WHEAT = ITEMS.register("golden_wheat",
            () -> new GlintedItem(new GlintedItem.Properties()));

    public static final DeferredItem<Item> KEMOMIMI_POTION = ITEMS.register("kemomimi_potion",
            () -> new KemomimiPotion(new KemomimiPotion.Properties()));

    public static final DeferredItem<DeferredSpawnEggItem> QUEEN_CAT_SPAWN_EGG = ITEMS.register("queen_cat_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.QUEEN_CAT, 0xF3F7FA, 0xB9EDFE,
                    new Item.Properties()));

    public static final DeferredItem<DeferredSpawnEggItem> PRINCESS_CAT_SPAWN_EGG = ITEMS.register("princess_cat_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.PRINCESS_CAT, 0xF3F7FA, 0xB9EDFE,
                    new Item.Properties()));

    public static final DeferredItem<DeferredSpawnEggItem> QUEEN_DOG_SPAWN_EGG = ITEMS.register("queen_dog_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.QUEEN_DOG, 0xF3F7FA, 0x844204,
                    new Item.Properties()));

    public static final DeferredItem<DeferredSpawnEggItem> PRINCESS_DOG_SPAWN_EGG = ITEMS.register("princess_dog_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.PRINCESS_DOG, 0xF3F7FA, 0x844204,
                    new Item.Properties()));

    public static final DeferredItem<DeferredSpawnEggItem> QUEEN_BUNNY_SPAWN_EGG = ITEMS.register("queen_bunny_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.QUEEN_BUNNY, 0xF3F7FA, 0xA020F0,
                    new Item.Properties()));

    public static final DeferredItem<DeferredSpawnEggItem> PRINCESS_BUNNY_SPAWN_EGG = ITEMS.register("princess_bunny_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.PRINCESS_BUNNY, 0xF3F7FA, 0xDB68ED,
                    new Item.Properties()));

    public static final DeferredItem<DeferredSpawnEggItem> QUEEN_COW_SPAWN_EGG = ITEMS.register("queen_cow_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.QUEEN_COW, 0xF3F7FA, 0x403424,
                    new Item.Properties()));

    public static final DeferredItem<DeferredSpawnEggItem> PRINCESS_COW_SPAWN_EGG = ITEMS.register("princess_cow_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.PRINCESS_COW, 0xF3F7FA, 0x1D140E,
                    new Item.Properties()));

    public static final DeferredItem<DeferredSpawnEggItem> QUEEN_SHEEP_SPAWN_EGG = ITEMS.register("queen_sheep_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.QUEEN_SHEEP, 0xF3F7FA, 0x403424,
                    new Item.Properties()));

    public static final DeferredItem<DeferredSpawnEggItem> PRINCESS_SHEEP_SPAWN_EGG = ITEMS.register("princess_sheep_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntityTypes.PRINCESS_SHEEP, 0xF3F7FA, 0x1D140E,
                    new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}