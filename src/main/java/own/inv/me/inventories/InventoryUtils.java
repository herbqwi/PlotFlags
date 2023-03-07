package own.inv.me.inventories;

import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class InventoryUtils {

    public static void setGlassBorder(Inventory inv) {
        ItemStack item = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        ItemMeta mitem = item.getItemMeta();
        mitem.setDisplayName("§7");
        item.setItemMeta(mitem);

        for (int i = 0; i < 54; i++) {
            if (i < 9 || i >= 45 || (i + 1)%9 == 0 || i%9 == 0) {
                inv.setItem(i, item);
            }
        }
    }
}
