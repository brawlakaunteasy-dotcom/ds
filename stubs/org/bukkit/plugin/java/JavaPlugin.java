package org.bukkit.plugin.java;

import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;

import java.util.logging.Logger;

public abstract class JavaPlugin implements Plugin {
    private boolean enabled = true;
    private Logger logger;
    private String name = getClass().getSimpleName();

    public JavaPlugin() {}

    public void onEnable() {}
    public void onDisable() {}
    public void onLoad() {}

    public void saveDefaultConfig() {}
    public void reloadConfig() {}
    public void saveConfig() {}

    @Override public Server getServer() { return Bukkit.getServer(); }
    @Override public Logger getLogger() {
        if (logger == null) logger = Logger.getLogger(name);
        return logger;
    }
    @Override public boolean isEnabled() { return enabled; }
    @Override public String getName() { return name; }
}
