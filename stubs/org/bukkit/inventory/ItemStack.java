package org.bukkit.inventory;

import org.bukkit.Material;
import org.bukkit.inventory.meta.ItemMeta;

public class ItemStack implements Cloneable {
    private Material type;
    private int amount = 1;
    private ItemMeta meta;

    public ItemStack(Material type) { this.type = type; }
    public ItemStack(Material type, int amount) { this.type = type; this.amount = amount; }

    public Material getType() { return type; }
    public void setType(Material type) { this.type = type; }
    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }

    public ItemMeta getItemMeta() { return meta; }
    public boolean setItemMeta(ItemMeta meta) { this.meta = meta; return true; }
    public boolean hasItemMeta() { return meta != null; }

    @Override
    public ItemStack clone() {
        try { return (ItemStack) super.clone(); } catch (CloneNotSupportedException e) { throw new Error(e); }
    }
}
