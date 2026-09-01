package com.footballmanager.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PerformanceModelTest {

    @Test
    public void testFormattedRatingRoundsToTwoDecimals() {
        PerformanceModel model = new PerformanceModel("Test Player", "Forward", 2, 1, 4.567, "Present", "Good");

        assertEquals("4.57", model.getFormattedRating());
    }

    @Test
    public void testZeroRatingShowsTwoDecimalPlaces() {
        PerformanceModel model = new PerformanceModel("Test Player", "Forward", 0, 0, 0.0, "Present", "");

        assertEquals("0.00", model.getFormattedRating());
    }
}
