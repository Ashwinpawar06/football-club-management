package com.footballmanager.controller;

import java.util.List;

import com.footballmanager.dao.ClubRequestDAO;
import com.footballmanager.model.Club;

public class ClubRequestController {

    private ClubRequestDAO clubRequestDAO;

    public ClubRequestController() {
        clubRequestDAO = new ClubRequestDAO();
    }

    // =========================================================
    // SEND CLUB REQUEST
    // =========================================================

    public boolean sendClubRequest(
            String clubName,
            String location,
            String admin,
            String email,
            String phone,
            String foundedYear,
            String description) {

        Club club = new Club(
                clubName,
                location,
                admin,
                email,
                phone,
                foundedYear,
                description,
                "Pending",
                ""
        );

        return clubRequestDAO.saveClub(club);
    }

    // =========================================================
    // GET ALL CLUB REQUESTS
    // =========================================================

    public List<Club> getClubRequests() {

        return clubRequestDAO.getClubs();
    }

    // =========================================================
    // APPROVE / REJECT CLUB
    // =========================================================

    public boolean updateClubStatus(
            Club club,
            String status) {

        return clubRequestDAO.updateClubStatus(
                club,
                status
        );
    }

    // =========================================================
    // GET CLUB
    // =========================================================

    public Club getClubById(String clubId) {

        return clubRequestDAO.getClubById(
                clubId
        );
    }

    // =========================================================
    // DELETE CLUB
    // =========================================================

    public boolean deleteClub(String clubId) {

        return clubRequestDAO.deleteClub(
                clubId
        );
    }
}