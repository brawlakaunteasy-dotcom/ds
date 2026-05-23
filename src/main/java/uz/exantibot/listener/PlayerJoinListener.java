package uz.exantibot.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import uz.exantibot.ExAntiBotFillter;

public class PlayerJoinListener implements Listener {

    private final ExAntiBotFillter plugin;

    public PlayerJoinListener(ExAntiBotFillter plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        // Bypass for ops/admins
        if (player.hasPermission("exantibot.bypass")) return;
        plugin.getVerificationManager().startVerification(player);
    }
}
