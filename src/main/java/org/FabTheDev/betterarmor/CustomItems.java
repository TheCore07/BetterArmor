package org.FabTheDev.betterarmor;

import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class CustomItems {

    public static ItemStack createArmoredElytra(Material chestplateType) {
        ItemStack elytra = new ItemStack(Material.ELYTRA);
        ItemMeta meta = elytra.getItemMeta();

        if (meta != null) {
            meta.setDisplayName("§bArmored Elytra");

            int resourcePackId;
            if (chestplateType == Material.NETHERITE_CHESTPLATE) {
                resourcePackId = 10002;
            } else {
                resourcePackId = 10001;
            }
            meta.setCustomModelData(resourcePackId);

            elytra.setItemMeta(meta);
        }

        return elytra;
    }
}
