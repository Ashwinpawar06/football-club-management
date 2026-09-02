package com.footballmanager.view.components;

import com.footballmanager.util.AssociationRoutes;

/** Exact eight-item Association Admin navigation shared by all screens. */
public final class AssociationSidebar {
    private AssociationSidebar() { }

    public static Sidebar create(String active) {
        Sidebar sidebar = new Sidebar("Sports Association", "Admin Panel");
        add(sidebar, "D", AssociationRoutes.DASHBOARD, active);
        add(sidebar, "C", AssociationRoutes.CLUBS, active);
        add(sidebar, "T", AssociationRoutes.TOURNAMENTS, active);
        add(sidebar, "P", AssociationRoutes.PLAYERS, active);
        add(sidebar, "M", AssociationRoutes.MATCHES, active);
        add(sidebar, "A", AssociationRoutes.APPROVALS, active);
        add(sidebar, "R", AssociationRoutes.REPORTS, active);
        add(sidebar, "N", AssociationRoutes.NOTIFICATIONS, active);
        sidebar.addFooterItem("↩", AssociationRoutes.LOGOUT,
                () -> AssociationRoutes.open(AssociationRoutes.LOGOUT));
        return sidebar;
    }

    private static void add(Sidebar sidebar, String icon, String route, String active) {
        sidebar.addItem(icon, route, route.equals(active), () -> AssociationRoutes.open(route));
    }
}
