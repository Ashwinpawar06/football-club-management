package com.footballmanager.service;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

import com.footballmanager.controller.AuthController;
import com.footballmanager.controller.FirestoreController;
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

        SessionManager.Session session = new SessionManager.Session(
                AuthController.getLocalId(),
                profile.get("name"),
                profile.getOrDefault("email", email),
                storedRole,
                profile.get("clubId"),
                profile.get("playerId"),
                profile.get("coachId"));
        SessionManager.getInstance().startSession(session);
        return AuthResult.success(storedRole);
    }

    public void signOut() {
        SessionManager.getInstance().clearSession();
    }
}
