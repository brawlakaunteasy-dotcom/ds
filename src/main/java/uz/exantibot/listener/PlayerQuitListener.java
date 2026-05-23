package uz.exantibot.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import uz.exantibot.ExAntiBotFillter;

public class PlayerQuitListener implements Listener {

    private final ExAntiBotFillter plugin;

    public PlayerQuitListener(ExAntiBotFillter plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        plugin.getVerificationManager().removeSession(event.getPlayer().getUniqueId());
    }
}
