package org.hansane.blockNameDisplayPlugin;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.hansane.blockNameDisplayPlugin.config.PlayerDataManager;

public final class BlockNameDisplayPlugin extends JavaPlugin implements Listener {

    private PlayerDataManager playerDataManager;

    @Override
    public void onEnable() {
        playerDataManager = new PlayerDataManager(this);
        getServer().getPluginManager().registerEvents(this, this);
        getServer().getPluginManager().registerEvents(new PlayerLookAtBlockListener(playerDataManager), this);
        registerCommand("block-name-display", new BlockNameDisplayCommand(playerDataManager));
    }

    @Override
    public void onDisable() {
        playerDataManager.saveAll();
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        playerDataManager.load(event.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        playerDataManager.unload(event.getPlayer());
    }
}
