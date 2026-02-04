package com.rikaisan.ccscience.menu;

import com.rikaisan.ccscience.block.entity.EntityRadarBlockEntity;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class EntityRadarMenu extends AbstractContainerMenu {
    private final Container radarContainer;
    public EntityRadarMenu(int i, Inventory inventory) {
        this(i, inventory, new SimpleContainer(EntityRadarBlockEntity.CONTAINER_SIZE));
    }
    public EntityRadarMenu(int i, Inventory inventory, Container container) {
        super(MenuTypes.ENTITY_RADAR, i);
        radarContainer = container;
        checkContainerSize(container, EntityRadarBlockEntity.CONTAINER_SIZE);

        for (int x = 0; x < EntityRadarBlockEntity.CONTAINER_SIZE; x++) {
            this.addSlot(new Slot(container, x, 44 + x * 18, 20));
        }
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 9; x++) {
                this.addSlot(new Slot(inventory, x + y * 9 + 9, 8 + x * 18, y * 18 + 51));
            }
        }

        for (int x = 0; x < 9; x++) {
            this.addSlot(new Slot(inventory, x, 8 + x * 18, 109));
        }
    }

    @Override
    public @NotNull ItemStack quickMoveStack(Player player, int i) {
        final var slot = slots.get(i);
        if(!slot.hasItem())
            return ItemStack.EMPTY;
        final var currentStack = slot.getItem();
        final var originalStack = currentStack.copy();
        if(i < EntityRadarBlockEntity.CONTAINER_SIZE) {
            if(!moveItemStackTo(currentStack, EntityRadarBlockEntity.CONTAINER_SIZE, slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(currentStack, 0, EntityRadarBlockEntity.CONTAINER_SIZE, false)) {
            return ItemStack.EMPTY;
        }

        if(currentStack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        return originalStack;
    }

    @Override
    public boolean stillValid(Player player) {
        return radarContainer.stillValid(player);
    }
}
