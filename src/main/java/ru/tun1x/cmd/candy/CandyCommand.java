package ru.tun1x.cmd.candy;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import ru.tun1x.WellHWCandy;
import ru.tun1x.module.CandyManager;
import ru.tun1x.storage.Config;
import ru.tun1x.utility.HexUtil;

import java.util.ArrayList;
import java.util.List;

public class CandyCommand implements CommandExecutor, TabCompleter {

    private final CandyManager candyManager;
    private final Config configManager;

    public CandyCommand() {
        this.candyManager = WellHWCandy.getInstance().getCandyManager();
        this.configManager = WellHWCandy.getInstance().getConfigManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sendHelpMessage(sender);
            return true;
        }

        if (args[0].equalsIgnoreCase("swap")) {
            handleSwapCommand(sender);
            return true;
        }

        if (args[0].equalsIgnoreCase("give")) {
            sender.sendMessage(HexUtil.colorize("&#FF0000/wellhwcandy give"));
            return true;
        }

        sendHelpMessage(sender);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            completions.add("swap");
        }

        if (args.length == 1 && !args[0].isEmpty()) {
            completions.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
        }

        return completions;
    }

    private void sendHelpMessage(CommandSender sender) {
        String[] helpMessage = configManager.getHelpMessage();
        for (String line : helpMessage) {
            sender.sendMessage(HexUtil.colorize(line));
        }
    }

    private void handleSwapCommand(CommandSender sender) {
        if (!(sender instanceof Player)) {
            return;
        }

        Player player = (Player) sender;

        if (!candyManager.hasCandyInHand(player)) {
            player.sendMessage(HexUtil.colorize("&#FF0000Вы должны держать мешок конфет в руке"));
            return;
        }

        int candyAmount = candyManager.getCandyAmountInHand(player);
        int sapphiresAmount = configManager.getSapphiresAmount() * candyAmount;

        giveSapphires(player, sapphiresAmount);
        candyManager.removeCandyFromHand(player, candyAmount);

        player.sendMessage(HexUtil.colorize("&#00FF00Вы успешно обменяли " + candyAmount +
                " мешков конфет на " + sapphiresAmount + " сапфиров!"));
    }

    private void giveSapphires(Player player, int amount) {
        try {
            String command = "p give " + player.getName() + " " + amount;
            WellHWCandy.getInstance().getServer().dispatchCommand(
                    WellHWCandy.getInstance().getServer().getConsoleSender(), command);
        } catch (Exception e) {
        }
    }
}