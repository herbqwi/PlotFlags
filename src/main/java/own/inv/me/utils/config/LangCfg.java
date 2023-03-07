package own.inv.me.utils.config;

import org.bukkit.configuration.file.FileConfiguration;
import own.inv.me.utils.Pair;

public class LangCfg {
    private static FileConfiguration langCfg = ConfigManager.langConfig;
    public static String getCommandMessage() {return ConfigManager.getText(langCfg, "Messages.command");}
    public static String getNoPermissionMessage() {return ConfigManager.getText(langCfg, "Messages.no_permission");}
    public static String getNoPlotMessage() {return ConfigManager.getText(langCfg, "Messages.no_plot");}
    public static String getFlagUpdated(String flagName, boolean newFlag) {return ConfigManager.getText(langCfg, "Messages.flag_updated", new Pair<>("%flag_name%", flagName), new Pair<>("%flag_value%", Boolean.toString(newFlag)));}
}