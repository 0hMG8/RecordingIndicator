package uk.maxwellg.command;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import uk.maxwellg.utils.Indicator;

public class RiCommand implements CommandExecutor {
    private Plugin plugin;

    public RiCommand(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
            if (args[0].equalsIgnoreCase("reload")) {
                if (!sender.hasPermission("recordingindicator.reload")) {
                    sender.sendMessage(ChatColor.RED + "You don't have permission to do this.");
                    return true;
                }

                plugin.reloadPlugin();
                sender.sendMessage(ChatColor.GREEN + "RecordingIndicator configuration reloaded.");
                return true;
            }
        }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            for (String option : new String[]{"reload"}) {
                if (option.startsWith(args[0].toLowerCase())) {
                    completions.add(option);
                }
            }
        }

        return completions;
    }
}
