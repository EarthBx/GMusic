package dev.geco.gmusic.cmd;

import dev.geco.gmusic.GMusicMain;
import dev.geco.gmusic.object.GSong;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class GAMusicCommand implements CommandExecutor {

    private final GMusicMain gMusicMain;

    public GAMusicCommand(GMusicMain gMusicMain) {
        this.gMusicMain = gMusicMain;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        if(!(sender instanceof Player player)) {
            gMusicMain.getMessageService().sendMessage(sender, "Messages.command-sender-error");
            return true;
        }

        if(!gMusicMain.getPermissionService().hasPermission(sender, "AMusic")) {
            gMusicMain.getMessageService().sendMessage(sender, "Messages.command-permission-error");
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "jukebox" -> {
                if (args.length == 1) {
                    player.getInventory().addItem(gMusicMain.getJukeBoxService().createJukeBoxItem());
                    gMusicMain.getMessageService().sendMessage(sender, "Messages.command-gamusic-jukebox");
                    return true;
                }
            }
            case "playsilent" -> {
                if (args.length == 1) {
                    gMusicMain.getMessageService().sendMessage(sender, "Messages.command-gmausic-playsilent-use-error");
                    return true;
                }
                GSong song = gMusicMain.getSongService().getSongById(args[1]);
                if (song == null) {
                    gMusicMain.getMessageService().sendMessage(sender, "Messages.command-gmusic-song-error", "%Song%", args[1]);
                    return true;
                }
                gMusicMain.getPlayService().playSong(player, song);
            }
        }

        return true;
    }

}