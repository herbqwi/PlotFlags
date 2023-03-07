package own.inv.me.commands;

import com.plotsquared.core.location.Location;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import own.inv.me.WBFlagsPlugin;
import own.inv.me.utils.config.LangCfg;

public class FlagsCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof  Player)) { System.out.println(WBFlagsPlugin.CONSOLE_PREFIX + "Only players can execute this command"); return false; }
        Player p = (Player) sender;
        if (!p.hasPermission("wbflags.commands.flags")) { p.sendMessage(LangCfg.getNoPermissionMessage()); return false; }

        if (cmd.getName().equalsIgnoreCase("flags")) {
            Bukkit.broadcastMessage("plots: " + WBFlagsPlugin.plotSquared.getPlotAreaManager().getPlotAreasSet(p.getWorld().getName()).toString());
        }
        return true;
    }
}