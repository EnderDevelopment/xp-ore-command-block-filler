package com.enderdevelopment.plugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        FillMineCommand command = new FillMineCommand(this);
        if (getCommand("fillmine") != null) {
            getCommand("fillmine").setExecutor(command);
        }
        getLogger().info("OreFiller enabled. Use /fillmine <radius> to fill a mining area.");
    }

    @Override
    public void onDisable() {
        getLogger().info("OreFiller disabled.");
    }
}
