package own.inv.me;

import com.plotsquared.core.PlotAPI;
import com.plotsquared.core.PlotSquared;
import com.plotsquared.core.location.Location;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import own.inv.me.commands.FlagsCommand;
import own.inv.me.inventories.FlagInventory;
import own.inv.me.utils.config.ConfigManager;
import own.inv.me.utils.Pair;

import java.io.IOException;

public class WBFlagsPlugin extends JavaPlugin implements Listener {

    public static WBFlagsPlugin instance;
    public static String CONSOLE_PREFIX = "[WBFlags] ";

    public static PlotSquared plotSquared;
    public static PlotAPI plotAPI;

    public void onEnable() {
        instance = this;
        plotSquared = PlotSquared.get();

        try { // Config Management
            ConfigManager.initFiles();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        registerEvents(this, new FlagInventory());
        registerCommands(new Pair<CommandExecutor, String>(new FlagsCommand(), "flags"));

        System.out.println(CONSOLE_PREFIX + "Plugin has been enabled!");
    }

    public void onDisable() {
        System.out.println(CONSOLE_PREFIX + "Plugin has been disabled!");
    }

    public void registerEvents(Listener... events) {
        for (Listener event : events) {
            Bukkit.getServer().getPluginManager().registerEvents(event, this);
        }
    }

    public void registerCommands(Pair<CommandExecutor, String>... commands) {
        for (Pair<CommandExecutor, String> command : commands) {
            getCommand(command.getValue()).setExecutor(command.getKey());
        }
    }
}