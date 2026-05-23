package uz.exantibot.manager;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.scheduler.BukkitRunnable;
import uz.exantibot.ExAntiBotFillter;
import uz.exantibot.menu.MenuFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Owns all active verification sessions and orchestrates their lifecycle.
 */
public class VerificationManager {

    public static final int TIMEOUT_SECONDS = 60;

    private final ExAntiBotFillter plugin;
    private final Map<UUID, VerificationSession> sessions = new HashMap<UUID, VerificationSession>();

    public VerificationManager(ExAntiBotFillter plugin) {
        this.plugin = plugin;
    }

    public boolean isVerifying(UUID id) {
        return sessions.containsKey(id);
    }

    public VerificationSession getSession(UUID id) {
        return sessions.get(id);
    }

    /** Begins verification for a freshly-joined player. */
    public void startVerification(final Player player) {
        if (player == null || sessions.containsKey(player.getUniqueId())) return;

        VerificationSession session = new VerificationSession(player.getUniqueId());
        session.setLockLocation(player.getLocation().clone());
        sessions.put(player.getUniqueId(), session);

        openMenu(player, session);
        scheduleTimeout(player, session);
    }

    /** (Re)opens the current attempt menu for the player. */
    public void openMenu(final Player player, final VerificationSession session) {
        final Inventory inv = MenuFactory.build(session);
        // Open inside scheduler to avoid issues with InventoryClose/Open in the same tick
        new BukkitRunnable() {
            @Override
            public void run() {
                if (!player.isOnline()) return;
                session.setTransitioning(true);
                player.openInventory(inv);
                session.setTransitioning(false);
            }
        }.runTaskLater(plugin, 2L);
    }

    /** Schedules / re-schedules the global 60-second kick timer. */
    private void scheduleTimeout(final Player player, final VerificationSession session) {
        if (session.getTimeoutTask() != null) {
            session.getTimeoutTask().cancel();
        }
        session.setTimeoutTask(new BukkitRunnable() {
            @Override
            public void run() {
                if (sessions.containsKey(player.getUniqueId()) && !session.isCompleted()) {
                    sessions.remove(player.getUniqueId());
                    if (player.isOnline()) {
                        player.kickPlayer(ChatColor.RED + "Vaqt tugadi! Antibot tekshiruvidan o'tmadingiz.\n"
                                + ChatColor.GRAY + "Time expired. Anti-bot verification failed.");
                    }
                }
            }
        }.runTaskLater(plugin, TIMEOUT_SECONDS * 20L));
    }

    /** Called when the player correctly right-clicks a cookie. */
    public void onCookieClicked(Player player, VerificationSession session, int slot) {
        if (!session.isCookieSlot(slot)) return;
        session.removeCookieSlot(slot);
        session.incrementCookies();

        // Remove cookie from displayed menu
        if (session.getCurrentMenu() != null) {
            session.getCurrentMenu().setItem(slot, null);
        }

        if (session.getCookiesCollected() >= MenuFactory.COOKIE_COUNT) {
            completeVerification(player, session);
        }
    }

    /** Called whenever the player makes any wrong action inside the menu. */
    public void onWrongAction(final Player player, final VerificationSession session) {
        if (session.getAttempt() == 1) {
            // First mistake: regenerate menu as page (2/2)
            session.setAttempt(2);
            session.setTransitioning(true);
            new BukkitRunnable() {
                @Override
                public void run() {
                    if (!player.isOnline()) return;
                    player.closeInventory();
                    session.setTransitioning(false);
                    openMenu(player, session);
                    player.sendMessage(ChatColor.YELLOW + "Xatolik! Yana 1 imkon qoldi. "
                            + ChatColor.GRAY + "(One last chance.)");
                }
            }.runTask(plugin);
        } else {
            // Second mistake: kick
            session.setCompleted(true);
            if (session.getTimeoutTask() != null) session.getTimeoutTask().cancel();
            sessions.remove(player.getUniqueId());
            new BukkitRunnable() {
                @Override
                public void run() {
                    if (player.isOnline()) {
                        player.kickPlayer(ChatColor.RED + "Antibot tekshiruvidan o'tmadingiz!\n"
                                + ChatColor.GRAY + "Anti-bot verification failed.");
                    }
                }
            }.runTask(plugin);
        }
    }

    /** Successful verification cleanup. */
    public void completeVerification(final Player player, final VerificationSession session) {
        session.setCompleted(true);
        if (session.getTimeoutTask() != null) session.getTimeoutTask().cancel();
        sessions.remove(player.getUniqueId());

        new BukkitRunnable() {
            @Override
            public void run() {
                if (!player.isOnline()) return;
                session.setTransitioning(true);
                player.closeInventory();
                session.setTransitioning(false);
                player.sendMessage("");
                player.sendMessage(ChatColor.GREEN + "" + ChatColor.BOLD
                        + "Siz bot emasligingiz tasdiqlandi!");
                player.sendMessage(ChatColor.GRAY + "You are confirmed not a bot. / Vy ne bot.");
                player.sendMessage("");
            }
        }.runTask(plugin);
    }

    /** Removes session without any side-effects (used on quit). */
    public void removeSession(UUID playerId) {
        VerificationSession s = sessions.remove(playerId);
        if (s != null && s.getTimeoutTask() != null) {
            s.getTimeoutTask().cancel();
        }
    }

    /** Plugin disable cleanup. */
    public void shutdown() {
        for (VerificationSession s : sessions.values()) {
            if (s.getTimeoutTask() != null) s.getTimeoutTask().cancel();
        }
        sessions.clear();
    }
}
