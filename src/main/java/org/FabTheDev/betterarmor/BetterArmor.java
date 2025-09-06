package org.FabTheDev.betterarmor;

import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.FabTheDev.betterarmor.listener.ListenerRegistry;
import org.FabTheDev.betterarmor.manager.ArmorManager;

public class BetterArmor extends JavaPlugin{

    private static BetterArmor instance;
    private ArmorManager armorManager;

    @Override
    public void onEnable() {
        instance = this;
        armorManager = new ArmorManager(this);
        ListenerRegistry.registerAll(this);
        getLogger().info("[Better Armor] activatet");
    }

    public static BetterArmor getInstance() {
        return instance;
    }

    public ArmorManager getArmorManager() {
        return armorManager;
    }
}
