package uz.exantibot.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import uz.exantibot.ExAntiBotFillter;

/**
 * Blocks item drops while verifying.
 */
public class PlayerDropItemListener implements Listener {

    private final ExAntiBotFillter plugin;

    public PlayerDropItemListener(ExAntiBotFillter plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDrop(PlayerDropItemEvent event) {
        if (plugin.getVerificationManager().isVerifying(event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
        }
    }
}
