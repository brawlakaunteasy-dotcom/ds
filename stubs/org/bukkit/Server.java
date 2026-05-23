package org.bukkit;

import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

import java.util.Collection;
import java.util.UUID;
import java.util.logging.Logger;

public interface Server {
    PluginManager getPluginManager();
    BukkitScheduler getScheduler();
    Collection<? extends Player> getOnlinePlayers();
    Player getPlayer(UUID id);
    Player getPlayer(String name);
    Logger getLogger();
    Inventory createInventory(InventoryHolder owner, int size, String title);
}
