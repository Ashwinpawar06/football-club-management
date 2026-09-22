package com.footballmanager.dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.footballmanager.model.MembershipPlan;
import com.google.cloud.Timestamp;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.SetOptions;

/** Firestore CRUD for club-specific subscription plan definitions. */
public class MembershipPlanDAO extends BaseDAO {
    private static final String COLLECTION = "MembershipPlans";

    public List<MembershipPlan> findForClub(String clubId, String clubName) {
        Map<String, MembershipPlan> unique = new LinkedHashMap<>();
        try {
            if (clubId != null && !clubId.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION)
                        .whereEqualTo("clubId", clubId).get().get().getDocuments()) unique.put(doc.getId(), map(doc));
            }
            if (clubName != null && !clubName.isBlank()) {
                for (QueryDocumentSnapshot doc : getFirestore().collection(COLLECTION)
                        .whereEqualTo("clubName", clubName).get().get().getDocuments()) unique.put(doc.getId(), map(doc));
            }
        } catch (Exception e) { logger.error("Could not load membership plans", e); }
        return new ArrayList<>(unique.values());
    }

    public boolean save(MembershipPlan plan) {
        if (plan == null || plan.getName() == null || plan.getName().isBlank() || plan.getDurationMonths() < 1) return false;
        try {
            String id = plan.getPlanId();
            if (id == null || id.isBlank()) id = "plan_" + safe(plan.getClubId()) + "_" + safe(plan.getName());
            Map<String,Object> data = new LinkedHashMap<>();
            data.put("planId", id); data.put("clubId", plan.getClubId()); data.put("clubName", plan.getClubName());
            data.put("name", plan.getName()); data.put("durationMonths", plan.getDurationMonths());
            data.put("fee", plan.getFee().doubleValue()); data.put("description", plan.getDescription());
            data.put("status", plan.getStatus()); data.put("updatedAt", Timestamp.now());
            getFirestore().collection(COLLECTION).document(id).set(data, SetOptions.merge()).get();
            plan.setPlanId(id); return true;
        } catch (Exception e) { logger.error("Could not save membership plan", e); return false; }
    }

    public List<MembershipPlan> ensureDefaults(String clubId, String clubName) {
        List<MembershipPlan> plans = findForClub(clubId, clubName);
        ensurePlan(plans, clubId, clubName, "1 Month", 1);
        ensurePlan(plans, clubId, clubName, "3 Months", 3);
        ensurePlan(plans, clubId, clubName, "6 Months", 6);
        ensurePlan(plans, clubId, clubName, "Yearly", 12);
        return findForClub(clubId, clubName);
    }

    private void ensurePlan(List<MembershipPlan> plans, String clubId, String clubName, String name, int months) {
        boolean exists = plans.stream().anyMatch(plan -> name.equalsIgnoreCase(plan.getName()));
        if (!exists) save(defaultPlan(clubId, clubName, name, months));
    }

    private MembershipPlan defaultPlan(String clubId, String clubName, String name, int months) {
        MembershipPlan plan = new MembershipPlan(); plan.setClubId(clubId); plan.setClubName(clubName);
        plan.setName(name); plan.setDurationMonths(months); plan.setFee(BigDecimal.ZERO);
        plan.setDescription(months == 12 ? "Annual club membership" : months + " month club membership");
        plan.setStatus("Active"); return plan;
    }
    private MembershipPlan map(QueryDocumentSnapshot doc) {
        MembershipPlan plan = new MembershipPlan(); plan.setPlanId(doc.getId()); plan.setClubId(doc.getString("clubId"));
        plan.setClubName(doc.getString("clubName")); plan.setName(doc.getString("name"));
        Number duration=(Number)doc.get("durationMonths");if(duration!=null)plan.setDurationMonths(duration.intValue());
        Number fee=(Number)doc.get("fee");if(fee!=null)plan.setFee(BigDecimal.valueOf(fee.doubleValue()));
        plan.setDescription(doc.getString("description")); plan.setStatus(doc.getString("status")); return plan;
    }
    private String safe(String value) { return value == null ? "unknown" : value.trim().replaceAll("[^a-zA-Z0-9_-]", "_"); }
}
