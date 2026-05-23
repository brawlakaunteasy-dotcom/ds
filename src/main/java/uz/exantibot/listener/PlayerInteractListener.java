package uz.exantibot.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import uz.exantibot.ExAntiBotFillter;

/**
 * Cancels block/world interactions while verifying.
 */
public class PlayerInteractListener implements Listener {

    private final ExAntiBotFillter plugin;

    public PlayerInteractListener(ExAntiBotFillter plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInteract(PlayerInteractEvent event) {
        if (plugin.getVerificationManager().isVerifying(event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
        }
    }
}
