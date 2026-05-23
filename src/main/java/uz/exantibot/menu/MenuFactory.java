package uz.exantibot.menu;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import uz.exantibot.manager.VerificationSession;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * Builds the cookie verification menu.
 */
public final class MenuFactory {

    public static final int MENU_SIZE = 54;
    public static final int COOKIE_COUNT = 5;

    /** Materials placed in non-cookie slots as decoys. Only 1.13+ safe names are used. */
    private static final Material[] DECOYS = new Material[] {
            Material.DIRT, Material.COBBLESTONE, Material.OAK_LOG, Material.OAK_PLANKS,
            Material.IRON_INGOT, Material.GOLD_INGOT, Material.DIAMOND, Material.EMERALD,
            Material.REDSTONE, Material.COAL, Material.APPLE, Material.BREAD,
            Material.CARROT, Material.POTATO, Material.WHEAT, Material.SUGAR,
            Material.EGG, Material.BOOK, Material.PAPER, Material.FEATHER,
            Material.BONE, Material.STRING, Material.GUNPOWDER, Material.STICK,
            Material.ARROW, Material.GOLDEN_APPLE, Material.PUMPKIN, Material.MELON,
            Material.IRON_PICKAXE, Material.GOLDEN_PICKAXE, Material.IRON_SWORD,
            Material.GOLDEN_SWORD, Material.BOW, Material.FISHING_ROD,
            Material.FLINT, Material.SLIME_BALL, Material.SNOWBALL, Material.ENDER_PEARL,
            Material.BLAZE_ROD, Material.NETHER_WART, Material.GLOWSTONE_DUST,
            Material.REDSTONE_TORCH, Material.TORCH, Material.LEVER, Material.GLASS,
            Material.BRICK, Material.CLAY_BALL, Material.COMPASS, Material.CLOCK,
            Material.MAP, Material.LEATHER, Material.GOLD_NUGGET, Material.IRON_NUGGET,
            Material.QUARTZ, Material.OBSIDIAN, Material.SAND, Material.GRAVEL,
            Material.NETHERRACK, Material.SOUL_SAND, Material.GOLDEN_PICKAXE
    };

    private static final Random RANDOM = new Random();

    private MenuFactory() {}

    /**
     * Builds a fresh menu for the given session and returns the inventory.
     * Mutates the session: cookie slot set is regenerated, cookiesCollected reset to 0.
     */
    public static Inventory build(VerificationSession session) {
        String title = ChatColor.GOLD + "" + ChatColor.BOLD + "Cookie tanlang "
                + ChatColor.GRAY + "(" + session.getAttempt() + "/2)";
        Inventory inv = Bukkit.createInventory(null, MENU_SIZE, title);

        // Pick COOKIE_COUNT distinct slots
        Set<Integer> picked = new HashSet<Integer>();
        while (picked.size() < COOKIE_COUNT) {
            picked.add(RANDOM.nextInt(MENU_SIZE));
        }

        session.clearCookieSlots();
        session.setCookiesCollected(0);
        for (Integer s : picked) {
            session.addCookieSlot(s);
        }

        for (int i = 0; i < MENU_SIZE; i++) {
            if (picked.contains(i)) {
                inv.setItem(i, createCookie());
            } else {
                inv.setItem(i, createDecoy());
            }
        }
        session.setCurrentMenu(inv);
        return inv;
    }

    public static ItemStack createCookie() {
        ItemStack item = new ItemStack(Material.COOKIE, 1);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(ChatColor.GOLD + "" + ChatColor.BOLD + "Cookie (Pecheniya)");
            List<String> lore = new ArrayList<String>();
            lore.add(ChatColor.YELLOW + "Hammasini tanlang!");
            lore.add(ChatColor.GRAY + "Vyberite vse pechenya!");
            lore.add("");
            lore.add(ChatColor.GREEN + "Sichqonchaning o'ng tugmasini bosing");
            lore.add(ChatColor.DARK_GRAY + "(right-click / pravaya knopka myshi)");
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }

    public static ItemStack createDecoy() {
        Material material = DECOYS[RANDOM.nextInt(DECOYS.length)];
        if (material == null) material = Material.DIRT;
        ItemStack item = new ItemStack(material, 1);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(ChatColor.RED + "Bu cookie emas!");
            List<String> lore = new ArrayList<String>();
            lore.add(ChatColor.GRAY + "Bunga tegmang.");
            lore.add(ChatColor.DARK_GRAY + "Ne nazhimayte syuda!");
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }
}
