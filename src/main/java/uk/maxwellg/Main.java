package uk.maxwellg;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import uk.maxwellg.command.*;
import uk.maxwellg.utils.*;
import me.clip.placeholderapi.*;
import me.clip.placeholderapi.PlaceholderHook;

import static me.clip.placeholderapi.PlaceholderAPI.registerPlaceholderHook;

public final class Main extends JavaPlugin {
    private static Main instance;

    @Override
    public void onEnable() {
        instance = this;

        super.onEnable();

        saveDefaultConfig();

        // Commands
        getCommand("live").setExecutor(new LiveCommand(this));
        getCommand("live").setTabCompleter(new TabCompletes());
        getCommand("recording").setExecutor(new RecordingCommand(this));
        getCommand("recording").setTabCompleter(new TabCompletes());

        new Placeholders(this).register();
    }

    @Override
    public void onDisable() {
        saveConfig();
    }

    public static Main getInstance() {
        return instance;
    }
}
