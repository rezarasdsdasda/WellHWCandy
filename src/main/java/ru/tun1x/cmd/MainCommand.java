package ru.tun1x.cmd;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import ru.tun1x.WellHWCandy;
import ru.tun1x.storage.Config;
import ru.tun1x.utility.HexUtil;

import java.util.ArrayList;
import java.util.List;

public class MainCommand implements CommandExecutor, TabCompleter {

    private final Config configManager;

    public MainCommand() {
        this.configManager = WellHWCandy.getInstance().getConfigManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sendHelpMessage(sender);
            return true;
        }

        if (args[0].equalsIgnoreCase("give")) {
            if (!sender.hasPermission("wellhwcandy.use")) {
                return true;
            }
            handleGiveCommand(sender, args);
            return true;
        }

        if (args[0].equalsIgnoreCase("swap")) {
            return true;
        }

        sendHelpMessage(sender);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            if (sender.hasPermission("wellhwcandy.use")) {
                completions.add("give");
            }
        } else if (args.length == 2 && args[0].equalsIgnoreCase("give")) {
            if (sender.hasPermission("wellhwcandy.use")) {
                String partialName = args[1].toLowerCase();
                for (Player player : Bukkit.getOnlinePlayers()) {
                    if (player.getName().toLowerCase().startsWith(partialName)) {
                        completions.add(player.getName());
                    }
                }
            }
        } else if (args.length == 3 && args[0].equalsIgnoreCase("give")) {
            if (sender.hasPermission("wellhwcandy.use")) {
                completions.add("1");
                completions.add("10");
                completions.add("64");
                completions.add("100");
            }
        }

        if (args.length == 1 && !args[0].isEmpty()) {
            completions.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
        }

        return completions;
    }

    private void sendHelpMessage(CommandSender sender) {
        if (sender.hasPermission("wellhwcandy.use")) {
            sender.sendMessage(HexUtil.colorize("&#FFB900&l▍ &#FFB900/wellhwcandy give [игрок] [количество]"));
        }
    }

    private void handleGiveCommand(CommandSender sender, String[] args) {
        if (!sender.hasPermission("wellhwcandy.use")) {
            sender.sendMessage(HexUtil.colorize("&#FF0000У вас нет прав для использования этой команды"));
            return;
        }

        if (args.length < 3) {
            sender.sendMessage(HexUtil.colorize("&#FF0000Использование: /wellhwcandy give [игрок] [количество]"));
            return;
        }

        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage(HexUtil.colorize("&#FF0000Игрок не найден или не в сети!"));
            return;
        }

        try {
            int amount = Integer.parseInt(args[2]);
            if (amount <= 0) {
                sender.sendMessage(HexUtil.colorize("&#FF0000Количество должно быть положительным числом"));
                return;
            }

            ItemStack candy = configManager.getCandyItem();
            candy.setAmount(amount);

            target.getInventory().addItem(candy).values().forEach(leftover -> {
                target.getWorld().dropItem(target.getLocation(), leftover);
            });

            sender.sendMessage(HexUtil.colorize("&#00FF00Вы успешно выдали " + amount +
                    " мешков конфет игроку " + target.getName()));

        } catch (NumberFormatException e) {
            sender.sendMessage(HexUtil.colorize("&#FF0000Укажите корректное число"));
        }
    }
}