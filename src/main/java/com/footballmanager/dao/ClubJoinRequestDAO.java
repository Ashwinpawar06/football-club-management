package com.footballmanager.dao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.footballmanager.model.ClubJoinRequest;
import com.footballmanager.model.Coach;
import com.footballmanager.model.NotificationItem;
import com.footballmanager.model.Playermodel;
import com.google.cloud.Timestamp;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.SetOptions;

/** Canonical Player/Coach -> Club request workflow. */
public class ClubJoinRequestDAO extends BaseDAO {
    private static final String COLLECTION = "ClubJoinRequests";

    public boolean send(ClubJoinRequest request) {
        if (request == null || blank(request.getRequesterUserId()) || blank(request.getClubId())) return false;
        try {
            String id = "join_" + safe(request.getRequesterUserId()) + "_" + safe(request.getClubId());
            request.setRequestId(id); request.setStatus("Pending"); request.setCreatedAt(LocalDateTime.now().toString());
            getFirestore().collection(COLLECTION).document(id).set(request, SetOptions.merge()).get();
            NotificationItem notice = new NotificationItem("New " + request.getRequesterRole() + " Request",
                    request.getRequesterName() + " requested to join " + request.getClubName() + ".",
                    "JOIN_REQUEST", "Now", "#F59E0B");
            notice.setClubId(request.getClubId()); notice.setTargetRole("CLUB_ADMIN");
            new NotificationDAO().saveScoped(notice, "", request.getClubId(), "CLUB_ADMIN");
            NotificationItem sent = new NotificationItem("Club Request Sent",
                    "Your request to join " + request.getClubName() + " was sent successfully.",
                    "Club Request Sent", "Now", "#2563EB");
            new NotificationDAO().saveScoped(sent, request.getRequesterUserId(), request.getClubId(), request.getRequesterRole());
            syncPendingProfile(request);
            return true;
        } catch (Exception e) { logger.error("Could not send club join request", e); return false; }
    }

    public List<ClubJoinRequest> findForClub(String clubId, String clubName) {
        Map<String,ClubJoinRequest> unique = new LinkedHashMap<>();
        try {
            if (!blank(clubId)) for(QueryDocumentSnapshot doc:getFirestore().collection(COLLECTION).whereEqualTo("clubId",clubId).get().get().getDocuments()) unique.put(doc.getId(),map(doc));
            if (!blank(clubName)) for(QueryDocumentSnapshot doc:getFirestore().collection(COLLECTION).whereEqualTo("clubName",clubName).get().get().getDocuments()) unique.put(doc.getId(),map(doc));
        } catch(Exception e){logger.error("Could not load club join requests",e);}
        return new ArrayList<>(unique.values());
    }

    public List<ClubJoinRequest> findForUser(String userId) {
        List<ClubJoinRequest> list=new ArrayList<>(); if(blank(userId)) return list;
        try { for(QueryDocumentSnapshot doc:getFirestore().collection(COLLECTION).whereEqualTo("requesterUserId",userId).get().get().getDocuments()) list.add(map(doc)); }
        catch(Exception e){logger.error("Could not load requester join requests",e);} return list;
    }

    public List<ClubJoinRequest> findAll() {
        List<ClubJoinRequest> list=new ArrayList<>();
        try { for(QueryDocumentSnapshot doc:getFirestore().collection(COLLECTION).get().get().getDocuments()) list.add(map(doc)); }
        catch(Exception e){logger.error("Could not load association join requests",e);} return list;
    }

    public boolean decide(ClubJoinRequest request, String decision) {
        if(request==null||blank(request.getRequestId())||!("Approved".equals(decision)||"Rejected".equals(decision))) return false;
        try {
            request.setStatus(decision); request.setDecidedAt(LocalDateTime.now().toString());
            getFirestore().collection(COLLECTION).document(request.getRequestId()).set(request,SetOptions.merge()).get();
            boolean approved="Approved".equals(decision);
            if("PLAYER".equalsIgnoreCase(request.getRequesterRole())) {
                Playermodel player=new PlayerDAO().getPlayerByFirebaseUid(request.getRequesterUserId());
                if(player==null) player=new PlayerDAO().getPlayerByEmail(request.getRequesterEmail());
                if(player!=null){player.setClubName(request.getClubName());player.setTeam(request.getTeam());player.setRequestStatus(decision);player.setStatus(approved?"Active":"Rejected");new PlayerDAO().updatePlayer(player);}
            } else {
                Coach coach=new CoachDAO().findByEmail(request.getRequesterEmail());
                if(coach!=null){coach.setClubName(request.getClubName());coach.setTeam(request.getTeam());coach.setRequestStatus(decision);coach.setStatus(approved?"Active":"Rejected");new CoachDAO().updateCoach(coach);}
            }
            Map<String,Object> userUpdate=new LinkedHashMap<>(); userUpdate.put("clubRequestStatus",decision);
            if(approved) {
                userUpdate.put("clubId",request.getClubId());
                if("PLAYER".equalsIgnoreCase(request.getRequesterRole())) userUpdate.put("playerId",request.getRequesterUserId());
                if("COACH".equalsIgnoreCase(request.getRequesterRole())) userUpdate.put("coachId",request.getRequesterUserId());
            }
            userUpdate.put("updatedAt",Timestamp.now());
            getFirestore().collection("users").document(request.getRequesterUserId()).set(userUpdate,SetOptions.merge()).get();
            NotificationItem result=new NotificationItem("Club Request "+decision,
                    "Your request for "+request.getClubName()+" was "+decision.toLowerCase()+".",
                    "JOIN_REQUEST_"+decision.toUpperCase(),"Now",approved?"#16A34A":"#DC2626");
            new NotificationDAO().saveScoped(result,request.getRequesterUserId(),request.getClubId(),request.getRequesterRole());
            return true;
        } catch(Exception e){logger.error("Could not decide club join request",e);return false;}
    }

    private void syncPendingProfile(ClubJoinRequest request) {
        if("PLAYER".equalsIgnoreCase(request.getRequesterRole())) new PlayerDAO().saveClubJoinRequest(request.getRequesterUserId(),request.getClubName());
        else new CoachDAO().saveClubJoinRequest(request.getRequesterEmail(),request.getClubName());
    }
    private ClubJoinRequest map(QueryDocumentSnapshot doc){ClubJoinRequest r=doc.toObject(ClubJoinRequest.class);if(r!=null)r.setRequestId(doc.getId());return r;}
    private boolean blank(String v){return v==null||v.isBlank();}
    private String safe(String v){return v==null?"unknown":v.replaceAll("[^a-zA-Z0-9_-]","_");}
}
