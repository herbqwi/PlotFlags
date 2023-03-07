package own.inv.me.inventories;

import com.plotsquared.core.PlotAPI;
import com.plotsquared.core.player.PlotPlayer;
import com.plotsquared.core.plot.Plot;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import own.inv.me.utils.Pair;
import own.inv.me.utils.config.ConfigCfg;
import own.inv.me.utils.config.ConfigManager;
import own.inv.me.utils.config.ItemsCfg;
import own.inv.me.utils.config.LangCfg;

import java.util.ArrayList;
import java.util.HashMap;

public class FlagInventory implements Listener {

    public static Inventory getInventory(Plot plot) {
        Inventory inv = Bukkit.createInventory(null, 54, "§6§lPlot Flags");
        InventoryUtils.setGlassBorder(inv);

        ArrayList<Pair<ItemStack, ItemStack>> flagItems = ItemsCfg.getFlagItems(plot);

        int[] availableSlots = {10, 11, 12, 13, 14, 15, 16,  28, 29, 30, 31, 32, 33, 34};

        for (int i = 0; i < Math.min(flagItems.size(), 14); i++) {
            inv.setItem(availableSlots[i], flagItems.get(i).getKey());
            inv.setItem(availableSlots[i] + 9, flagItems.get(i).getValue());
        }
        return inv;
    }

    public static boolean toggleFlag(Player p, Plot plot, String flagKey) {
        HashMap<String, Class> flagsHashMap = ItemsCfg.getFlagsHashMap();
        boolean flagStatus = plot.getFlag(flagsHashMap.get(flagKey)).toString().equalsIgnoreCase("true");
        plot.setFlag(flagsHashMap.get(flagKey), Boolean.toString(!flagStatus));
        p.openInventory(getInventory(plot));
        return !flagStatus;
    }

    @EventHandler
    public static void onInventoryClick(InventoryClickEvent e) {
        String title = e.getView().getTitle();
        if (title.equalsIgnoreCase("§6§lPlot Flags")) {
            Player p = (Player) e.getWhoClicked();
            e.setCancelled(true);
            ItemStack item = e.getCurrentItem();
            int slot = e.getSlot();
            if ((slot >= 19 && slot <= 25) || (slot >= 37 && slot <= 43)) {
                ItemMeta mitem = item.getItemMeta();
                PersistentDataContainer pc = mitem.getPersistentDataContainer();
                String flagKey = pc.get(NamespacedKey.minecraft("flag"), PersistentDataType.STRING);

                PlotAPI plotAPI = new PlotAPI();
                PlotPlayer plotPlayer = plotAPI.wrapPlayer(p.getUniqueId());
                Plot plot = plotPlayer.getCurrentPlot();

                boolean newFlag = toggleFlag(p, plot, flagKey);

                ConfigManager.sendMessage(p, LangCfg.getFlagUpdated(flagKey, newFlag));
            }
        }
    }
}
