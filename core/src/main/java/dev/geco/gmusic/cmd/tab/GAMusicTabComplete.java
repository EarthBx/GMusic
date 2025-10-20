package dev.geco.gmusic.cmd.tab;

import dev.geco.gmusic.GMusicMain;
import dev.geco.gmusic.object.GSong;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class GAMusicTabComplete implements TabCompleter {

    private final GMusicMain gMusicMain;

    public GAMusicTabComplete(GMusicMain gMusicMain) {
        this.gMusicMain = gMusicMain;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        List<String> complete = new ArrayList<>(), completeStarted = new ArrayList<>();
        if(!(sender instanceof Player)) return complete;

        if(args.length == 1) {
            if(gMusicMain.getPermissionService().hasPermission(sender, "AMusic")) {
                complete.add("jukebox");
                complete.add("playsilent");
            }
            if(!args[args.length - 1].isEmpty()) {
                for(String entry : complete) if(entry.toLowerCase().startsWith(args[args.length - 1].toLowerCase())) completeStarted.add(entry);
                complete.clear();
            }
        } else if(args.length == 2) {
            if (gMusicMain.getPermissionService().hasPermission(sender, "AMusic")) {
                if (args[0].equalsIgnoreCase("playsilent")) {
                    for (GSong song : gMusicMain.getSongService().getSongs()) complete.add(song.getId());
                }
            }
        }
        return complete.isEmpty() ? completeStarted : complete;
    }

}