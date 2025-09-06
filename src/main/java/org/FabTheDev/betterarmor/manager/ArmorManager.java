package org.FabTheDev.betterarmor.manager;


import org.FabTheDev.betterarmor.BetterArmor;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class ArmorManager {

    private final BetterArmor plugin;
    public final NamespacedKey elytraKey;

    public ArmorManager(BetterArmor plugin) {
        this.plugin = plugin;
        this.elytraKey = new NamespacedKey(plugin, "Elytra");
    }

    public void markAsElytra(ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        meta.getPersistentDataContainer().set(elytraKey, PersistentDataType.INTEGER, 1);
        item.setItemMeta(meta);
    }

    public boolean isElytraChestplate(ItemStack item) {
        if (item == null) return false;
        ItemMeta meta = item.getItemMeta();
        return meta != null && meta.getPersistentDataContainer().has(elytraKey, PersistentDataType.INTEGER);
    }
}
