package com.rikaisan.ccscience.menu;

import com.rikaisan.ccscience.CCScience;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public class MenuTypes {
    public static final MenuType<EntityRadarMenu> ENTITY_RADAR = register("entity_radar", EntityRadarMenu::new);

    private static <T extends AbstractContainerMenu> MenuType<T> register(String name, MenuType.MenuSupplier<T> menuSupplier) {
        return Registry.register(BuiltInRegistries.MENU, ResourceLocation.fromNamespaceAndPath(CCScience.MOD_ID, name), new MenuType<>(menuSupplier, FeatureFlags.VANILLA_SET));
    }

    public static void initialize() {
        // DUMMY
    }
}
