package uk.maxwellg;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.jetbrains.annotations.NotNull;

import java.io.File;

public class Placeholders extends PlaceholderExpansion {

    private final Main plugin;

    public Placeholders(Main plugin) {
        this.plugin = plugin;
    }

    public boolean canRegister() {
        return true;
    }

    public boolean persist() {
        return true;
    }

    @NotNull
    public String getAuthor() {
        return "Max__G";
    }

    @NotNull
    public String getIdentifier() {
        return "recording";
    }

    @NotNull
    public String getVersion() {
        return "1.0";
    }

    @Override
    public String onPlaceholderRequest(Player player, @NotNull String identifier) {
        if (player == null) {
            return "";
        }

        if (identifier.equalsIgnoreCase("indicator")) {
            File file = new File(plugin.getDataFolder(), "players.yml");
            FileConfiguration players = YamlConfiguration.loadConfiguration(file);

            String recording = players.getString("recording." + player.getUniqueId());

            if (recording == null || recording.equalsIgnoreCase("off")) {
                return "";
            } else if (recording.equalsIgnoreCase("live")) {
                return ChatColor.translateAlternateColorCodes('&',
                        plugin.getConfig().getString("prefix.live", ""));
            } else if (recording.equalsIgnoreCase("recording")) {
                return ChatColor.translateAlternateColorCodes('&',
                        plugin.getConfig().getString("prefix.recording", ""));
            }
        }

        return "";
    }
}
