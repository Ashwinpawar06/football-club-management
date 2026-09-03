package com.footballmanager.dao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import com.footballmanager.model.TournamentRegistration;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;

/** Firestore persistence for club-team tournament entries. */
public class TournamentRegistrationDAO extends BaseDAO {
    private static final String COLLECTION = "TournamentRegistrations";

    public boolean register(TournamentRegistration registration) {
        if (registration == null || blank(registration.getTournamentName())
                || blank(registration.getClubId()) || blank(registration.getTeamName())) return false;
        try {
            String id = "entry_" + safe(registration.getTournamentName()) + "_"
                    + safe(registration.getClubId()) + "_" + safe(registration.getTeamName());
            registration.setRegistrationId(id);
            registration.setTournamentId(registration.getTournamentName().trim());
            registration.setStatus("Registered");
            registration.setCreatedAt(LocalDateTime.now().toString());
            DocumentReference entryRef = getFirestore().collection(COLLECTION).document(id);
            DocumentReference tournamentRef = getFirestore().collection("Tournaments")
                    .document(registration.getTournamentName().trim());

            getFirestore().runTransaction(transaction -> {
                DocumentSnapshot tournament = transaction.get(tournamentRef).get();
                if (!tournament.exists()) throw new IllegalArgumentException("Tournament does not exist.");
                String existing = tournament.getString("teams");
                List<String> names = new ArrayList<>();
                if (existing != null && !existing.isBlank()) {
                    Arrays.stream(existing.split("[,;]"))
                            .map(String::trim).filter(value -> !value.isBlank()).forEach(names::add);
                }
                if (names.stream().noneMatch(value -> value.equalsIgnoreCase(registration.getTeamName()))) {
                    names.add(registration.getTeamName().trim());
                }
                transaction.set(entryRef, registration);
                transaction.update(tournamentRef, "teams", String.join(", ", names));
                return null;
            }).get();
            logger.info("Registered team {} for tournament {}", registration.getTeamName(), registration.getTournamentName());
            return true;
        } catch (Exception e) {
            logger.error("Could not register team for tournament", e);
            return false;
        }
    }

    public List<TournamentRegistration> findAll() {
        List<TournamentRegistration> list = new ArrayList<>();
        try {
            for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION).get().get().getDocuments()) {
                TournamentRegistration registration = doc.toObject(TournamentRegistration.class);
                if (registration != null) {
                    registration.setRegistrationId(doc.getId());
                    list.add(registration);
                }
            }
        } catch (Exception e) { logger.error("Could not load tournament registrations", e); }
        return list;
    }

    public List<TournamentRegistration> findForClub(String clubId, String clubName) {
        return findAll().stream().filter(registration -> equalsValue(registration.getClubId(), clubId)
                || equalsValue(registration.getClubName(), clubName)).toList();
    }

    private boolean equalsValue(String left, String right) {
        return !blank(left) && !blank(right) && left.trim().equalsIgnoreCase(right.trim());
    }
    private boolean blank(String value) { return value == null || value.isBlank(); }
    private String safe(String value) {
        return value.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "_");
    }
}
