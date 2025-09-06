package org.FabTheDev.betterarmor.listener;

import org.FabTheDev.betterarmor.BetterArmor;
import org.FabTheDev.betterarmor.manager.ArmorManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.inventory.ItemStack;

public class FlightListener implements Listener {

    private final ArmorManager armorManager = BetterArmor.getInstance().getArmorManager();

    @EventHandler
    public void onToggleFlight(PlayerToggleFlightEvent event) {
        Player p = event.getPlayer();
        ItemStack chest = p.getInventory().getChestplate();
        if (armorManager.isElytraChestplate(chest) && event.isFlying()) {
            p.setGliding(true);
            event.setCancelled(true);
        }
    }
}
