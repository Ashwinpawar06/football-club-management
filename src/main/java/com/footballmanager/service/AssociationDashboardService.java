package com.footballmanager.service;

import java.util.concurrent.CompletableFuture;

import com.footballmanager.dao.AssociationDashboardDAO;
import com.footballmanager.model.AssociationDashboardSnapshot;

/** Loads dashboard data away from the JavaFX Application Thread. */
public class AssociationDashboardService {

    private final AssociationDashboardDAO dashboardDAO;

    public AssociationDashboardService() {
        this(new AssociationDashboardDAO());
    }

    AssociationDashboardService(AssociationDashboardDAO dashboardDAO) {
        this.dashboardDAO = dashboardDAO;
    }

    public CompletableFuture<AssociationDashboardSnapshot> loadDashboard() {
        return CompletableFuture.supplyAsync(dashboardDAO::loadSnapshot);
    }
}
