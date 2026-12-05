package uk.maxwellg.utils;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import uk.maxwellg.Main;
import uk.maxwellg.utils.Indicator;

import java.util.ArrayList;
import java.util.List;

public class TabCompletes implements TabCompleter {
    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();
        if (args.length == 1) {
            String[] tab = Indicator.TabCompletes;
            for (String complete : tab) {
                if (complete.toLowerCase().startsWith(args[0].toLowerCase())) {
                    completions.add(complete);
                }
            }
        }
        return completions;
    }
}
