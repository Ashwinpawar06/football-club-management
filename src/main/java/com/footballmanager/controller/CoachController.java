package com.footballmanager.controller;

import java.util.List;

import com.footballmanager.dao.CoachDAO;
import com.footballmanager.model.Coach;


public class CoachController {
        CoachDAO dao = new CoachDAO();

        public static void approveCoachJoinRequest(Coach coach, String clubName) {
            if (coach == null) {
                return;
            }
            coach.setClubName(clubName);
            coach.setRequestStatus("Approved");
            coach.setStatus("Active");
        }

        public static boolean hasApprovedClubAssignment(Coach coach) {
            if (coach == null) {
                return false;
            }

            String assignedClub = coach.getClubName();
            String requestStatus = coach.getRequestStatus();
            String status = coach.getStatus();

            return assignedClub != null && !assignedClub.trim().isEmpty()
                    && ("Approved".equalsIgnoreCase(requestStatus)
                    || "Active".equalsIgnoreCase(status));
        }

        public static boolean isCoachVisibleInClub(Coach coach, String clubName) {
            if (coach == null || clubName == null || clubName.trim().isEmpty()) {
                return false;
            }

            String assignedClub = coach.getClubName();
            String requestStatus = coach.getRequestStatus();
            String status = coach.getStatus();

            boolean isPendingRequest = assignedClub != null && !assignedClub.trim().isEmpty()
                    && ("Pending".equalsIgnoreCase(requestStatus)
                    || "Pending".equalsIgnoreCase(status));

            boolean isApprovedAssignment = hasApprovedClubAssignment(coach);

            if (!isPendingRequest && !isApprovedAssignment) {
                return false;
            }

            return clubName.equalsIgnoreCase(assignedClub);
        }

        public static List<Coach> filterCoachesForClub(List<Coach> coaches, String clubName) {
            if (coaches == null || clubName == null || clubName.trim().isEmpty()) {
                return java.util.Collections.emptyList();
            }

            return coaches.stream()
                    .filter(coach -> isCoachVisibleInClub(coach, clubName))
                    .toList();
        }

        public void saveCoach(String coach,
                 String email,
                 String phone,
                 String specialization,
                 String team){
                    
            Coach coach1 = new Coach(coach,email,phone,specialization,team);
            System.out.print(coach);
            dao.saveCoach(coach1);
        }

        public void saveCoachRequest(String coach, String email) {
            dao.saveCoachRequest(new Coach(coach, email, "", "", "", "Pending"));
        }

        public boolean saveClubJoinRequest(String coachId, String clubName) {
            return dao.saveClubJoinRequest(coachId, clubName);
        }

        public boolean approveClubJoinRequest(String coachId, String clubName) {
            return dao.approveClubJoinRequest(coachId, clubName);
        }

        public List<Coach> getCoaches(){
                return dao.getCoaches();
        }

        public List<Coach> getCoachesByClub(String clubName) {
            return dao.getCoachesByClub(clubName);
        }

        public Coach getCoachById(String coachId) {
            return dao.getCoachById(coachId);
        }

        public boolean updateCoach(Coach coach) {
            return dao.updateCoach(coach);
        }

        public boolean updateCoach(String documentId, Coach coach) {
            return dao.updateCoach(documentId, coach);
        }

        public void deleteCoach(String coachId) {
            dao.deleteCoach(coachId);
        }
        
}
