package com.footballmanager.service;

import java.util.LinkedHashMap;
import java.util.Map;

import com.footballmanager.config.FirebaseConfig;
import com.footballmanager.model.Role;
import com.google.cloud.firestore.SetOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.UserRecord;

/** Creates Firebase Authentication users and matching Firestore role profiles. */
public final class AccountProvisioningService {

    public record ProvisionResult(boolean successful, String message, String uid) {
        public static ProvisionResult ok(String uid) { return new ProvisionResult(true, "", uid); }
        public static ProvisionResult fail(String message) { return new ProvisionResult(false, message, ""); }
    }

    public ProvisionResult createAccount(String name, String email, String password, Role role,
                                         String clubId, String playerId, String coachId) {
        if (email == null || email.isBlank()) return ProvisionResult.fail("Email is required.");
        if (password == null || password.length() < 6) return ProvisionResult.fail("Password must be at least 6 characters.");
        try {
            UserRecord user;
            try {
                user = FirebaseAuth.getInstance().getUserByEmail(email.trim());
                return ProvisionResult.fail("An authentication account already exists for this email.");
            } catch (com.google.firebase.auth.FirebaseAuthException notFound) {
                UserRecord.CreateRequest request = new UserRecord.CreateRequest()
                        .setEmail(email.trim())
                        .setPassword(password)
                        .setDisplayName(name == null ? "" : name.trim())
                        .setEmailVerified(false)
                        .setDisabled(false);
                user = FirebaseAuth.getInstance().createUser(request);
            }

            Map<String, Object> profile = new LinkedHashMap<>();
            profile.put("name", name == null ? "" : name.trim());
            profile.put("email", email.trim());
            profile.put("role", role.getDisplayName());
            if (clubId != null && !clubId.isBlank()) profile.put("clubId", clubId.trim());
            if (playerId != null && !playerId.isBlank()) profile.put("playerId", playerId.trim());
            if (coachId != null && !coachId.isBlank()) profile.put("coachId", coachId.trim());
            FirebaseConfig.getFirestore().collection("users").document(user.getUid()).set(profile, SetOptions.merge()).get();
            return ProvisionResult.ok(user.getUid());
        } catch (Exception e) {
            return ProvisionResult.fail(e.getMessage() == null ? "Could not create authentication account." : e.getMessage());
        }
    }

    public boolean updateClubForUser(String uid, String clubId) {
        if (uid == null || uid.isBlank() || clubId == null || clubId.isBlank()) return false;
        try {
            FirebaseConfig.getFirestore().collection("users").document(uid.trim())
                    .set(Map.of("clubId", clubId.trim()), SetOptions.merge()).get();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
