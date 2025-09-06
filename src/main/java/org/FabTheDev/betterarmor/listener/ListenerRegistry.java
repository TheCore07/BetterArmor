package org.FabTheDev.betterarmor.listener;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;

public class ListenerRegistry {
    public static void registerAll(JavaPlugin plugin) {
        Arrays.asList(new AnvilListener(), new FlightListener())
                .forEach(l -> Bukkit.getPluginManager().registerEvents(l, plugin));
    }
}
