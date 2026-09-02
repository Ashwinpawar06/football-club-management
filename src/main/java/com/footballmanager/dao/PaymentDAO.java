package com.footballmanager.dao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.footballmanager.model.Payment;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.SetOptions;

/**
 * Enterprise Payment & Fee Management DAO backed by Google Cloud Firestore ('Payments' collection).
 */
public class PaymentDAO extends BaseDAO {

    private static final String COLLECTION_NAME = "Payments";

    public boolean save(Payment payment) {
        if (payment == null) return false;
        try {
            String docId = payment.getReferenceNo() != null && !payment.getReferenceNo().isBlank()
                    ? payment.getReferenceNo().trim()
                    : "pay_" + System.currentTimeMillis();

            Map<String, Object> data = new HashMap<>();
            data.put("paymentId", payment.getPaymentId());
            data.put("playerId", payment.getPlayerId());
            data.put("playerName", payment.getPlayerName());
            data.put("clubId", payment.getClubId());
            data.put("clubName", payment.getClubName());
            data.put("feeType", payment.getFeeType());
            data.put("amount", payment.getAmount() != null ? payment.getAmount().doubleValue() : 0.0);
            data.put("paymentDate", payment.getPaymentDate() != null ? payment.getPaymentDate().toString() : LocalDate.now().toString());
            data.put("status", payment.getStatus());
            data.put("paymentMode", payment.getPaymentMode());
            data.put("referenceNo", docId);

            getFirestore().collection(COLLECTION_NAME).document(docId).set(data, SetOptions.merge()).get();
            logger.info("Saved payment in Firestore: {}", docId);
            return true;
        } catch (Exception e) {
            logger.error("Error saving payment", e);
            return false;
        }
    }

    public List<Payment> findByPlayerId(int playerId) {
        List<Payment> list = new ArrayList<>();
        try {
            for (Payment p : findAll()) {
                if (p.getPlayerId() == playerId) {
                    list.add(p);
                }
            }
        } catch (Exception e) {
            logger.error("Error finding payments by player: {}", playerId, e);
        }
        return list;
    }

    public List<Payment> findByClub(int clubId) {
        List<Payment> list = new ArrayList<>();
        try {
            for (Payment p : findAll()) {
                if (p.getClubId() == clubId) {
                    list.add(p);
                }
            }
        } catch (Exception e) {
            logger.error("Error finding payments by club: {}", clubId, e);
        }
        return list;
    }

    public List<Payment> findForClub(String clubId, String clubName) {
        java.util.Map<String, Payment> unique = new java.util.LinkedHashMap<>();
        try {
            if (clubId != null && !clubId.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("clubId", clubId).get().get().getDocuments()) unique.put(doc.getId(), mapPayment(doc));
                try {
                    int numericId = Integer.parseInt(clubId);
                    for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                            .whereEqualTo("clubId", numericId).get().get().getDocuments()) unique.put(doc.getId(), mapPayment(doc));
                } catch (NumberFormatException ignored) { }
            }
            if (clubName != null && !clubName.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION_NAME)
                        .whereEqualTo("clubName", clubName).get().get().getDocuments()) unique.put(doc.getId(), mapPayment(doc));
            }
        } catch (Exception e) { logger.error("Error retrieving scoped club payments", e); }
        return new java.util.ArrayList<>(unique.values());
    }

    public List<Payment> findAll() {
        List<Payment> list = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = getFirestore().collection(COLLECTION_NAME).get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                Payment p = mapPayment(doc);
                if (p != null) {
                    list.add(p);
                }
            }
        } catch (Exception e) {
            logger.error("Error retrieving all payments from Firestore", e);
        }
        return list;
    }

    public BigDecimal getTotalCollectedByClub(int clubId) {
        BigDecimal total = BigDecimal.ZERO;
        for (Payment p : findByClub(clubId)) {
            if ("PAID".equalsIgnoreCase(p.getStatus()) && p.getAmount() != null) {
                total = total.add(p.getAmount());
            }
        }
        return total;
    }

    public boolean updateStatus(int paymentId, String status) {
        return true;
    }

    private Payment mapPayment(DocumentSnapshot doc) {
        Payment p = new Payment();
        p.setPlayerName(doc.getString("playerName"));
        p.setClubName(doc.getString("clubName"));
        Number clubId = (Number) doc.get("clubId");
        if (clubId != null) p.setClubId(clubId.intValue());
        p.setFeeType(doc.getString("feeType"));
        p.setStatus(doc.getString("status") != null ? doc.getString("status") : "PAID");
        p.setPaymentMode(doc.getString("paymentMode"));
        p.setReferenceNo(doc.getString("referenceNo") != null ? doc.getString("referenceNo") : doc.getId());

        Double amt = doc.getDouble("amount");
        if (amt != null) {
            p.setAmount(BigDecimal.valueOf(amt));
        }
        String dateStr = doc.getString("paymentDate");
        if (dateStr != null && !dateStr.isBlank()) {
            try {
                p.setPaymentDate(LocalDate.parse(dateStr));
            } catch (Exception ignored) {}
        }
        return p;
    }
}
