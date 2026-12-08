package uk.maxwellg.utils;

import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import uk.maxwellg.Main;

import java.io.File;
import java.io.IOException;

public class Indicator {
    
    private static File getPlayersFile(Plugin plugin) {
        if (!plugin.getDataFolder().exists()) {
            plugin.getDataFolder().mkdirs();
        }
    
        File file = new File(plugin.getDataFolder(), "players.yml");
    
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    
        return file;
    }
    
    public static void Apply(Plugin plugin, OfflinePlayer player, String rec) {
        if (rec.equalsIgnoreCase("off")) {
            DelRec(plugin, player);
        } else {
            SetRec(plugin, player, rec);
        }

        Main.getInstance().getPermissionManager().update(player, rec);
    }

    private static void SetRec(Plugin plugin, OfflinePlayer player, String rec) {
        File file = getPlayersFile(plugin);
        FileConfiguration config = YamlConfiguration.loadConfiguration(file);

        config.set("recording." + player.getUniqueId(), rec);
        save(file, config);
    }

    private static void DelRec(Plugin plugin, OfflinePlayer player) {
        File file = getPlayersFile(plugin);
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
