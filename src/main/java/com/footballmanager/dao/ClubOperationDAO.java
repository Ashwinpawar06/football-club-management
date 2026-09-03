package com.footballmanager.dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.footballmanager.model.ClubOperation;
import com.google.cloud.Timestamp;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.SetOptions;

/** Firestore CRUD for Club Admin grounds, memberships, and expenses. */
public class ClubOperationDAO extends BaseDAO {
    public static final String GROUNDS = "Grounds";
    public static final String MEMBERSHIPS = "Memberships";
    public static final String EXPENSES = "Expenses";
    private static final Set<String> ALLOWED = Set.of(GROUNDS, MEMBERSHIPS, EXPENSES);

    public List<ClubOperation> findByClub(String collection, String clubId, String clubName) {
        requireCollection(collection);
        Map<String, ClubOperation> unique = new LinkedHashMap<>();
        try {
            if (clubId != null && !clubId.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(collection)
                        .whereEqualTo("clubId", clubId).get().get().getDocuments()) {
                    unique.put(doc.getId(), map(doc));
                }
            }
            if (clubName != null && !clubName.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(collection)
                        .whereEqualTo("clubName", clubName).get().get().getDocuments()) {
                    unique.put(doc.getId(), map(doc));
                }
            }
        } catch (Exception e) {
            logger.error("Could not load {} for club {}", collection, clubId, e);
        }
        return new ArrayList<>(unique.values());
    }

    public boolean save(String collection, ClubOperation item) {
        requireCollection(collection);
        if (item == null || item.getTitle() == null || item.getTitle().isBlank()) return false;
        try {
            String id = item.getId() == null || item.getId().isBlank()
                    ? collection.toLowerCase() + "_" + System.currentTimeMillis() : item.getId();
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("id", id);
            data.put("clubId", value(item.getClubId()));
            data.put("clubName", value(item.getClubName()));
            data.put("title", value(item.getTitle()));
            data.put("category", value(item.getCategory()));
            data.put("status", value(item.getStatus()));
            data.put("details", value(item.getDetails()));
            data.put("date", value(item.getDate()));
            data.put("amount", item.getAmount().doubleValue());
            data.put("updatedAt", Timestamp.now());
            getFirestore().collection(collection).document(id).set(data, SetOptions.merge()).get();
            item.setId(id);
            return true;
        } catch (Exception e) {
            logger.error("Could not save {} record", collection, e);
            return false;
        }
    }

    public boolean delete(String collection, String id) {
        requireCollection(collection);
        if (id == null || id.isBlank()) return false;
        try {
            getFirestore().collection(collection).document(id).delete().get();
            return true;
        } catch (Exception e) {
            logger.error("Could not delete {} record {}", collection, id, e);
            return false;
        }
    }

    private ClubOperation map(DocumentSnapshot doc) {
        ClubOperation item = new ClubOperation();
        item.setId(doc.getId());
        item.setClubId(doc.getString("clubId"));
        item.setClubName(doc.getString("clubName"));
        item.setTitle(doc.getString("title"));
        item.setCategory(doc.getString("category"));
        item.setStatus(doc.getString("status"));
        item.setDetails(doc.getString("details"));
        item.setDate(doc.getString("date"));
        Number amount = (Number) doc.get("amount");
        if (amount != null) item.setAmount(BigDecimal.valueOf(amount.doubleValue()));
        return item;
    }

    private void requireCollection(String collection) {
        if (!ALLOWED.contains(collection)) throw new IllegalArgumentException("Unsupported collection: " + collection);
    }
    private String value(String text) { return text == null ? "" : text.trim(); }
}
