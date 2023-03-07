package own.inv.me.utils.config;

import org.bukkit.configuration.file.FileConfiguration;

public class LangCfg {
    private static FileConfiguration langCfg = ConfigManager.langConfig;
    public static String getCommandMessage() {return ConfigManager.getText(langCfg, "Messages.command");}
    public static String getNoPermissionMessage() {return ConfigManager.getText(langCfg, "Messages.no_permission");}
}