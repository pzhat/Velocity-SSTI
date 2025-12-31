package com.example.velocity_ssti.filter;

public class SSTIFilter {

    public static String apply(String input, int level) {
        if (input == null) return "";

        return switch (level) {
            case 1 -> level1(input);
            case 2 -> level2(input);
            case 3 -> level3(input);
            default -> input; // level 0 = no filter
        };
    }

    // Level 1: remove $
    private static String level1(String s) {
        return s.replace("$", "");
    }

    // Level 2: remove #set
    private static String level2(String s) {
        return s
                .replace("#set", "");
    }

    // Level 3: remove dangerous keywords
    private static String level3(String s) {
        return s.replaceAll("(?i)runtime|exec|class|forname|getclass", "");
    }
}





