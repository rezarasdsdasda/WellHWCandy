package ru.tun1x.storage;

import org.bukkit.inventory.ItemStack;

public interface IConfig {
    void setupConfig();
    ItemStack getCandyItem();
    String[] getHelpMessage();
    int getSapphiresAmount();
}