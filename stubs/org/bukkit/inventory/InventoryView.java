package org.bukkit.inventory;

import org.bukkit.entity.HumanEntity;

public abstract class InventoryView {
    public abstract Inventory getTopInventory();
    public abstract Inventory getBottomInventory();
    public abstract HumanEntity getPlayer();
    public abstract String getTitle();
    public abstract void close();
}
