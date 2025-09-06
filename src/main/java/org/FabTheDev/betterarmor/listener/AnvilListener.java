package org.FabTheDev.betterarmor.listener;

import org.FabTheDev.betterarmor.BetterArmor;
import org.FabTheDev.betterarmor.manager.ArmorManager;
import org.FabTheDev.betterarmor.util.ItemUtil;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.ItemStack;

public class AnvilListener implements Listener {

    private final ArmorManager armorManager = BetterArmor.getInstance().getArmorManager();

    @EventHandler
    public void onPrepareAnvil(PrepareAnvilEvent event) {
        var inv = event.getInventory();
        ItemStack a = inv.getItem(0), b = inv.getItem(1);
        if (a != null && ItemUtil.isChestplate(a) && b != null && b.getType() == Material.ELYTRA) {
            ItemStack result = a.clone();
            armorManager.markAsElytra(result);
            event.setResult(result);
        }
    }
}
