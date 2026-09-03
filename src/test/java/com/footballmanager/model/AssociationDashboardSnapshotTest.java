package com.footballmanager.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

class AssociationDashboardSnapshotTest {

    @Test
    void chartDataKeepsFirestoreDisplayOrder() {
        Map<String, Integer> months = new LinkedHashMap<>();
        months.put("Apr", 2);
        months.put("May", 4);
        months.put("Jun", 3);

        AssociationDashboardSnapshot snapshot = new AssociationDashboardSnapshot(
                0, 0, 0, 0, 0, 0, 0, BigDecimal.ZERO, List.of(),
                Map.of(), Map.of(), months, months, Map.of());

        assertEquals(List.of("Apr", "May", "Jun"), snapshot.monthlyRegistrations().keySet().stream().toList());
        assertEquals(List.of("Apr", "May", "Jun"), snapshot.clubGrowth().keySet().stream().toList());
    }
}
