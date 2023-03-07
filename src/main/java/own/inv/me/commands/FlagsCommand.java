package own.inv.me.commands;

import com.plotsquared.core.PlotAPI;
import com.plotsquared.core.PlotSquared;
import com.plotsquared.core.location.Location;
import com.plotsquared.core.player.PlotPlayer;
import com.plotsquared.core.plot.Plot;
import com.plotsquared.core.plot.flag.GlobalFlagContainer;
import com.plotsquared.core.plot.flag.PlotFlag;
import com.plotsquared.core.plot.flag.implementations.PvpFlag;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import own.inv.me.WBFlagsPlugin;
import own.inv.me.inventories.FlagInventory;
import own.inv.me.utils.config.ConfigCfg;
import own.inv.me.utils.config.ConfigManager;
import own.inv.me.utils.config.LangCfg;

public class FlagsCommand implements CommandExecutor {

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof  Player)) { System.out.println(WBFlagsPlugin.CONSOLE_PREFIX + "Only players can execute this command"); return false; }
        Player p = (Player) sender;
        if (!p.hasPermission("wbflags.commands.flags")) { p.sendMessage(LangCfg.getNoPermissionMessage()); return false; }

        if (cmd.getName().equalsIgnoreCase("flags")) {
            PlotAPI plotAPI = new PlotAPI();
            PlotPlayer plotPlayer = plotAPI.wrapPlayer(p.getUniqueId());
            Plot plot = plotPlayer.getCurrentPlot();

            if (plot == null) {
                ConfigManager.sendMessage(p, LangCfg.getNoPlotMessage());
                return false;
            }

            if (plot.getOwners().contains(p.getUniqueId()) || (ConfigCfg.getAllowTrusted() && plot.getTrusted().contains(p.getUniqueId())) || (ConfigCfg.getAllowMembers() && plot.getMembers().contains(p.getUniqueId()))) {
                p.openInventory(FlagInventory.getInventory(plot));
            } else {
                ConfigManager.sendMessage(p, LangCfg.getNoPermissionMessage());
            }

//            boolean pvp = plot.getFlag(PvpFlag.class);
//            p.sendMessage("pvp:" + pvp);
//            plot.setFlag(PvpFlag.class, "false");
//            for (PlotFlag<?, ?> flag : plot.getFlags()) {
//                Bukkit.broadcastMessage("test");
//                Bukkit.broadcastMessage("flag: " + flag.getName());
//                Bukkit.broadcastMessage("flag: " + flag.getValue());
//            }

        }
        return true;
    }
}