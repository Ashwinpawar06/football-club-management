package com.footballmanager.config;

/**
 * Application Constants and UI Theme Configuration
 */
public class AppConfig {

    public static final String APP_NAME = "Cricket Club & Player Management System";
    public static final String APP_VERSION = "2.0.0-PRO";
    public static final String ORGANIZATION = "Maharashtra State Cricket Association";

    // Window defaults
    public static final double DEFAULT_WINDOW_WIDTH = 1280;
    public static final double DEFAULT_WINDOW_HEIGHT = 800;
    public static final double MIN_WINDOW_WIDTH = 1024;
    public static final double MIN_WINDOW_HEIGHT = 700;

    // Theme Settings
    public static final String THEME_DARK = "DARK";
    public static final String THEME_LIGHT = "LIGHT";
    private static String currentTheme = THEME_DARK;

    // Google Maps API Demo Key / Config
    private static String googleMapsApiKey = System.getenv().getOrDefault("GOOGLE_MAPS_API_KEY", "DEMO_KEY");

    public static String getCurrentTheme() {
        return currentTheme;
    }

    public static void setCurrentTheme(String theme) {
        currentTheme = theme;
    }

    public static boolean isDarkMode() {
        return THEME_DARK.equalsIgnoreCase(currentTheme);
    }

    public static String getGoogleMapsApiKey() {
        return googleMapsApiKey;
    }

    public static void setGoogleMapsApiKey(String apiKey) {
        googleMapsApiKey = apiKey;
    }
}
