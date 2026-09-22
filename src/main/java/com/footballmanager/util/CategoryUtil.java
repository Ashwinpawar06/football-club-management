package com.footballmanager.util;

import java.util.Locale;

/** Normalizes team/tournament categories before applying visibility rules. */
public final class CategoryUtil {
    private CategoryUtil() {}

    public static boolean matches(String first, String second) {
        String left = normalize(first);
        String right = normalize(second);
        return !left.isBlank() && left.equals(right);
    }

    public static String normalize(String value) {
        if (value == null || value.isBlank()) return "";
        String text = value.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
        String age = "";
        if (text.contains("u12") || text.contains("under12")) age = "u12";
        else if (text.contains("u14") || text.contains("under14")) age = "u14";
        else if (text.contains("u16") || text.contains("under16")) age = "u16";
        else if (text.contains("u17") || text.contains("under17")) age = "u17";
        else if (text.contains("u19") || text.contains("under19")) age = "u19";
        else if (text.contains("senior")) age = "senior";
        else if (text.contains("open")) age = "open";
        else if (text.contains("corporate")) age = "corporate";

        String gender = "";
        if (text.contains("women") || text.contains("female") || text.contains("girls")) gender = "women";
        else if (text.contains("men") || text.contains("male") || text.contains("boys")) gender = "men";

        if (age.isBlank() && "women".equals(gender)) age = "senior";
        if (!age.isBlank() && gender.isBlank() && !"open".equals(age) && !"corporate".equals(age)) gender = "men";
        if (!age.isBlank()) return age + gender;
        return text;
    }
}
