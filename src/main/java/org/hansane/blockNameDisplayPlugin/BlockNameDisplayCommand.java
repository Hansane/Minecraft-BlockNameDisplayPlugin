package org.hansane.blockNameDisplayPlugin;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.hansane.blockNameDisplayPlugin.config.PlayerDataManager;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class BlockNameDisplayCommand  implements BasicCommand{
    private final PlayerDataManager playerData;

    public BlockNameDisplayCommand(PlayerDataManager playerData) {
        this.playerData = playerData;
    }

    @Override
    public void execute(@NotNull CommandSourceStack commandSource, String[] args) {
        if(args.length == 0) return;

        if(commandSource.getSender() instanceof Player player) {
            switch (args[0]) {
                case "enable":
                    playerData.get(player).setEnabled(true);
                    break;
                case "disable":
                    playerData.get(player).setEnabled(false);
                    break;
                case "color":
                    if(args.length != 2) return;
                    playerData.get(player).setColor(NamedTextColor.NAMES.value(args[1]));
                    break;
            }
        }
    }

    @Override
    public @NotNull Collection<String> suggest(@NotNull CommandSourceStack commandSource, String[] args) {
        if(args.length == 0) {
            return Arrays.asList("enable", "disable", "color");
        }
        if(args[0].equals("color")) {
           return NamedTextColor.NAMES.keys();
        }
        return Collections.emptyList();
    }

}
