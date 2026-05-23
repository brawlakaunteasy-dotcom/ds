package uz.exantibot.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import uz.exantibot.ExAntiBotFillter;

/**
 * Blocks all chat from players who haven't passed verification.
 * Their messages are silently dropped (recipients cleared and event cancelled).
 */
public class AsyncPlayerChatListener implements Listener {

    private final ExAntiBotFillter plugin;

    public AsyncPlayerChatListener(ExAntiBotFillter plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onChat(AsyncPlayerChatEvent event) {
        if (plugin.getVerificationManager().isVerifying(event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
            if (event.getRecipients() != null) event.getRecipients().clear();
        }
    }
}
