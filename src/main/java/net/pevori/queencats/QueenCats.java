package net.pevori.queencats;

import com.mojang.logging.LogUtils;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.pevori.queencats.config.QueenCatsConfig;
import net.pevori.queencats.entity.ModEntityTypes;
import net.pevori.queencats.entity.client.*;
import net.pevori.queencats.gui.menu.ModMenuTypes;
import net.pevori.queencats.item.ModCreativeModeTab;
import net.pevori.queencats.item.ModItems;
import net.pevori.queencats.sound.ModSounds;
import org.slf4j.Logger;

@Mod(QueenCats.MOD_ID)
public class QueenCats {
    public static final String MOD_ID = "queencats";
    private static final Logger LOGGER = LogUtils.getLogger();
    public static boolean enableCatSounds = true;
    public static boolean enableDogSounds = true;
    public static boolean enableBunnySounds = true;
    public static boolean enableCowSounds = true;
    public static boolean enableSheepSounds = true;

    public QueenCats(IEventBus modEventBus, ModContainer modContainer) {
        ModCreativeModeTab.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, QueenCatsConfig.SERVER_SPEC, "queencats-common.toml");

        ModItems.register(modEventBus);
        ModSounds.register(modEventBus);
        ModEntityTypes.register(modEventBus);
        ModMenuTypes.register(modEventBus);

        modEventBus.addListener(this::setup);
        modEventBus.addListener(this::clientSetup);
        modEventBus.addListener(ModMenuTypes::registerScreens);
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::onConfigLoad);
    }

    private void onConfigLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() == QueenCatsConfig.SERVER_SPEC) {
            enableCatSounds = QueenCatsConfig.SERVER.enable_humanoid_cat_sounds.get();
            enableDogSounds = QueenCatsConfig.SERVER.enable_humanoid_dog_sounds.get();
            enableBunnySounds = QueenCatsConfig.SERVER.enable_humanoid_bunny_sounds.get();
            enableCowSounds = QueenCatsConfig.SERVER.enable_humanoid_cow_sounds.get();
            enableSheepSounds = QueenCatsConfig.SERVER.enable_humanoid_sheep_sounds.get();
        }
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        EntityRenderers.register(ModEntityTypes.QUEEN_CAT.get(), QueenCatRenderer::new);
        EntityRenderers.register(ModEntityTypes.QUEEN_DOG.get(), QueenDogRenderer::new);
        EntityRenderers.register(ModEntityTypes.QUEEN_BUNNY.get(), QueenBunnyRenderer::new);
        EntityRenderers.register(ModEntityTypes.QUEEN_COW.get(), QueenCowRenderer::new);
        EntityRenderers.register(ModEntityTypes.QUEEN_SHEEP.get(), QueenSheepRenderer::new);

        EntityRenderers.register(ModEntityTypes.PRINCESS_CAT.get(), PrincessCatRenderer::new);
        EntityRenderers.register(ModEntityTypes.PRINCESS_DOG.get(), PrincessDogRenderer::new);
        EntityRenderers.register(ModEntityTypes.PRINCESS_BUNNY.get(), PrincessBunnyRenderer::new);
        EntityRenderers.register(ModEntityTypes.PRINCESS_COW.get(), PrincessCowRenderer::new);
        EntityRenderers.register(ModEntityTypes.PRINCESS_SHEEP.get(), PrincessSheepRenderer::new);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() == ModCreativeModeTab.QUEENCATS_TAB.get()) {
            event.accept(ModItems.GOLDEN_FISH);
            event.accept(ModItems.GOLDEN_BONE);
            event.accept(ModItems.GOLDEN_WHEAT);
            event.accept(ModItems.KEMOMIMI_POTION);

            event.accept(ModItems.QUEEN_CAT_SPAWN_EGG);
            event.accept(ModItems.PRINCESS_CAT_SPAWN_EGG);

            event.accept(ModItems.QUEEN_DOG_SPAWN_EGG);
            event.accept(ModItems.PRINCESS_DOG_SPAWN_EGG);

            event.accept(ModItems.QUEEN_BUNNY_SPAWN_EGG);
            event.accept(ModItems.PRINCESS_BUNNY_SPAWN_EGG);

            event.accept(ModItems.QUEEN_COW_SPAWN_EGG);
            event.accept(ModItems.PRINCESS_COW_SPAWN_EGG);

            event.accept(ModItems.QUEEN_SHEEP_SPAWN_EGG);
            event.accept(ModItems.PRINCESS_SHEEP_SPAWN_EGG);
        }
    }

    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("Queen Cats, Online >:3");
    }
}