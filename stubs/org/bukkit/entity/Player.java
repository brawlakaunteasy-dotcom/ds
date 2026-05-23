package org.bukkit.entity;

public interface Player extends HumanEntity {
    void sendMessage(String message);
    void sendMessage(String... messages);
    void kickPlayer(String message);
    boolean isOnline();
    boolean hasPermission(String permission);
}
