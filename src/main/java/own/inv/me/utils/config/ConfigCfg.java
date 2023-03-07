package own.inv.me.utils.config;

import org.bukkit.configuration.file.FileConfiguration;
import own.inv.me.WBFlagsPlugin;

public class ConfigCfg {
    private static FileConfiguration configCfg = WBFlagsPlugin.instance.getConfig();

    public static boolean getAllowTrusted() {return configCfg.getBoolean("allow_trusted");}
    public static boolean getAllowMembers() {return configCfg.getBoolean("allow_members");}
}