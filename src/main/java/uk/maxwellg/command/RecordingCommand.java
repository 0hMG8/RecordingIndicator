package uk.maxwellg.command;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import uk.maxwellg.utils.Indicator;

public class RecordingCommand implements CommandExecutor {
    private Plugin plugin;

    public RecordingCommand(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "You must be a player to execute this command.");
                return true;
            } else {

                if (args.length < 1) {
                    sender.sendMessage(ChatColor.RED + "Usage: /" + label + " <on or off>");
                    return true;
                }

                Player player = (Player) sender;
                String stat = args[0];
                if (stat.equalsIgnoreCase("on")) {
                    Indicator.Apply(plugin, player, "recording");
                    sender.sendMessage("§4§lREC§r §7»§a You are now recording.");
                } else if (stat.equalsIgnoreCase("off")) {
                    Indicator.Apply(plugin, player, stat);
                    sender.sendMessage("§4§lREC§r §7»§c You are no longer recording.");
                } else {
                    sender.sendMessage(ChatColor.RED + "Usage: /" + label + " <on or off>");
                }
            }
        return true;
    }
}
