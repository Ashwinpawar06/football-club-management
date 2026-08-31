package com.footballmanager.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttendanceControllerTest {

    @Test
    void normalizeStatus_should_standardize_known_values() {
        AttendanceController controller = new AttendanceController();

        assertEquals("Present", controller.normalizeStatus("present"));
        assertEquals("Present", controller.normalizeStatus("PRESENT"));
        assertEquals("Absent", controller.normalizeStatus("absent"));
        assertEquals("Late", controller.normalizeStatus("late"));
        assertEquals("Unknown", controller.normalizeStatus("unknown"));
    }
}
