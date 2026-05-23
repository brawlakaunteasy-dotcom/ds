package org.bukkit;

public enum ChatColor {
    BLACK('0'), DARK_BLUE('1'), DARK_GREEN('2'), DARK_AQUA('3'),
    DARK_RED('4'), DARK_PURPLE('5'), GOLD('6'), GRAY('7'),
    DARK_GRAY('8'), BLUE('9'), GREEN('a'), AQUA('b'),
    RED('c'), LIGHT_PURPLE('d'), YELLOW('e'), WHITE('f'),
    MAGIC('k', true), BOLD('l', true), STRIKETHROUGH('m', true),
    UNDERLINE('n', true), ITALIC('o', true), RESET('r');

    public static final char COLOR_CHAR = '\u00A7';
    private final String toString;

    ChatColor(char code) { this(code, false); }
    ChatColor(char code, boolean isFormat) { this.toString = new String(new char[]{COLOR_CHAR, code}); }

    @Override public String toString() { return toString; }

    public static String stripColor(String input) { return input; }
    public static String translateAlternateColorCodes(char altColorChar, String textToTranslate) { return textToTranslate; }
}
