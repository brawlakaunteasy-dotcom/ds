package uz.exantibot.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import uz.exantibot.ExAntiBotFillter;

/**
 * Blocks every slash-command (e.g. /server, /spawn, /tp) until verification is finished.
 */
public class PlayerCommandPreprocessListener implements Listener {

    private final ExAntiBotFillter plugin;

    public PlayerCommandPreprocessListener(ExAntiBotFillter plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        if (plugin.getVerificationManager().isVerifying(event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
        }
    }
}
