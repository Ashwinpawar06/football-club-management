package com.footballmanager.view;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class TournamentsDateValidationTest {

    @Test
    void allowsAnyFutureStartDateAndValidEndDate() {
        LocalDate start = LocalDate.now().plusDays(5);
        LocalDate end = LocalDate.now().plusDays(10);

        assertEquals("", Tournaments.validateTournamentDates(start, end));
        assertTrue(Tournaments.isValidTournamentDateRange(start, end));
    }
}
