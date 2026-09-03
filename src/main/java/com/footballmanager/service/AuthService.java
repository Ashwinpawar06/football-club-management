package com.footballmanager.service;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.FirestoreController;
import com.footballmanager.dao.ClubDAO;
import com.footballmanager.model.Club;
import com.footballmanager.model.Role;
import com.footballmanager.util.SessionManager;

/** Coordinates Firebase Authentication, the Firestore profile, and local RBAC. */
public class AuthService {

    public record AuthResult(boolean successful, String message, Role role) {
        public static AuthResult success(Role role) {
            return new AuthResult(true, "", role);
        }

        public static AuthResult failure(String message) {
            return new AuthResult(false, message, null);
        }
    }

    private final AuthController authController;
    private final FirestoreController firestoreController;

    public AuthService() {
        this(new AuthController(), new FirestoreController());
    }

    AuthService(AuthController authController, FirestoreController firestoreController) {
        this.authController = authController;
        this.firestoreController = firestoreController;
    }

    public CompletableFuture<AuthResult> signIn(String email, String password, Role selectedRole) {
        return CompletableFuture.supplyAsync(() -> signInBlocking(email, password, selectedRole));
    }

    private AuthResult signInBlocking(String email, String password, Role selectedRole) {
        if (!authController.signIn(email, password)) {
            String error = AuthController.getLastErrorMessage();
            return AuthResult.failure(error == null || error.isBlank()
                    ? "Invalid email or password."
                    : error);
        }

        Map<String, String> profile = firestoreController.getUserProfile(
                AuthController.getLocalId(), AuthController.getIdToken());
        if (profile.isEmpty() || profile.get("role") == null || profile.get("role").isBlank()) {
            return AuthResult.failure("Your account profile is missing or incomplete. Contact an administrator.");
        }

        Role storedRole = Role.fromString(profile.get("role"));
        if (storedRole != selectedRole) {
            return AuthResult.failure("Selected role does not match your account role.");
        }

        String clubId = profile.get("clubId");
        if (storedRole == Role.CLUB_ADMIN) {
            Club club = new ClubDAO().findForAdmin(
                    clubId,
                    AuthController.getLocalId(),
                    profile.getOrDefault("email", email));
            AuthResult accessFailure = validateClubAccess(club);
            if (accessFailure != null) {
                return accessFailure;
            }
            if (clubId == null || clubId.isBlank()) {
                clubId = club.getDocumentId() == null || club.getDocumentId().isBlank()
                        ? club.getClubName()
                        : club.getDocumentId();
            }
        }

        SessionManager.Session session = new SessionManager.Session(
                AuthController.getLocalId(),
                profile.get("name"),
                profile.getOrDefault("email", email),
                storedRole,
                clubId,
                profile.get("playerId"),
                profile.get("coachId"));
        SessionManager.getInstance().startSession(session);
        return AuthResult.success(storedRole);
    }

    /** Returns null only when the Association has granted Club Admin access. */
    static AuthResult validateClubAccess(Club club) {
        if (club == null) {
            return AuthResult.failure("Complete the club details form and send it to an association before logging in.");
        }

        String status = club.getAffiliationStatus();
        if (status == null || status.isBlank()) {
            status = club.getStatus();
        }
        if (status == null || status.isBlank() || "Pending".equalsIgnoreCase(status)) {
            return AuthResult.failure("Your club request is pending Association approval.");
        }
        if ("Rejected".equalsIgnoreCase(status)) {
            return AuthResult.failure("Your club request was rejected. Please contact the Association.");
        }
        if ("Suspended".equalsIgnoreCase(status) || "Inactive".equalsIgnoreCase(status)) {
            return AuthResult.failure("Your club access is " + status.toLowerCase() + ". Please contact the Association.");
        }
        if (!"Approved".equalsIgnoreCase(status)
                && !"Active".equalsIgnoreCase(status)
                && !"Affiliated".equalsIgnoreCase(status)) {
            return AuthResult.failure("Your club does not have Association approval yet.");
        }
        return null;
    }

    public void signOut() {
        SessionManager.getInstance().clearSession();
    }
}
