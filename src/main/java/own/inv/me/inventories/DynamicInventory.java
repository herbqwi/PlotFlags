package own.inv.me.inventories;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;

public class DynamicInventory {

    public DynamicInventory(ArrayList<ItemStack> items) {
        int rows = (int) Math.ceil((double) items.size() / 9);
        Inventory inventory = Bukkit.createInventory(null, rows * 9, "Dynamic Inventory");

        for (int i = 0; i < items.size(); i++) {
            inventory.setItem(i, items.get(i));
        }

        for (int i = items.size(); i < rows * 9; i++) {
            inventory.setItem(i, new ItemStack(Material.AIR));
        }
    }
}