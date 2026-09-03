package com.footballmanager.controller;

import java.util.List;

import com.footballmanager.dao.ClubRequestDAO;
import com.footballmanager.model.Club;

public class ClubController {

    private final ClubRequestDAO clubDAO =
            new ClubRequestDAO();

    // =========================================================
    // GET ALL CLUBS
    // =========================================================

    public List<Club> getClubs() {

        return clubDAO.getClubs();
    }

    // =========================================================
    // UPDATE CLUB STATUS
    // =========================================================

    public boolean updateClubStatus(
            Club club,
            String status) {

        return clubDAO.updateClubStatus(
                club,
                status
        );
    }

    // =========================================================
    // GET CLUB BY ID
    // =========================================================

    public Club getClubById(String clubId) {

        return clubDAO.getClubById(clubId);
    }

    // =========================================================
    // DELETE CLUB
    // =========================================================

    public boolean deleteClub(String clubId) {

        return clubDAO.deleteClub(clubId);
    }

    // =========================================================
    // ADD CLUB
    // =========================================================

    public boolean addClub(Club club) {

        return clubDAO.saveClub(club);
    }
}