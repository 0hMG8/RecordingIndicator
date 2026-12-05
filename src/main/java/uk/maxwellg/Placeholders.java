package uk.maxwellg;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.jetbrains.annotations.NotNull;

public class Placeholders extends PlaceholderExpansion {

    private Main plugin;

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

    public String onPlaceholderRequest(Player player, @NotNull String identifier) {
        if (player == null) {
            return "";
        } else {
            if (identifier.equalsIgnoreCase("indicator")) {
                String recording = Main.getInstance().getConfig().getString("recording." + player.getUniqueId());

                if (recording == null || recording.equalsIgnoreCase("off")) {
                    return "";
                } else if (recording.equalsIgnoreCase("live")){
                    return "§5§l♦ §fʟɪᴠᴇ§r ";
                } else if (recording.equalsIgnoreCase("recording")) {
                    return "§4§l♦ §fʀᴇᴄ§r ";
                }
            }
        }
        return "";
    }

}