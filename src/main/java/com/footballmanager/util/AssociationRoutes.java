package com.footballmanager.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Route registry used by every Association screen to keep one complete menu. */
public final class AssociationRoutes {
    public static final String DASHBOARD = "Dashboard";
    public static final String CLUBS = "Clubs";
    public static final String TOURNAMENTS = "Tournaments";
    public static final String PLAYERS = "Players";
    public static final String MATCHES = "Matches";
    public static final String APPROVALS = "Approvals";
    public static final String REPORTS = "Reports";
    public static final String NOTIFICATIONS = "Notifications";
    public static final String LOGOUT = "Logout";

    private static final Map<String, Runnable> ROUTES = new ConcurrentHashMap<>();

    private AssociationRoutes() { }

    public static void register(String key, Runnable action) {
        ROUTES.put(key, action);
    }

    public static void open(String key) {
        Runnable action = ROUTES.get(key);
        if (action == null) {
            throw new IllegalStateException("Association route is not registered: " + key);
        }
        action.run();
    }
}
