package org.hansane.blockNameDisplayPlugin.config;

import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PlayerConfigData {
    private String name;

    private NamedTextColor color;

    private boolean enabled;

    private final Logger logger;

    private final File file;

    private final YamlConfiguration config;

    public PlayerConfigData(JavaPlugin plugin, UUID uuid) {
        this.logger = plugin.getLogger();
        this.file = new File(plugin.getDataFolder() + "/playerdata", uuid + ".yml");

        if(!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException exception) {
                logger.log(Level.WARNING, "Wasn't able to create config File at path: " + file.getPath(), exception);
            }
        }

        this.config = YamlConfiguration.loadConfiguration(file);
        load();
    }

    public void load() {
        this.name = config.getString("name", "Unknown");
        this.color = NamedTextColor.namedColor(config.getInt("color", NamedTextColor.DARK_GREEN.value()));
        this.enabled = config.getBoolean("enabled", true);
    }

    public void save() {
        config.set("name", name);
        config.set("color", color.value());
        config.set("enabled", enabled);

        try {
            config.save(file);
        } catch (IOException exception) {
            logger.log(Level.WARNING, "Wasn't able to save config file with path: " + file.getPath(), exception);
        }
    }

    public NamedTextColor getColor() {
        return color;
    }

    public boolean getEnabled() {
        return enabled;
    }

    public void setColor(NamedTextColor color) {
        this.color = color;
        save();
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        save();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        save();
    }
}
