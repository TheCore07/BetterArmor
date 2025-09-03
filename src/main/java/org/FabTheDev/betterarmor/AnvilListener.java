package org.FabTheDev.betterarmor;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.InventoryView;

import java.util.Map;
import java.util.UUID;

public class AnvilListener implements Listener {

    @EventHandler
    public void onPrepareAnvil(PrepareAnvilEvent event) {
        InventoryView view = event.getView();

        ItemStack first = view.getItem(0); // linker Slot
        ItemStack second = view.getItem(1); // rechter Slot

        if (first == null || second == null) {
            event.setResult(null);
            return;
        }

        // Nur Diamond oder Netherite Chestplate + Elytra
        if ((first.getType() == Material.DIAMOND_CHESTPLATE || first.getType() == Material.NETHERITE_CHESTPLATE)
                && second.getType() == Material.ELYTRA) {

            ItemStack result = CustomItems.createArmoredElytra(first.getType());

            // Enchantments übernehmen
            for (Map.Entry<Enchantment, Integer> e : first.getEnchantments().entrySet()) {
                result.addUnsafeEnchantment(e.getKey(), e.getValue());
            }

            // Armor Attribute übertragen
            ItemMeta meta = result.getItemMeta();
            if (meta != null) {
                addAttribute(meta, "generic.armor", getArmorValue(first.getType()));
                addAttribute(meta, "generic.armor_toughness", getArmorToughness(first.getType()));
                addAttribute(meta, "generic.knockback_resistance", getKnockbackResistance(first.getType()));
                result.setItemMeta(meta);
            }

            // Ergebnis im Anvil-Slot setzen
            event.setResult(result);
        } else {
            event.setResult(null); // andere Kombinationen verhindern
        }
    }

    @EventHandler
    public void onAnvilClick(InventoryClickEvent event) {
        if (event.getInventory() instanceof AnvilInventory inv) {
            if (event.getRawSlot() == 2) { // Ergebnis-Slot
                ItemStack result = inv.getItem(2);
                if (result != null && result.getType() == Material.ELYTRA
                        && result.getItemMeta() != null
                        && result.getItemMeta().hasCustomModelData()) {
                    // Spieler kann Item herausnehmen
                    event.setCurrentItem(result);
                }
            }
        }
    }

    private void addAttribute(ItemMeta meta, String attributeKey, double value) {
        if (value <= 0) return;
        Attribute attr = Registry.ATTRIBUTE.get(NamespacedKey.minecraft(attributeKey));
        if (attr == null) return;

        AttributeModifier mod = new AttributeModifier(
                UUID.randomUUID(),
                attributeKey + "_bonus",
                value,
                AttributeModifier.Operation.ADD_NUMBER,
                EquipmentSlot.CHEST
        );
        meta.addAttributeModifier(attr, mod);
    }

    private double getArmorValue(Material chestplate) {
        return switch (chestplate) {
            case DIAMOND_CHESTPLATE, NETHERITE_CHESTPLATE -> 8;
            default -> 0;
        };
    }

    private double getArmorToughness(Material chestplate) {
        return switch (chestplate) {
            case DIAMOND_CHESTPLATE -> 2;
            case NETHERITE_CHESTPLATE -> 3;
            default -> 0;
        };
    }

    private double getKnockbackResistance(Material chestplate) {
        return chestplate == Material.NETHERITE_CHESTPLATE ? 1 : 0;
    }
}
