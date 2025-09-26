package ru.tun1x.utility;

import org.bukkit.ChatColor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HexUtil {

    private static final Pattern HEX_PATTERN = Pattern.compile("&#([A-Fa-f0-9]{6})");

    public static String colorize(String message) {
        if (message == null) return "";

        Matcher matcher = HEX_PATTERN.matcher(message);
        StringBuffer buffer = new StringBuffer();

        while (matcher.find()) {
            String hex = matcher.group(1);
            matcher.appendReplacement(buffer,
                    ChatColor.COLOR_CHAR + "x" +
                            ChatColor.COLOR_CHAR + hex.charAt(0) +
                            ChatColor.COLOR_CHAR + hex.charAt(1) +
                            ChatColor.COLOR_CHAR + hex.charAt(2) +
                            ChatColor.COLOR_CHAR + hex.charAt(3) +
                            ChatColor.COLOR_CHAR + hex.charAt(4) +
                            ChatColor.COLOR_CHAR + hex.charAt(5)
            );
        }

        return ChatColor.translateAlternateColorCodes('&', matcher.appendTail(buffer).toString());
    }
}