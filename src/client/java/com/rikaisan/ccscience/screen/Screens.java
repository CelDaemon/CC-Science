package com.rikaisan.ccscience.screen;

import com.rikaisan.ccscience.menu.MenuTypes;
import net.minecraft.client.gui.screens.MenuScreens;

public class Screens {

    public static void initialize() {
        MenuScreens.register(MenuTypes.ENTITY_RADAR, EntityRadarScreen::new);
    }
}
