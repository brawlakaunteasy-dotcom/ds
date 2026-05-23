package uz.exantibot.listener;

import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import uz.exantibot.ExAntiBotFillter;
import uz.exantibot.manager.VerificationManager;
import uz.exantibot.manager.VerificationSession;

public class InventoryClickListener implements Listener {

    private final ExAntiBotFillter plugin;

    public InventoryClickListener(ExAntiBotFillter plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onClick(InventoryClickEvent event) {
        HumanEntity who = event.getWhoClicked();
        if (!(who instanceof Player)) return;

        Player player = (Player) who;
        VerificationManager mgr = plugin.getVerificationManager();
        if (!mgr.isVerifying(player.getUniqueId())) return;

        VerificationSession session = mgr.getSession(player.getUniqueId());
        if (session == null) return;

        // Always block inventory mutations during verification
        event.setCancelled(true);

        // Only react to clicks inside the verification menu's top inventory
        Inventory clicked = event.getClickedInventory();
        if (clicked == null || clicked != session.getCurrentMenu()) {
            // Click in player inventory or outside - ignore (already cancelled)
            return;
        }

        int slot = event.getSlot();
        ItemStack item = event.getCurrentItem();

        // Empty slot (e.g. cookie already collected) - just ignore
        if (item == null || item.getType() == null || item.getType() == Material.AIR) {
            return;
        }

        boolean isCookie = item.getType() == Material.COOKIE;
        boolean isRightClick = event.getClick() != null && event.getClick().isRightClick();

        if (isCookie && isRightClick) {
            // Correct action
            mgr.onCookieClicked(player, session, slot);
        } else {
            // Wrong action: either clicked a non-cookie OR left-clicked a cookie
            mgr.onWrongAction(player, session);
        }
    }
}
