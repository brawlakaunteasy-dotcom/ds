package uz.exantibot.listener;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import uz.exantibot.ExAntiBotFillter;
import uz.exantibot.manager.VerificationManager;
import uz.exantibot.manager.VerificationSession;

/**
 * Freezes the player at their join location (yaw/pitch are still allowed).
 */
public class PlayerMoveListener implements Listener {

    private final ExAntiBotFillter plugin;

    public PlayerMoveListener(ExAntiBotFillter plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        VerificationManager mgr = plugin.getVerificationManager();
        if (!mgr.isVerifying(player.getUniqueId())) return;

        VerificationSession session = mgr.getSession(player.getUniqueId());
        if (session == null) return;

        Location lock = session.getLockLocation();
        Location to = event.getTo();
        if (lock == null || to == null) return;

        // Allow head turning, but cancel positional movement
        if (to.getX() != lock.getX() || to.getY() != lock.getY() || to.getZ() != lock.getZ()) {
            event.setTo(new Location(
                    lock.getWorld(), lock.getX(), lock.getY(), lock.getZ(),
                    to.getYaw(), to.getPitch()));
        }
    }
}
