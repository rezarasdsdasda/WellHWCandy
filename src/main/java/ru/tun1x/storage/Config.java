package ru.tun1x.storage;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import ru.tun1x.WellHWCandy;
import ru.tun1x.utility.HexUtil;

import java.util.ArrayList;
import java.util.List;

public class Config implements IConfig {

    private final WellHWCandy plugin;
    private FileConfiguration config;

    public Config() {
        this.plugin = WellHWCandy.getInstance();
    }

    @Override
    public void setupConfig() {
        plugin.saveDefaultConfig();
        this.config = plugin.getConfig();
        setupDefaults();
    }

    private void setupDefaults() {
        config.addDefault("candy.material", "PLAYER_HEAD");
        config.addDefault("candy.name", "&#FB0FD4М&#FC0DB1е&#FC0A8Dш&#FD086Aо&#FE0547к &#FF0000к&#FE032Aо&#FD0655н&#FD097Fф&#FC0CAAе&#FB0FD4т");

        List<String> lore = new ArrayList<>();
        lore.add(" &fПредмет, полученный во время");
        lore.add(" &fигры в период Нового года.");
        lore.add(" ");
        lore.add(" &7Особенности:");
        lore.add(" &#fb0fd4- вы можете обменять предмет");
        lore.add(" &#fb0fd4  на сапфиры (/candy swap).");
        config.addDefault("candy.lore", lore);

        config.addDefault("sapphires.amount", 10);

        config.options().copyDefaults(true);
        plugin.saveConfig();
    }

    @Override
    public ItemStack getCandyItem() {
        String materialName = config.getString("candy.material", "PLAYER_HEAD");
        Material material = Material.matchMaterial(materialName);
        if (material == null) material = Material.PLAYER_HEAD;

        ItemStack candy = new ItemStack(material);
        ItemMeta meta = candy.getItemMeta();

        if (meta != null) {
            String name = HexUtil.colorize(config.getString("candy.name", "Мешок конфет"));
            meta.setDisplayName(name);

            List<String> lore = config.getStringList("candy.lore");
            List<String> coloredLore = new ArrayList<>();
            for (String line : lore) {
                coloredLore.add(HexUtil.colorize(line));
            }
            meta.setLore(coloredLore);

            candy.setItemMeta(meta);
        }

        return candy;
    }

    @Override
    public String[] getHelpMessage() {
        return new String[]{
                "&#FFB900&l&n▍",
                "&#FFB900&l&n▍&f &#FFB900Мешки конфет&f - это предметы, полученные",
                "&#FFB900&l&n▍&f во время игры в период Нового года!",
                "&#FFB900&l&n▍&f Мешки можно получить &#FFB900из лута ивентов (/event)&f.",
                "&#FFB900&l&n▍",
                "&#FFB900&l&n▍&f Их можно &#FFB900обменять на сапфиры&f при помощи",
                "&#FFB900&l&n▍&f отправки команды &#FFB900/wellhwcandy swap",
                "&#FFB900&l&n▍&f держав мешки в основной руке.",
                "&#FFB900&l▍"
        };
    }

    @Override
    public int getSapphiresAmount() {
        return config.getInt("sapphires.amount", 10);
    }
}