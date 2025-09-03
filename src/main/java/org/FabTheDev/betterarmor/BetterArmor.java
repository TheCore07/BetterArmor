package org.FabTheDev.betterarmor;

import org.bukkit.plugin.java.JavaPlugin;

public final class BetterArmor extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("[ArmoredElytra] Plugin has been enabled!");
        getServer().getPluginManager().registerEvents(new AnvilListener(), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("[ArmoredElytra] Plugin has been disabled!");
    }
}
