package com.footballmanager.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Stable route registry for the eight Club Admin modules. */
public final class ClubAdminRoutes {
    public static final String DASHBOARD = "Dashboard";
    public static final String PLAYERS = "Players";
    public static final String TEAMS = "Teams";
    public static final String COACHES = "Coaches";
    public static final String FEES = "Membership & Fees";
    public static final String TOURNAMENTS = "Tournaments";
    public static final String OPERATIONS = "Club Operations";
    public static final String NOTIFICATIONS = "Notifications";
    public static final String PROFILE = "Club Profile";
    public static final String LOGOUT = "Logout";

    private static final Map<String, Runnable> ROUTES = new ConcurrentHashMap<>();
    private ClubAdminRoutes() { }
    public static void register(String route, Runnable action) { ROUTES.put(route, action); }
    public static void open(String route) {
        Runnable action = ROUTES.get(route);
        if (action == null) throw new IllegalStateException("Club Admin route is not registered: " + route);
        action.run();
    }
}
