package ru.tun1x.module.event.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import ru.tun1x.WellHWCandy;
import ru.tun1x.module.CandyManager;

public class CandyListener implements Listener {

    private final CandyManager candyManager;

    public CandyListener() {
        this.candyManager = WellHWCandy.getInstance().getCandyManager();
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();

        if (candyManager.isCandyItem(item)) {
            event.setCancelled(true);
        }
    }
}