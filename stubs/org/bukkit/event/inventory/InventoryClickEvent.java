package org.bukkit.event.inventory;

import org.bukkit.event.HandlerList;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

public class InventoryClickEvent extends InventoryInteractEvent {
    private static final HandlerList handlers = new HandlerList();
    private final ClickType click;
    private final InventoryAction action;
    private int slot;
    private int rawSlot;
    private ItemStack current;
    private ItemStack cursor;

    public InventoryClickEvent(InventoryView view, ClickType type, int slot, ClickType click) {
        super(view);
        this.click = click;
        this.action = InventoryAction.NOTHING;
        this.slot = slot;
        this.rawSlot = slot;
    }

    public InventoryClickEvent(InventoryView view, ClickType type, int rawSlot, int slot, ClickType click, InventoryAction action) {
        super(view);
        this.click = click;
        this.action = action;
        this.slot = slot;
        this.rawSlot = rawSlot;
    }

    public ClickType getClick() { return click; }
    public InventoryAction getAction() { return action; }
    public int getSlot() { return slot; }
    public int getRawSlot() { return rawSlot; }
    public ItemStack getCurrentItem() { return current; }
    public void setCurrentItem(ItemStack item) { this.current = item; }
    public ItemStack getCursor() { return cursor; }
    public void setCursor(ItemStack stack) { this.cursor = stack; }

    public boolean isLeftClick() { return click != null && click.isLeftClick(); }
    public boolean isRightClick() { return click != null && click.isRightClick(); }
    public boolean isShiftClick() { return click != null && click.isShiftClick(); }

    public Inventory getClickedInventory() {
        if (rawSlot < 0) return null;
        return getView().getTopInventory();
    }

    public org.bukkit.entity.HumanEntity getWhoClicked() { return getView().getPlayer(); }

    @Override public HandlerList getHandlers() { return handlers; }
    public static HandlerList getHandlerList() { return handlers; }
}
