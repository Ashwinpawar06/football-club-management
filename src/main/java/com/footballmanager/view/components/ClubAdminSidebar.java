package com.footballmanager.view.components;

import com.footballmanager.util.ClubAdminRoutes;

/** Exact eight-item, persistent Club Admin menu. */
public final class ClubAdminSidebar {
    private ClubAdminSidebar() { }

    public static Sidebar create(String active) {
        Sidebar sidebar = new Sidebar("Club Admin", "Club Panel");
        add(sidebar, "D", ClubAdminRoutes.DASHBOARD, active);
        add(sidebar, "P", ClubAdminRoutes.PLAYERS, active);
        add(sidebar, "T", ClubAdminRoutes.TEAMS, active);
        add(sidebar, "C", ClubAdminRoutes.COACHES, active);
        add(sidebar, "F", ClubAdminRoutes.FEES, active);
        add(sidebar, "T", ClubAdminRoutes.TOURNAMENTS, active);
        add(sidebar, "O", ClubAdminRoutes.OPERATIONS, active);
        add(sidebar, "N", ClubAdminRoutes.NOTIFICATIONS, active);
        sidebar.addFooterItem("X", ClubAdminRoutes.LOGOUT, () -> ClubAdminRoutes.open(ClubAdminRoutes.LOGOUT));
        return sidebar;
    }

    private static void add(Sidebar sidebar, String icon, String route, String active) {
        sidebar.addItem(icon, route, route.equals(active), () -> ClubAdminRoutes.open(route));
    }
}
