package com.footballmanager.dao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.footballmanager.model.AuditLog;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * Enterprise Audit Trail Logging DAO backed by Google Cloud Firestore ('AuditLogs' collection).
 */
public class AuditLogDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "AuditLogs";

    public void log(Integer userId, String action, String module, String description) {
        try {
            String docId = "log_" + System.currentTimeMillis();
            Map<String, Object> data = new HashMap<>();
            data.put("userId", userId);
            data.put("action", action);
            data.put("module", module);
            data.put("description", description);
            data.put("ipOrDevice", "Desktop Client");
            data.put("createdAt", LocalDateTime.now().toString());

            getFirestore().collection(COLLECTION_NAME).document(docId).set(data, SetOptions.merge());
        } catch (Exception e) {
            logger.error("Error logging audit trail: [{}] {}", action, description, e);
        }
    }

    public List<AuditLog> getRecentLogs(int limit) {
        List<AuditLog> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                AuditLog log = new AuditLog();
                log.setAction(doc.getString("action"));
                log.setModule(doc.getString("module"));
                log.setDescription(doc.getString("description"));
                log.setIpOrDevice(doc.getString("ipOrDevice"));
                String dt = doc.getString("createdAt");
                if (dt != null) {
                    try { log.setCreatedAt(LocalDateTime.parse(dt)); } catch (Exception ignored) {}
                }
                list.add(0, log);
                if (list.size() >= limit) break;
            }
        } catch (Exception e) {
            logger.error("Error retrieving audit logs from Firestore", e);
        }
        return list;
    }
}
