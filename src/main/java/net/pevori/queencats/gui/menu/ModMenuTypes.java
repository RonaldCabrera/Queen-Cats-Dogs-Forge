package net.pevori.queencats.gui.menu;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.gui.screen.HumanoidAnimalScreen;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, QueenCats.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<HumanoidAnimalMenu>> HUMANOID_ANIMAL_MENU =
            registerMenuType(HumanoidAnimalMenu::new, "humanoid_animal_menu");

    private static <T extends AbstractContainerMenu> DeferredHolder<MenuType<?>, MenuType<T>> registerMenuType(
            IContainerFactory<T> factory, String name) {
        return MENUS.register(name, () -> IMenuTypeExtension.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }

    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(HUMANOID_ANIMAL_MENU.get(), HumanoidAnimalScreen::new);
    }
}