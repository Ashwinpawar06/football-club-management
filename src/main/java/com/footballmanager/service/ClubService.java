package com.footballmanager.service;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.footballmanager.dao.ClubDAO;
import com.footballmanager.model.Club;

/** Business rules and asynchronous operations for Association club management. */
public class ClubService {

    private final ClubDAO clubDAO;

    public ClubService() {
        this(new ClubDAO());
    }

    ClubService(ClubDAO clubDAO) {
        this.clubDAO = clubDAO;
    }

    public CompletableFuture<List<Club>> getClubs() {
        return CompletableFuture.supplyAsync(clubDAO::findAll);
    }

    public CompletableFuture<Boolean> saveClub(Club club, String originalName) {
        return CompletableFuture.supplyAsync(() -> {
            validate(club);
            Club duplicate = clubDAO.findByName(club.getClubName());
            if (duplicate != null && (originalName == null || !originalName.equalsIgnoreCase(club.getClubName()))) {
                throw new IllegalArgumentException("A club with this name already exists.");
            }
            return clubDAO.saveClub(club, originalName);
        });
    }

    public CompletableFuture<Boolean> updateStatus(Club club, String status) {
        return CompletableFuture.supplyAsync(() -> {
            if (club == null || status == null || status.isBlank()) {
                throw new IllegalArgumentException("Select a club and status.");
            }
            club.setStatus(status);
            club.setAffiliationStatus(status);
            return clubDAO.saveClub(club);
        });
    }

    public CompletableFuture<Boolean> renew(Club club, LocalDate renewalDate) {
        return CompletableFuture.supplyAsync(() -> clubDAO.renewAffiliation(club, renewalDate));
    }

    private void validate(Club club) {
        if (club == null || club.getClubName() == null || club.getClubName().isBlank()) {
            throw new IllegalArgumentException("Club name is required.");
        }
        if (club.getEmail() == null || !club.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Enter a valid club email address.");
        }
        if (club.getPhone() == null || !club.getPhone().matches("^[0-9+() -]{7,18}$")) {
            throw new IllegalArgumentException("Enter a valid phone number.");
        }
        if (club.getGroundCapacity() < 0) {
            throw new IllegalArgumentException("Ground capacity cannot be negative.");
        }
    }
}
