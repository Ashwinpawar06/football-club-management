package com.footballmanager.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.Test;

class TournamentStatusTest {

    @Test
    void matchesStatusCaseInsensitively() {
        Tournament upcoming = new Tournament("League Cup", "2026-09-10", "2026-09-25", "Pune", "8 Teams", "UPCOMING");
        Tournament completed = new Tournament("Championship", "2026-07-01", "2026-07-10", "Mumbai", "8 Teams", "Completed");

        assertTrue(Tournament.matchesStatus(upcoming, "upcoming"));
        assertTrue(Tournament.matchesStatus(completed, "completed"));
        assertFalse(Tournament.matchesStatus(completed, "upcoming"));
    }

    @Test
    void infersStatusFromDatesWhenStatusTextIsNonStandard() {
        Tournament activeTournament = new Tournament("War Cup", "2026-09-10", "2026-09-25", "Pune", "8 Teams", "active");
        Tournament oldTournament = new Tournament("Last Cup", "2025-07-01", "2025-07-12", "Pune", "8 Teams", "war is begin");

        assertTrue(Tournament.matchesStatus(activeTournament, "upcoming"));
        assertTrue(Tournament.matchesStatus(oldTournament, "completed"));
        assertFalse(Tournament.matchesStatus(oldTournament, "upcoming"));
    }

    @Test
    void parsesTournamentDatesInDatabaseFormat() {
        Tournament completed = new Tournament("Footwar", "20/08/2024", "20/08/2024", "Pune", "Male", "active");
        DateTimeFormatter databaseFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Tournament upcoming = new Tournament("Youth Cup",
                LocalDate.now().plusDays(1).format(databaseFormat),
                LocalDate.now().plusDays(30).format(databaseFormat),
                "Pune", "U-19 Male", "war is begin");

        assertTrue(Tournament.matchesStatus(completed, "completed"));
        assertTrue(Tournament.matchesStatus(upcoming, "upcoming"));
    }

    @Test
    void infersStatusFromStoredDateStringsEvenWhenParsedDateFieldsAreMissing() throws Exception {
        Tournament upcoming = new Tournament();
        upcoming.setStatus("ACTIVE");
        upcoming.setStart("2026-09-10");
        upcoming.setEnd("2026-09-25");

        Field startDateField = Tournament.class.getDeclaredField("startDate");
        startDateField.setAccessible(true);
        startDateField.set(upcoming, null);

        Field endDateField = Tournament.class.getDeclaredField("endDate");
        endDateField.setAccessible(true);
        endDateField.set(upcoming, null);

        assertTrue(Tournament.matchesStatus(upcoming, "upcoming"));
        assertFalse(Tournament.matchesStatus(upcoming, "ongoing"));
    }
}
