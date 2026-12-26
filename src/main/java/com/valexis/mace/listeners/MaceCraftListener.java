package com.valexis.mace.listeners;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.PrepareItemCraftEvent;

public class MaceCraftListener implements Listener {

    private final boolean blockCrafter;

    public MaceCraftListener(boolean blockCrafter) {
        this.blockCrafter = blockCrafter;
    }

    @EventHandler
    public void onPrepareMaceCraft(PrepareItemCraftEvent event) {
        if (!blockCrafter) return;
        if (event.getInventory().getType() != InventoryType.CRAFTER) return;

        var result = event.getInventory().getResult();
        if (result != null && result.getType() == Material.MACE) {
            event.getInventory().setResult(null);
        }
    }
}
