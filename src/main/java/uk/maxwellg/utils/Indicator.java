package uk.maxwellg.utils;

import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;

public class Indicator {

    public static void Apply(Plugin plugin, OfflinePlayer player, String rec) {
        if (rec.equalsIgnoreCase("off")) {
            DelRec(plugin, player);
        } else {
            SetRec(plugin, player, rec);
        }
    }

    private static void SetRec(Plugin plugin, OfflinePlayer player, String rec) {
        File file = new File(plugin.getDataFolder(), "players.yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(file);

        config.set("recording." + player.getUniqueId(), rec);
        save(file, config);
    }

    private static void DelRec(Plugin plugin, OfflinePlayer player) {
        File file = new File(plugin.getDataFolder(), "players.yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(file);

        config.set("recording." + player.getUniqueId(), null);
        save(file, config);
    }

    private static void save(File file, FileConfiguration config) {
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static final String[] TabCompletes = {"on", "off"};

}
