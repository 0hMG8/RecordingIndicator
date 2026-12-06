package uk.maxwellg.command;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import uk.maxwellg.utils.Indicator;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RecordingCommand implements CommandExecutor, TabCompleter {
    private Plugin plugin;

    public RecordingCommand(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "You must be a player to execute this command.");
            return true;
        }

        Player player = (Player) sender;

        File file = new File(plugin.getDataFolder(), "players.yml");
        FileConfiguration players = YamlConfiguration.loadConfiguration(file);

        String recording = players.getString("recording." + player.getUniqueId());

        boolean currentRec = recording != null && recording.equalsIgnoreCase("recording");

        if (args.length > 1) {
            sender.sendMessage(ChatColor.RED + "Usage: /" + label + " [on/off]");
            return true;
        }

        boolean enable;

        if (args.length == 0) {
            enable = !currentRec;
        } else if (args[0].equalsIgnoreCase("on")) {
            enable = true;
        } else if (args[0].equalsIgnoreCase("off")) {
            enable = false;
        } else {
            sender.sendMessage(ChatColor.RED + "Usage: /" + label + " [on/off]");
            return true;
        }

        if (enable == currentRec) {
            return true;
        }

        Indicator.Apply(plugin, player, enable ? "recording" : "off");

        String messagePath = enable ? "lang.rec.on" : "lang.rec.off";
        String message = plugin.getConfig().getString(messagePath);

        if (message != null && !message.isEmpty()) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
        } else {
            plugin.getLogger().warning("Missing configuration message: " + messagePath);
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            for (String option : new String[]{"on", "off"}) {
                if (option.startsWith(args[0].toLowerCase())) {
                    completions.add(option);
                }
            }
        }

        return completions;
    }
}
