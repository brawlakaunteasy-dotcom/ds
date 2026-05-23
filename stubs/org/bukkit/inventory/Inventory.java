package org.bukkit.inventory;

import java.util.List;

public interface Inventory {
    int getSize();
    ItemStack getItem(int index);
    void setItem(int index, ItemStack item);
    ItemStack[] getContents();
    void setContents(ItemStack[] items);
    InventoryHolder getHolder();
    void clear();
    List<org.bukkit.entity.HumanEntity> getViewers();
}
