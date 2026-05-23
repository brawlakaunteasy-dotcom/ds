package uz.exantibot.listener;

import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.scheduler.BukkitRunnable;
import uz.exantibot.ExAntiBotFillter;
import uz.exantibot.manager.VerificationManager;
import uz.exantibot.manager.VerificationSession;

public class InventoryCloseListener implements Listener {

    private final ExAntiBotFillter plugin;

    public InventoryCloseListener(ExAntiBotFillter plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        HumanEntity who = event.getPlayer();
        if (!(who instanceof Player)) return;

        final Player player = (Player) who;
        final VerificationManager mgr = plugin.getVerificationManager();
        if (!mgr.isVerifying(player.getUniqueId())) return;

        final VerificationSession session = mgr.getSession(player.getUniqueId());
        if (session == null || session.isCompleted() || session.isTransitioning()) return;

        // Player closed the menu themselves - reopen it on next tick
        new BukkitRunnable() {
            @Override
            public void run() {
                if (!player.isOnline()) return;
                if (!mgr.isVerifying(player.getUniqueId())) return;
                if (session.isCompleted()) return;
                // Reopen the same menu (preserving current state)
                if (session.getCurrentMenu() != null) {
                    session.setTransitioning(true);
                    player.openInventory(session.getCurrentMenu());
                    session.setTransitioning(false);
                } else {
                    mgr.openMenu(player, session);
                }
            }
        }.runTaskLater(plugin, 2L);
    }
}
