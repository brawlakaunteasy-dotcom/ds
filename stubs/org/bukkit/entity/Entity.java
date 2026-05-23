package org.bukkit.entity;

import org.bukkit.Location;
import org.bukkit.World;

import java.util.UUID;

public interface Entity {
    UUID getUniqueId();
    Location getLocation();
    World getWorld();
    String getName();
}
