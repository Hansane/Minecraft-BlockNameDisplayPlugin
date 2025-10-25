package org.hansane.blockNameDisplayPlugin;

import net.kyori.adventure.text.Component;
import org.bukkit.Nameable;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.hansane.blockNameDisplayPlugin.config.PlayerConfigData;
import org.hansane.blockNameDisplayPlugin.config.PlayerDataManager;

public class PlayerLookAtBlockListener implements Listener {
    private final PlayerDataManager playerData;

    public PlayerLookAtBlockListener(PlayerDataManager playerData) {
        this.playerData = playerData;
    }


    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        Block targetBlock = player.getTargetBlockExact(5);
        if(targetBlock == null) return;
        PlayerConfigData data = playerData.get(player);
        if(data == null || !data.getEnabled()) return;

        displayEntityName(player, targetBlock, data);
    }

    private void displayEntityName(Player player, Block block, PlayerConfigData data) {
        if(block.getState() instanceof Nameable nameable && nameable.customName() != null) {
            Component actionBarText = nameable.customName().color(data.getColor());

            player.sendActionBar(actionBarText);
        }
    }
}
