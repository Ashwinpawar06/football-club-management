package com.footballmanager.view.components;

import com.footballmanager.util.ClubAdminRoutes;

/** Exact eight-item, persistent Club Admin menu. */
public final class ClubAdminSidebar {
    private ClubAdminSidebar() { }

    public static Sidebar create(String active) {
        Sidebar sidebar = new Sidebar("Club Admin", "Club Panel");
        add(sidebar, "▦", ClubAdminRoutes.DASHBOARD, active);
        add(sidebar, "♙", ClubAdminRoutes.PLAYERS, active);
        add(sidebar, "⚽", ClubAdminRoutes.TEAMS, active);
        add(sidebar, "⚑", ClubAdminRoutes.COACHES, active);
        add(sidebar, "$", ClubAdminRoutes.FEES, active);
        add(sidebar, "🏆", ClubAdminRoutes.TOURNAMENTS, active);
        add(sidebar, "⚙", ClubAdminRoutes.OPERATIONS, active);
        add(sidebar, "🔔", ClubAdminRoutes.NOTIFICATIONS, active);
        sidebar.addFooterItem("↩", ClubAdminRoutes.LOGOUT, () -> ClubAdminRoutes.open(ClubAdminRoutes.LOGOUT));
        return sidebar;
    }

    private static void add(Sidebar sidebar, String icon, String route, String active) {
        sidebar.addItem(icon, route, route.equals(active), () -> ClubAdminRoutes.open(route));
    }
}
