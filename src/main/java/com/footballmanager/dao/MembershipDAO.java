package com.footballmanager.dao;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.footballmanager.model.Membership;
import com.google.cloud.Timestamp;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.SetOptions;

/** Firebase persistence for club-scoped player subscriptions. */
public class MembershipDAO extends BaseDAO {
    private static final String COLLECTION = "Memberships";

    public List<Membership> findForClub(String clubId, String clubName) {
        Map<String, Membership> unique = new LinkedHashMap<>();
        try {
            if (clubId != null && !clubId.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION)
                        .whereEqualTo("clubId", clubId).get().get().getDocuments()) {
                    Membership membership = map(doc);
                    unique.put(doc.getId(), membership);
                }
            }
            if (clubName != null && !clubName.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION)
                        .whereEqualTo("clubName", clubName).get().get().getDocuments()) {
                    Membership membership = map(doc);
                    unique.put(doc.getId(), membership);
                }
            }
        } catch (Exception e) { logger.error("Could not load club memberships", e); }
        return new ArrayList<>(unique.values());
    }

    public boolean save(Membership membership) {
        if (membership == null || membership.getPlayerId() == null || membership.getPlayerId().isBlank()) return false;
        try {
            String id = membership.getMembershipId();
            if (id == null || id.isBlank()) id = "membership_" + safe(membership.getClubId()) + "_" + safe(membership.getPlayerId());
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("membershipId", id);
            data.put("clubId", membership.getClubId());
            data.put("clubName", membership.getClubName());
            data.put("playerId", membership.getPlayerId());
            data.put("playerName", membership.getPlayerName());
            data.put("planId", membership.getPlanId());
            data.put("planType", membership.getPlanType());
            data.put("durationMonths", membership.getDurationMonths());
            data.put("startDate", membership.getStartDate());
            data.put("endDate", membership.getEndDate());
            data.put("fee", membership.getFee().doubleValue());
            data.put("status", membership.getStatus());
            data.put("updatedAt", Timestamp.now());
            getFirestore().collection(COLLECTION).document(id).set(data, SetOptions.merge()).get();
            membership.setMembershipId(id);
            return true;
        } catch (Exception e) { logger.error("Could not save membership", e); return false; }
    }

    private String safe(String value) {
        return value == null ? "unknown" : value.trim().replaceAll("[^a-zA-Z0-9_-]", "_");
    }

    private Membership map(QueryDocumentSnapshot doc) {
        Membership membership = new Membership();
        membership.setMembershipId(doc.getId());
        membership.setClubId(doc.getString("clubId"));
        membership.setClubName(doc.getString("clubName"));
        membership.setPlayerId(doc.getString("playerId"));
        membership.setPlayerName(doc.getString("playerName"));
        membership.setPlanId(doc.getString("planId"));
        membership.setPlanType(doc.getString("planType"));
        Number duration = (Number) doc.get("durationMonths");
        if (duration != null) membership.setDurationMonths(duration.intValue());
        membership.setStartDate(doc.getString("startDate"));
        membership.setEndDate(doc.getString("endDate"));
        Number fee = (Number) doc.get("fee");
        if (fee != null) membership.setFee(java.math.BigDecimal.valueOf(fee.doubleValue()));
        membership.setStatus(doc.getString("status"));
        return membership;
    }
}
