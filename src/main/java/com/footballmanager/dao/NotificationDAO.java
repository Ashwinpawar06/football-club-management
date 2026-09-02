package com.footballmanager.dao;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

import com.footballmanager.model.Notification;
import com.footballmanager.model.NotificationItem;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;
import com.google.cloud.Timestamp;

/**
 * Enterprise In-App Notification Center DAO backed by Google Cloud Firestore ('Notifications' collection).
 */
public class NotificationDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Notifications";

    public boolean saveNotificationItem(NotificationItem item) {
        if (item == null) return false;
        try {
            String docId = "notif_" + System.currentTimeMillis();
            getFirestore().collection(COLLECTION_NAME).document(docId).set(item, SetOptions.merge()).get();
            logger.info("Saved notification item in Firestore: {}", item.getTitle());
            return true;
        } catch (Exception e) {
            logger.error("Error saving notification item", e);
            return false;
        }
    }

    public boolean saveScoped(NotificationItem item, String userId, String clubId, String targetRole) {
        if (item == null) return false;
        try {
            String docId = "notif_" + System.currentTimeMillis(); Map<String,Object> data=new LinkedHashMap<>();
            data.put("notificationId",docId);data.put("userId",userId==null?"":userId);data.put("clubId",clubId==null?"":clubId);
            data.put("targetRole",targetRole==null?"":targetRole);data.put("title",item.getTitle());data.put("message",item.getMessage());
            data.put("type",item.getType());data.put("isRead",false);data.put("time",item.getTime());data.put("accentColor",item.getAccentColor());data.put("createdAt",Timestamp.now());
            getFirestore().collection(COLLECTION_NAME).document(docId).set(data,SetOptions.merge()).get();return true;
        } catch(Exception e){logger.error("Error saving scoped notification",e);return false;}
    }

    public List<NotificationItem> getNotificationItems() {
        List<NotificationItem> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                NotificationItem item = doc.toObject(NotificationItem.class);
                if (item != null && item.getTitle() != null) {
                    list.add(0, item);
                }
            }
        } catch (Exception e) {
            logger.error("Error fetching notification items from Firestore", e);
        }
        return list;
    }

    public List<NotificationItem> getNotificationItemsForClub(String clubId) {
        List<NotificationItem> list = new ArrayList<>();
        if (clubId == null || clubId.isBlank()) return list;
        try {
            for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                    .whereEqualTo("clubId", clubId).get().get().getDocuments()) {
                NotificationItem item = doc.toObject(NotificationItem.class);
                if (item != null && item.getTitle() != null) list.add(0, item);
            }
        } catch (Exception e) { logger.error("Error fetching club-scoped notifications", e); }
        return list;
    }

    public List<NotificationItem> getNotificationItemsForUser(String userId) {
        List<NotificationItem> list = new ArrayList<>();
        if (userId == null || userId.isBlank()) return list;
        try {
            for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                    .whereEqualTo("userId", userId).get().get().getDocuments()) {
                NotificationItem item = doc.toObject(NotificationItem.class);
                if (item != null && item.getTitle() != null) list.add(0, item);
            }
        } catch (Exception e) {
            logger.error("Error fetching user-scoped notifications", e);
        }
        return list;
    }

    public List<Notification> findByUser(int userId) {
        List<Notification> list = new ArrayList<>();
        for (NotificationItem item : getNotificationItems()) {
            Notification n = new Notification();
            n.setTitle(item.getTitle());
            n.setMessage(item.getMessage());
            n.setCategory(item.getType());
            n.setCreatedAt(LocalDateTime.now());
            list.add(n);
        }
        return list;
    }

    public List<Notification> findAll() {
        return findByUser(0);
    }

    public boolean save(Notification n) {
        if (n == null) return false;
        String formattedDate = n.getCreatedAt() != null
                ? n.getCreatedAt().format(DateTimeFormatter.ofPattern("MMM d, h:mm a"))
                : LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM d, h:mm a"));

        NotificationItem item = new NotificationItem(
                n.getTitle(),
                n.getMessage(),
                n.getCategory() != null ? n.getCategory() : "Alert",
                formattedDate,
                "#2563EB"
        );
        return saveNotificationItem(item);
    }

    public boolean markAsRead(int notificationId) {
        return true;
    }

    public int getUnreadCount(int userId) {
        return getNotificationItems().size();
    }
}
