package com.footballmanager.view.components;

/** Shared Coach navigation matching the Association and Club Admin shell. */
public final class CoachSidebar {
    private CoachSidebar() { }

    public static Sidebar create(
            String active,
            Runnable dashboard,
            Runnable attendance,
            Runnable tournament,
            Runnable performance,
            Runnable notifications,
            Runnable profile,
            Runnable logout) {
        Sidebar sidebar = new Sidebar("Coach", "Coach Panel");
        add(sidebar, "▦", "Dashboard", active, dashboard);
        add(sidebar, "✓", "Attendance", active, attendance);
        add(sidebar, "🏆", "Tournament", active, tournament);
        add(sidebar, "📈", "Performance", active, performance);
        add(sidebar, "♢", "Notifications", active, notifications);
        add(sidebar, "♙", "Profile", active, profile);
        sidebar.addFooterItem("↩", "Logout", logout);
        return sidebar;
    }

    private static void add(Sidebar sidebar, String icon, String label, String active, Runnable action) {
        sidebar.addItem(icon, label, label.equals(active), action);
    }
}