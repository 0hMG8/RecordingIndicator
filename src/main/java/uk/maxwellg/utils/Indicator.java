package uk.maxwellg.utils;

import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.io.IOException;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.Locale;

public class Indicator {
    private final Plugin plugin;

    public Indicator(Plugin plugin) {
        this.plugin = plugin;
    }

    public static void Apply(Plugin plugin, OfflinePlayer player, String rec) {
        if (!rec.equalsIgnoreCase("off")) {
            SetRec(plugin, player, rec);
        } else {
            DelRec(plugin, player);
        }
    }

    private static void SetRec(Plugin plugin, OfflinePlayer player, String rec) {
        File file = new File(plugin.getDataFolder(), "players.yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(file);
        config.set("recording." + player.getUniqueId(), rec);
        plugin.saveConfig();
    }

    private static void DelRec(Plugin plugin, OfflinePlayer player) {
        File file = new File(plugin.getDataFolder(), "players.yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(file);
        config.set("recording." + player.getUniqueId(), "");
        plugin.saveConfig();
    }

    public static String[] TabCompletes = {"on", "off"};

}

