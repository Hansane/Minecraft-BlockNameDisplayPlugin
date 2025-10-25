package org.hansane.blockNameDisplayPlugin.config;

import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PlayerDataManager {
    private final JavaPlugin plugin;

    private final Logger logger;

    private final Map<UUID, PlayerConfigData> playerConfigData = new HashMap<>();

    public PlayerDataManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();

        logger.log(Level.INFO, "Data Folder: " + plugin.getDataFolder().getPath());
    }

    public void load(Player player) {
        PlayerConfigData data = new PlayerConfigData(plugin, player.getUniqueId());
        data.setName(player.getName());
        playerConfigData.put(player.getUniqueId(), data);

        logger.log(Level.INFO, "Loaded player data for " + player.getName() + " with UUID " + player.getUniqueId());
    }

    public void unload(Player player) {
        PlayerConfigData data = get(player);
        data.save();
        playerConfigData.remove(player.getUniqueId());

        logger.log(Level.INFO, "Unloaded player data for " + player.getName() + " with UUID " + player.getUniqueId());
    }

    public void save(Player player) {
        PlayerConfigData data = playerConfigData.get(player.getUniqueId());
        if(data != null) {
            data.save();
        }
    }

    public void saveAll() {
        playerConfigData.values().forEach(PlayerConfigData::save);

        logger.log(Level.INFO, "Saved all player data");
    }

    public PlayerConfigData get(Player player) {
        logger.log(Level.INFO, "Playerdata: ", playerConfigData);
        return playerConfigData.get(player.getUniqueId());
    }
}
