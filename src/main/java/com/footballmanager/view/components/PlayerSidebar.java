package com.footballmanager.view.components;

/** Shared Player navigation matching the other role panels. */
public final class PlayerSidebar {
    private PlayerSidebar() { }

    public static Sidebar create(
            String active,
            Runnable dashboard,
            Runnable performance,
            Runnable attendance,
            Runnable tournaments,
            Runnable notifications,
            Runnable profile,
            Runnable logout) {
        Sidebar sidebar = new Sidebar("Player", "Player Panel");
        add(sidebar, "▦", "Dashboard", active, dashboard);
        add(sidebar, "▤", "My Performance", active, performance);
        add(sidebar, "☰", "Attendance", active, attendance);
        add(sidebar, "🏆", "Tournaments", active, tournaments);
        add(sidebar, "♢", "Notifications", active, notifications);
        add(sidebar, "◉", "Profile", active, profile);
        sidebar.addFooterItem("↩", "Logout", logout);
        return sidebar;
    }

    private static void add(Sidebar sidebar, String icon, String label, String active, Runnable action) {
        sidebar.addItem(icon, label, label.equals(active), action);
    }
}