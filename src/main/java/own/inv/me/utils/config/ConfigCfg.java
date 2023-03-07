package own.inv.me.utils.config;

import org.bukkit.configuration.file.FileConfiguration;
import own.inv.me.WBFlagsPlugin;

public class ConfigCfg {
    private static FileConfiguration configCfg = WBFlagsPlugin.instance.getConfig();

    public static class DatabaseParameters {
        public static String host = ConfigManager.getText(configCfg, "Database.host");
        public static String port = ConfigManager.getText(configCfg, "Database.port");
        public static String database = ConfigManager.getText(configCfg, "Database.database");
        public static String username = ConfigManager.getText(configCfg, "Database.username");
        public static String password = ConfigManager.getText(configCfg, "Database.password");
    }
}