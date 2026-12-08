package uk.maxwellg.utils;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.plugin.Plugin;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class PermissionManager implements Listener {

    private final Plugin plugin;
    private final Map<UUID, PermissionAttachment> attachments = new HashMap<>();

    public PermissionManager(Plugin plugin) {
        this.plugin = plugin;
    }

    public void update(OfflinePlayer offlinePlayer, String value) {
        if (!offlinePlayer.isOnline()) {
            return;
        }

        Player player = offlinePlayer.getPlayer();

        if (player == null) {
            return;
        }

        // Remove any existing attachment first
        remove(player);

        if (!plugin.getConfig().getBoolean("permissions.enabled", true)) {
            return;
        }

        // Check whether the recording value should trigger restrictions
        List<String> restrictedValues = plugin.getConfig().getStringList(
                "permissions.disabled-while"
        );

        if (value == null || !restrictedValues.contains(value.toLowerCase())) {
            return;
        }

        // Apply permission restrictions
        List<String> permissions = plugin.getConfig().getStringList(
                "permissions.disabled-permissions"
        );

        PermissionAttachment attachment = player.addAttachment(plugin);

        for (String permission : permissions) {
            attachment.setPermission(permission, false);
        }

        attachments.put(player.getUniqueId(), attachment);
    }

    public void remove(Player player) {
        PermissionAttachment attachment = attachments.remove(player.getUniqueId());

        if (attachment != null) {
            player.removeAttachment(attachment);
        }
    }

    public void refresh(Player player) {
        File file = new File(plugin.getDataFolder(), "players.yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(file);

        String value = config.getString(
                "recording." + player.getUniqueId()
        );

        update(player, value == null ? "off" : value);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        refresh(event.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        remove(event.getPlayer());
    }

    public void refreshAll() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            refresh(player);
        }
    }
}
