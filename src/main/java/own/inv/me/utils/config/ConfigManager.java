package own.inv.me.utils.config;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import own.inv.me.WBFlagsPlugin;
import own.inv.me.utils.Pair;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class ConfigManager {
    public static File config, lang, items;
    public static FileConfiguration langConfig, itemsConfig;

    public static void initFiles() throws IOException {

        config = new File(WBFlagsPlugin.instance.getDataFolder(), "config.yml");
        if (!config.exists()) {
            WBFlagsPlugin.instance.saveResource("config.yml", false);
        }

        lang = new File(WBFlagsPlugin.instance.getDataFolder(), "lang.yml");
        if (!lang.exists()) {
            WBFlagsPlugin.instance.saveResource("lang.yml", false);
        }
        langConfig = YamlConfiguration.loadConfiguration(lang);

        items = new File(WBFlagsPlugin.instance.getDataFolder(), "items.yml");
        if (!items.exists()) {
            WBFlagsPlugin.instance.saveResource("items.yml", false);
        }
        itemsConfig = YamlConfiguration.loadConfiguration(items);

        saveLang();
        saveItems();
    }

    public static void saveLang() throws IOException {
        langConfig.save(lang);
    }

    public static void saveItems() throws IOException {
        itemsConfig.save(items);
    }

    public static void sendMessage(Player p, String msg) {
        if (msg == null || msg.equalsIgnoreCase("")) return;
        p.sendMessage(msg);
    }

    private static String replaceText(String str, Pair<String, String>... replaces) {
        str = str.replaceAll("&", "§");
        for (Pair<String, String> pair : replaces) {
            str = str.replaceAll(pair.getKey(), pair.getValue());
        }
        return str;
    }

    protected static String getText(FileConfiguration cfg, String path) {
        return (cfg.contains(path)? cfg.getString(path).replaceAll("&", "§").replaceAll("%prefix%", getPrefix()) : null);
    }

    protected static String getText(FileConfiguration cfg, String path, Pair<String, String>... replaces) {
        if (cfg.contains(path)) {
            return replaceText(getText(cfg, path), replaces);
        } else {
            return null;
        }
    }

    public static ArrayList<String> getList(FileConfiguration cfg, String path) {
        ArrayList<String> arr = new ArrayList<String>();
        for (String str : cfg.getStringList(path)) {
            arr.add(replaceText(str, new Pair<String, String>("&", "§")));
        }
        return arr;
    }

    public static ArrayList<String> getList(FileConfiguration cfg, String path, Pair<String, String>... replaces) {
        ArrayList<String> arr = new ArrayList<String>();
        for (String str : cfg.getStringList(path)) {
            arr.add(replaceText(str, replaces));
        }
        return arr;
    }

    public static String getPrefix() {
        return langConfig.contains("Messages.prefix")? langConfig.getString("Messages.prefix").replaceAll("&", "§") : null;
    }

    public static ItemStack getItem(String path, Pair<String, String>... replaces) {

        String itemName = getText(itemsConfig, path + ".Name", replaces);
        ArrayList<String> itemLore = getList(itemsConfig, path + ".Lore", replaces);
        Material itemMaterial = Material.getMaterial(getText(itemsConfig, path + ".Material"));
        if (itemMaterial == null) {
            Bukkit.broadcastMessage("null material: " + getText(itemsConfig, path + ".Material"));
            itemMaterial = Material.DARK_OAK_TRAPDOOR;
        }

        ItemStack item = new ItemStack(itemMaterial);
        ItemMeta mitem = item.getItemMeta();
        mitem.setDisplayName(itemName);
        mitem.setLore(itemLore);
        item.setItemMeta(mitem);

        return item;
    }
}
