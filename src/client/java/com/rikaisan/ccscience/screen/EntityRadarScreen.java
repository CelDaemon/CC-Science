package com.rikaisan.ccscience.screen;

import com.rikaisan.ccscience.menu.EntityRadarMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;import net.minecraft.world.entity.player.Inventory;

public class EntityRadarScreen extends AbstractContainerScreen<EntityRadarMenu> {
    private static final ResourceLocation HOPPER_LOCATION = ResourceLocation.withDefaultNamespace("textures/gui/container/hopper.png");

    public EntityRadarScreen(EntityRadarMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        imageHeight = 133;
        inventoryLabelY = imageHeight - 94;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
        super.render(guiGraphics, i, j, f);
        renderTooltip(guiGraphics, i, j);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float f, int i, int j) {
        int k = (width - imageWidth) / 2;
        int l = (height - imageHeight) / 2;
        guiGraphics.blit(HOPPER_LOCATION, k, l, 0, 0, imageWidth, imageHeight);
    }
}
