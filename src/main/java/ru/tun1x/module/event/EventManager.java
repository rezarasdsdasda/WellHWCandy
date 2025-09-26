package ru.tun1x.module.event;

import org.bukkit.plugin.PluginManager;
import ru.tun1x.WellHWCandy;
import ru.tun1x.module.event.listeners.CandyListener;

public class EventManager {

    private final WellHWCandy plugin;
    private final CandyListener candyListener;

    public EventManager() {
        this.plugin = WellHWCandy.getInstance();
        this.candyListener = new CandyListener();
    }

    public void registerEvents() {
        PluginManager pm = plugin.getServer().getPluginManager();
        pm.registerEvents(candyListener, plugin);
    }
}