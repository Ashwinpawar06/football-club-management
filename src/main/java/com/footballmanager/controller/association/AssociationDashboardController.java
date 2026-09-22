package com.footballmanager.controller.association;

import java.util.concurrent.CompletableFuture;

import com.footballmanager.model.AssociationDashboardSnapshot;
import com.footballmanager.service.AssociationDashboardService;

/** Interaction boundary between the Association dashboard view and service. */
public class AssociationDashboardController {

    private final AssociationDashboardService dashboardService;

    public AssociationDashboardController() {
        this(new AssociationDashboardService());
    }

    AssociationDashboardController(AssociationDashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    public CompletableFuture<AssociationDashboardSnapshot> loadDashboard() {
        return dashboardService.loadDashboard();
    }
}
