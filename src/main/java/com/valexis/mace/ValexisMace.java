package com.valexis.mace;

import com.valexis.mace.listeners.MaceCraftListener;
import com.valexis.mace.listeners.MaceDamageListener;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.java.JavaPlugin;

public class ValexisMace extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        removeVanillaMaceRecipe();
        registerCustomRecipe();
        boolean capEnabled = getConfig().getBoolean("max-mace-damage-enabled", false);
        double maxDamage = getConfig().getDouble("max-mace-damage", 34.0);
        Bukkit.getPluginManager().registerEvents(new MaceDamageListener(capEnabled, maxDamage), this);

        boolean blockCrafter = getConfig().getBoolean("block-autocrafter-mace", true);
        Bukkit.getPluginManager().registerEvents(new MaceCraftListener(blockCrafter), this);
        getLogger().info("ValexisMace v" + getPluginMeta().getVersion() + " enabled.");
    }

    private void removeVanillaMaceRecipe() {
        NamespacedKey vanillaKey = NamespacedKey.fromString("minecraft:mace");
        if (vanillaKey != null) {
            Bukkit.removeRecipe(vanillaKey);
        }
    }

    private void registerCustomRecipe() {
        ItemStack mace = new ItemStack(Material.MACE, 1);
        NamespacedKey key = new NamespacedKey(this, "valexis_mace");
        ShapedRecipe recipe = new ShapedRecipe(key, mace);
        recipe.shape(
            "HHH",
            "HHH",
            " B "
        );
        recipe.setIngredient('H', Material.HEAVY_CORE);
        recipe.setIngredient('B', Material.BREEZE_ROD);
        Bukkit.addRecipe(recipe);
    }
}
