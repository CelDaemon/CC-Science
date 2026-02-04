package com.rikaisan.ccscience.block.entity;

import java.util.List;

import com.rikaisan.ccscience.menu.EntityRadarMenu;
import com.rikaisan.ccscience.peripheral.EntityRadarPeripheral;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuConstructor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

public class EntityRadarBlockEntity extends BlockEntity implements Container, MenuConstructor, MenuProvider {
    public static final int CONTAINER_SIZE = 4;
    private final EntityRadarPeripheral peripheral = new EntityRadarPeripheral();
    public int tickCounter = 0;
    private final NonNullList<ItemStack> items = NonNullList.withSize(4, ItemStack.EMPTY);

    public EntityRadarBlockEntity(BlockPos pos, BlockState state) {
        super(CCScienceBlockEntityType.ENTITY_RADAR, pos, state);
    }

    private List<Entity> getEntitiesInRadius(Level world, int radius) {
        radius = Math.abs(radius);
        final Vec3i boxRadius = new Vec3i(radius, radius, radius);
        return world.getEntities(null, AABB.encapsulatingFullBlocks(this.getBlockPos().subtract(boxRadius), this.getBlockPos().offset(boxRadius)));
    }

    public static void tick(Level world, BlockPos blockPos, BlockState blockState, EntityRadarBlockEntity entity) {
        entity.tick(world, blockPos, blockState);
    }

    public void tick(Level world, BlockPos blockPos, BlockState blockState) {
        this.tickCounter++;
        if (this.tickCounter >= 20) {
            sweep(world, blockPos, blockState);
            this.tickCounter = 0;
        }

        setChanged();
    }

    public void sweep(Level world, BlockPos blockPos, BlockState blockState) {
        peripheral.updateScanData(getEntitiesInRadius(world, 8), blockPos);
    }

    public EntityRadarPeripheral getPeripheral() {
        return this.peripheral;
    }
    
    @Override
    protected void saveAdditional(CompoundTag nbt, Provider registryLookup) {
        super.saveAdditional(nbt, registryLookup);
        nbt.putInt("tick_counter", tickCounter);
        ContainerHelper.saveAllItems(nbt, items, registryLookup);
    }

    @Override
    protected void loadAdditional(CompoundTag nbt, Provider registryLookup) {
        super.loadAdditional(nbt, registryLookup);
        tickCounter = nbt.getInt("tick_counter");
        ContainerHelper.loadAllItems(nbt, items, registryLookup);
    }

    @Override
    public int getContainerSize() {
        return CONTAINER_SIZE;
    }

    @Override
    public boolean isEmpty() {
        return items.stream().allMatch(ItemStack::isEmpty);
    }

    @Override
    public @NotNull ItemStack getItem(int i) {
        return items.get(i);
    }

    @Override
    public @NotNull ItemStack removeItem(int i, int j) {
        final var removed = ContainerHelper.removeItem(items, i, j);
        if(!removed.isEmpty()) {
            setChanged();
        }

        return removed;
    }

    @Override
    public @NotNull ItemStack removeItemNoUpdate(int i) {
        return ContainerHelper.takeItem(items, i);
    }

    @Override
    public void setItem(int i, ItemStack itemStack) {
        items.set(i, itemStack);
        itemStack.limitSize(getMaxStackSize(itemStack));
        setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public void clearContent() {
        items.clear();
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new EntityRadarMenu(i, inventory, this);
    }

    @Override
    public @NotNull Component getDisplayName() {
        return Component.literal("Entity Radar");
    }
}
