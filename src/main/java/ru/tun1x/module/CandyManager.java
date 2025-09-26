package ru.tun1x.module;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import ru.tun1x.WellHWCandy;
import ru.tun1x.storage.Config;

import java.util.List;

public class CandyManager {

    private final Config configManager;

    public CandyManager() {
        this.configManager = WellHWCandy.getInstance().getConfigManager();
    }

    public boolean isCandyItem(ItemStack item) {
        if (item == null || item.getType() == Material.AIR) return false;

        ItemStack candyItem = configManager.getCandyItem();
        if (candyItem == null) return false;

        if (item.getType() != candyItem.getType()) return false;

        ItemMeta itemMeta = item.getItemMeta();
        ItemMeta candyMeta = candyItem.getItemMeta();

        if (itemMeta == null || candyMeta == null) return false;

        String itemName = itemMeta.getDisplayName();
        String candyName = candyMeta.getDisplayName();

        if (itemName == null || candyName == null) return false;
        if (!itemName.equals(candyName)) return false;

        List<String> itemLore = itemMeta.getLore();
        List<String> candyLore = candyMeta.getLore();

        if (itemLore == null || candyLore == null) return false;
        if (itemLore.size() != candyLore.size()) return false;

        for (int i = 0; i < itemLore.size(); i++) {
            if (!itemLore.get(i).equals(candyLore.get(i))) {
                return false;
            }
        }

        return true;
    }

    public boolean hasCandyInHand(Player player) {
        ItemStack itemInHand = player.getInventory().getItemInMainHand();
        return isCandyItem(itemInHand);
    }

    public int getCandyAmountInHand(Player player) {
        ItemStack itemInHand = player.getInventory().getItemInMainHand();
        if (isCandyItem(itemInHand)) {
            return itemInHand.getAmount();
        }
        return 0;
    }

    public void removeCandyFromHand(Player player, int amount) {
        ItemStack itemInHand = player.getInventory().getItemInMainHand();
        if (isCandyItem(itemInHand)) {
            int currentAmount = itemInHand.getAmount();
            if (currentAmount <= amount) {
                player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
            } else {
                itemInHand.setAmount(currentAmount - amount);
            }
        }
    }
}