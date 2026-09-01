package com.footballmanager.controller;

import java.util.List;

import com.footballmanager.dao.TournamentDAO;
import com.footballmanager.model.Tournament;

public class TournamentController {
          TournamentDAO dao = new TournamentDAO();
        public void saveTournament(
            String tournament, 
            String start, 
            String end,
            String venue, 
            String teams, 
            String status
        ){
                    
            Tournament t1 = new Tournament(tournament,start,end,venue,teams,status);
            System.out.print(t1);
            dao.saveTournament(t1);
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
