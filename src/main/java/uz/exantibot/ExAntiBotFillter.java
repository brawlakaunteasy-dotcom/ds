package uz.exantibot;

import org.bukkit.plugin.java.JavaPlugin;
import uz.exantibot.listener.AsyncPlayerChatListener;
import uz.exantibot.listener.InventoryClickListener;
import uz.exantibot.listener.InventoryCloseListener;
import uz.exantibot.listener.PlayerCommandPreprocessListener;
import uz.exantibot.listener.PlayerDropItemListener;
import uz.exantibot.listener.PlayerInteractListener;
import uz.exantibot.listener.PlayerJoinListener;
import uz.exantibot.listener.PlayerMoveListener;
import uz.exantibot.listener.PlayerQuitListener;
import uz.exantibot.manager.VerificationManager;

/**
 * ExAntiBotFillter
 * Cookie selection based anti-bot filter for Minecraft.
 * Compiled with Java 8 bytecode -> runs on Java 8 through Java 25 JVMs.
 */
public class ExAntiBotFillter extends JavaPlugin {

    private static ExAntiBotFillter instance;
    private VerificationManager verificationManager;

    @Override
    public void onEnable() {
        instance = this;
        this.verificationManager = new VerificationManager(this);

        // Register all listeners
        getServer().getPluginManager().registerEvents(new PlayerJoinListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerQuitListener(this), this);
        getServer().getPluginManager().registerEvents(new InventoryClickListener(this), this);
        getServer().getPluginManager().registerEvents(new InventoryCloseListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerMoveListener(this), this);
        getServer().getPluginManager().registerEvents(new AsyncPlayerChatListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerCommandPreprocessListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerInteractListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerDropItemListener(this), this);

        getLogger().info("ExAntiBotFillter v" + getName() + " enabled. Cookie verification active.");
    }

    @Override
    public void onDisable() {
        if (verificationManager != null) {
            verificationManager.shutdown();
        }
        getLogger().info("ExAntiBotFillter disabled.");
    }

    public static ExAntiBotFillter getInstance() {
        return instance;
    }

    public VerificationManager getVerificationManager() {
        return verificationManager;
    }
}
