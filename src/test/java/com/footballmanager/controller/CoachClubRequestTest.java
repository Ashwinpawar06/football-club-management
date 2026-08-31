package com.footballmanager.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.footballmanager.model.Coach;

class CoachClubRequestTest {

    @Test
    void approveCoachJoinRequest_should_assign_coach_to_selected_club() {
        Coach coach = new Coach("Jordan", "jordan@example.com", "123456", "Fitness", "U-19 Male");

        CoachController.approveCoachJoinRequest(coach, "City United");

        assertEquals("City United", coach.getClubName());
        assertEquals("Approved", coach.getRequestStatus());
        assertEquals("Active", coach.getStatus());
        assertTrue(CoachController.isCoachVisibleInClub(coach, "City United"));
        assertFalse(CoachController.isCoachVisibleInClub(coach, "Rivals FC"));
    }

    @Test
    void pending_coach_request_should_not_be_treated_as_approved_assignment() {
        Coach pendingCoach = new Coach("Morgan", "morgan@example.com", "111", "Attack", "U-19 Female");
        pendingCoach.setClubName("City United");
        pendingCoach.setRequestStatus("Pending");
        pendingCoach.setStatus("Pending");

        assertFalse(CoachController.hasApprovedClubAssignment(pendingCoach));

        Coach approvedCoach = new Coach("Morgan", "morgan@example.com", "111", "Attack", "U-19 Female");
        approvedCoach.setClubName("City United");
        approvedCoach.setRequestStatus("Approved");
        approvedCoach.setStatus("Active");

        assertTrue(CoachController.hasApprovedClubAssignment(approvedCoach));
    }
}
