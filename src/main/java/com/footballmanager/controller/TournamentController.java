package com.footballmanager.controller;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.footballmanager.dao.TournamentDAO;
import com.footballmanager.dao.NotificationDAO;
import com.footballmanager.model.Tournament;

public class TournamentController {
          TournamentDAO dao = new TournamentDAO();
        public boolean saveTournament(
            String tournament, 
            String start, 
            String end,
            String venue, 
            String teams, 
            String status
        ){
                    
            Tournament t1 = new Tournament(tournament,start,end,venue,teams,status);
            if (!dao.saveTournament(t1)) return false;
            CompletableFuture.runAsync(() -> {
                NotificationDAO notifications = new NotificationDAO();
                if (!notifications.notifyClubsAboutTournament(t1)) {
                    // One immediate retry handles short Firestore/network interruptions.
                    notifications.notifyClubsAboutTournament(t1);
                }
            });
            return true;
        }

        public boolean saveTournament(
            String tournament,
            String start,
            String end,
            String venue,
            String teams,
            String category,
            String status
        ) {
            Tournament saved = new Tournament(tournament, start, end, venue, teams, status);
            saved.setCategory(category);
            if (!dao.saveTournament(saved)) return false;
            CompletableFuture.runAsync(() -> {
                NotificationDAO notifications = new NotificationDAO();
                if (!notifications.notifyClubsAboutTournament(saved)) {
                    notifications.notifyClubsAboutTournament(saved);
                }
            });
            return true;
        }

        public List<Tournament> getTournament(){
                return dao.getTournament();
        }

        public Tournament getTournamentById(String tournamentId) {
            return dao.getTournamentById(tournamentId);
        }

        public void updateTournament(Tournament tournament) {
            dao.updateTournament(tournament);
        }

        public void deleteTournament(String tournamentId) {
            dao.deleteTournament(tournamentId);
        }
        
}
