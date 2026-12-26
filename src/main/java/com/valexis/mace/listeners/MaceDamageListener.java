package com.valexis.mace.listeners;

import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class MaceDamageListener implements Listener {

    private final boolean enabled;
    private final double maxDamage;

    public MaceDamageListener(boolean enabled, double maxDamage) {
        this.enabled = enabled;
        this.maxDamage = maxDamage;
    }

    @EventHandler
    public void onMaceDamage(EntityDamageByEntityEvent event) {
        if (!enabled) return;

        Entity damager = event.getDamager();
        ItemStack weapon = getWeapon(damager);

        if (weapon != null && weapon.getType() == Material.MACE && event.getDamage() > maxDamage) {
            event.setDamage(maxDamage);
        }
    }

    private ItemStack getWeapon(Entity damager) {
        if (damager instanceof Player player) {
            return player.getInventory().getItemInMainHand();
        } else if (damager instanceof LivingEntity living && living.getEquipment() != null) {
            return living.getEquipment().getItemInMainHand();
        }
        return null;
    }
}
