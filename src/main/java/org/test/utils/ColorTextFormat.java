package org.test.utils;

public class ColorTextFormat {
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_GREEN = "\u001B[32m";

    public static String redColor(String text) {
        return ANSI_RED + text + ANSI_RESET;
    }
    public static String greenColor(String text) {
        return ANSI_GREEN + text + ANSI_RESET;
    }
}
