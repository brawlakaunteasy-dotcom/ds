package org.bukkit;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.plugin.PluginManager;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.Collection;
import java.util.UUID;

public final class Bukkit {
    private static Server server;

    private Bukkit() {}

    public static Server getServer() { return server; }
    public static void setServer(Server s) { server = s; }

    public static PluginManager getPluginManager() { return server.getPluginManager(); }
    public static BukkitScheduler getScheduler() { return server.getScheduler(); }
    public static Collection<? extends Player> getOnlinePlayers() { return server.getOnlinePlayers(); }
    public static Player getPlayer(UUID id) { return server.getPlayer(id); }
    public static Player getPlayer(String name) { return server.getPlayer(name); }
    public static Inventory createInventory(InventoryHolder owner, int size, String title) {
        return server.createInventory(owner, size, title);
    }
    public static Inventory createInventory(InventoryHolder owner, int size) {
        return server.createInventory(owner, size, "");
    }
}
