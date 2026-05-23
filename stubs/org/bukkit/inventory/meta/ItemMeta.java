package org.bukkit.inventory.meta;

import java.util.List;

public interface ItemMeta extends Cloneable {
    String getDisplayName();
    void setDisplayName(String name);
    boolean hasDisplayName();
    List<String> getLore();
    void setLore(List<String> lore);
    boolean hasLore();
}
