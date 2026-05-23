package uz.exantibot.manager;

import org.bukkit.Location;
import org.bukkit.inventory.Inventory;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Per-player verification state.
 */
public class VerificationSession {

    private final UUID playerId;
    private int attempt;            // 1 = (1/2),  2 = (2/2)
    private int cookiesCollected;
    private final Set<Integer> cookieSlots = new HashSet<Integer>();
    private Inventory currentMenu;
    private BukkitTask timeoutTask;
    private Location lockLocation;  // freeze location during verification
    private boolean completed;
    private boolean transitioning;  // true while we are programmatically closing/reopening the menu

    public VerificationSession(UUID playerId) {
        this.playerId = playerId;
        this.attempt = 1;
        this.cookiesCollected = 0;
    }

    public UUID getPlayerId() { return playerId; }

    public int getAttempt() { return attempt; }
    public void setAttempt(int attempt) { this.attempt = attempt; }

    public int getCookiesCollected() { return cookiesCollected; }
    public void setCookiesCollected(int cookiesCollected) { this.cookiesCollected = cookiesCollected; }
    public void incrementCookies() { this.cookiesCollected++; }

    public Set<Integer> getCookieSlots() { return cookieSlots; }
    public void clearCookieSlots() { this.cookieSlots.clear(); }
    public void addCookieSlot(int slot) { this.cookieSlots.add(slot); }
    public boolean isCookieSlot(int slot) { return cookieSlots.contains(slot); }
    public void removeCookieSlot(int slot) { this.cookieSlots.remove(slot); }

    public Inventory getCurrentMenu() { return currentMenu; }
    public void setCurrentMenu(Inventory currentMenu) { this.currentMenu = currentMenu; }

    public BukkitTask getTimeoutTask() { return timeoutTask; }
    public void setTimeoutTask(BukkitTask timeoutTask) { this.timeoutTask = timeoutTask; }

    public Location getLockLocation() { return lockLocation; }
    public void setLockLocation(Location lockLocation) { this.lockLocation = lockLocation; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public boolean isTransitioning() { return transitioning; }
    public void setTransitioning(boolean transitioning) { this.transitioning = transitioning; }
}
