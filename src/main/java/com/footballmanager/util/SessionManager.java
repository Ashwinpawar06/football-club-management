package com.footballmanager.util;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import com.footballmanager.model.Role;

/**
 * Holds the authenticated user's application session in one place.
 * Authentication tokens remain owned by the authentication layer and are not
 * exposed to views.
 */
public final class SessionManager {

    public record Session(
            String userId,
            String name,
            String email,
            Role role,
            String clubId,
            String playerId,
            String coachId) {

        public Session {
            Objects.requireNonNull(userId, "userId");
            Objects.requireNonNull(email, "email");
            Objects.requireNonNull(role, "role");
            name = name == null || name.isBlank() ? email : name;
            clubId = normalize(clubId);
            playerId = normalize(playerId);
            coachId = normalize(coachId);
        }

        private static String normalize(String value) {
            return value == null ? "" : value.trim();
        }
    }

    private static final SessionManager INSTANCE = new SessionManager();

    private final AtomicReference<Session> currentSession = new AtomicReference<>();

    private SessionManager() {
    }

    public static SessionManager getInstance() {
        return INSTANCE;
    }

    public void startSession(Session session) {
        currentSession.set(Objects.requireNonNull(session, "session"));
    }

    public Optional<Session> getCurrentSession() {
        return Optional.ofNullable(currentSession.get());
    }

    public Session requireSession() {
        Session session = currentSession.get();
        if (session == null) {
            throw new IllegalStateException("No authenticated user session is active.");
        }
        return session;
    }

    public boolean hasRole(Role role) {
        Session session = currentSession.get();
        return session != null && session.role() == role;
    }

    public void clearSession() {
        currentSession.set(null);
    }
}
