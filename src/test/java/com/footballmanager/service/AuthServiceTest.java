package com.footballmanager.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

import com.footballmanager.model.Club;

class AuthServiceTest {

    @Test
    void pendingClubCannotLogin() {
        Club club = clubWithStatus("Pending");

        AuthService.AuthResult result = AuthService.validateClubAccess(club);

        assertEquals(false, result.successful());
        assertEquals("Your club request is pending Association approval.", result.message());
    }

    @Test
    void approvedClubCanLogin() {
        assertNull(AuthService.validateClubAccess(clubWithStatus("Approved")));
        assertNull(AuthService.validateClubAccess(clubWithStatus("Active")));
        assertNull(AuthService.validateClubAccess(clubWithStatus("Affiliated")));
    }

    @Test
    void missingOrRejectedClubCannotLogin() {
        assertEquals(
                "Complete the club details form and send it to an association before logging in.",
                AuthService.validateClubAccess(null).message());
        assertEquals(
                "Your club request was rejected. Please contact the Association.",
                AuthService.validateClubAccess(clubWithStatus("Rejected")).message());
    }

    private Club clubWithStatus(String status) {
        Club club = new Club();
        club.setStatus(status);
        club.setAffiliationStatus(status);
        return club;
    }
}
