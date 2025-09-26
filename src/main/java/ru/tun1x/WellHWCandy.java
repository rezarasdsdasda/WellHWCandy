package ru.tun1x;

import org.bukkit.plugin.java.JavaPlugin;
import ru.tun1x.cmd.MainCommand;
import ru.tun1x.cmd.candy.CandyCommand;
import ru.tun1x.module.CandyManager;
import ru.tun1x.module.event.EventManager;
import ru.tun1x.storage.Config;

public class WellHWCandy extends JavaPlugin {

    private static WellHWCandy instance;
    private Config configManager;
    private CandyManager candyManager;
    private EventManager eventManager;

    @Override
    public void onEnable() {
        instance = this;

        this.configManager = new Config();
        configManager.setupConfig();
        this.candyManager = new CandyManager();
        this.eventManager = new EventManager();
        registerCommands();
        eventManager.registerEvents();

    }

    private void registerCommands() {
        getCommand("wellhwcandy").setExecutor(new MainCommand());
        getCommand("wellhwcandy").setTabCompleter(new MainCommand());

        getCommand("candy").setExecutor(new CandyCommand());
        getCommand("candy").setTabCompleter(new CandyCommand());
    }

    @Override
    public void onDisable() {
    }

    public static WellHWCandy getInstance() {
        return instance;
    }

    public Config getConfigManager() {
        return configManager;
    }

    public CandyManager getCandyManager() {
        return candyManager;
    }
}