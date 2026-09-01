package com.footballmanager.dao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.footballmanager.model.Role;
import com.footballmanager.model.User;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * User Data Access Object backed by Google Cloud Firestore ('users' collection).
 */
public class UserDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "users";

    public User findByUsernameOrEmail(String identifier) {
        if (identifier == null || identifier.trim().isEmpty()) return null;
        String query = identifier.trim().toLowerCase();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                User user = mapDocumentToUser(doc);
                if (user != null) {
                    if (query.equalsIgnoreCase(user.getEmail()) ||
                        query.equalsIgnoreCase(user.getUsername()) ||
                        query.equalsIgnoreCase(doc.getId())) {
                        return user;
                    }
                }
            }
        } catch (Exception e) {
            logger.error("Error finding user by identifier: {}", identifier, e);
        }
        return null;
    }

    public User findById(int userId) {
        return findByUsernameOrEmail(String.valueOf(userId));
    }

    public User findById(String uid) {
        if (uid == null || uid.trim().isEmpty()) return null;
        try {
            DocumentSnapshot doc = getFirestore().collection(COLLECTION_NAME).document(uid.trim()).get().get();
            if (doc.exists()) {
                return mapDocumentToUser(doc);
            }
        } catch (Exception e) {
            logger.error("Error finding user by uid: {}", uid, e);
        }
        return findByUsernameOrEmail(uid);
    }

    public boolean save(User user) {
        if (user == null) return false;
        try {
            String docId = (user.getEmail() != null && !user.getEmail().isBlank())
                    ? user.getEmail().trim()
                    : user.getUsername().trim();

            Map<String, Object> data = new HashMap<>();
            data.put("username", user.getUsername());
            data.put("name", user.getUsername());
            data.put("email", user.getEmail());
            data.put("passwordHash", user.getPasswordHash());
            data.put("role", user.getRole() != null ? user.getRole().getDisplayName() : "Player");
            data.put("status", user.getStatus() != null ? user.getStatus() : "ACTIVE");
            data.put("createdAt", LocalDateTime.now().toString());

            getFirestore().collection(COLLECTION_NAME).document(docId).set(data, SetOptions.merge()).get();
            logger.info("Saved user to Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving user: {}", user.getUsername(), e);
            return false;
        }
    }

    public boolean updatePassword(int userId, String newPasswordHash) {
        User u = findById(userId);
        if (u != null) {
            u.setPasswordHash(newPasswordHash);
            return save(u);
        }
        return false;
    }

    public List<User> findAll() {
        List<User> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                User user = mapDocumentToUser(doc);
                if (user != null) {
                    list.add(user);
                }
            }
        } catch (Exception e) {
            logger.error("Error fetching all users from Firestore", e);
        }
        return list;
    }

    private User mapDocumentToUser(DocumentSnapshot doc) {
        User user = new User();
        user.setEmail(doc.getString("email"));
        String username = doc.getString("username");
        if (username == null || username.isBlank()) {
            username = doc.getString("name");
        }
        if (username == null || username.isBlank()) {
            username = doc.getId();
        }
        user.setUsername(username);
        user.setPasswordHash(doc.getString("passwordHash"));
        user.setStatus(doc.getString("status") != null ? doc.getString("status") : "ACTIVE");

        String roleStr = doc.getString("role");
        if (roleStr == null) {
            // Check nested stringValue if stored by REST API
            try {
                Map<String, Object> fields = (Map<String, Object>) doc.get("fields");
                if (fields != null && fields.containsKey("role")) {
                    Map<String, Object> roleMap = (Map<String, Object>) fields.get("role");
                    if (roleMap != null) {
                        roleStr = (String) roleMap.get("stringValue");
                    }
                }
            } catch (Exception ignored) {}
        }
        user.setRole(Role.fromDisplayName(roleStr != null ? roleStr : "Player"));
        return user;
    }
}
