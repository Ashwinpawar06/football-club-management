package com.footballmanager.config;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.footballmanager.dao.ClubDAO;
import com.footballmanager.dao.CoachDAO;
import com.footballmanager.dao.PlayerDAO;
import com.footballmanager.dao.TournamentDAO;
import com.footballmanager.model.Club;
import com.footballmanager.model.Coach;
import com.footballmanager.model.Playermodel;
import com.footballmanager.model.Tournament;

/**
 * Automatically seeds realistic sample data into Firebase Firestore on first run if collections are empty.
 */
public class FirestoreSeeder {

    private static final Logger logger = LoggerFactory.getLogger(FirestoreSeeder.class);
    private static boolean seeded = false;

    public static synchronized void seedIfEmpty() {
        if (seeded) return;
        seeded = true;

        new Thread(() -> {
            try {
                ClubDAO clubDAO = new ClubDAO();
                PlayerDAO playerDAO = new PlayerDAO();
                CoachDAO coachDAO = new CoachDAO();
                TournamentDAO tournamentDAO = new TournamentDAO();

                // 1. Seed Clubs if empty
                List<Club> clubs = clubDAO.findAll();
                if (clubs.isEmpty()) {
                    logger.info("Firestore 'Clubs' collection is empty. Seeding sample clubs...");
                    clubDAO.saveClub(new Club("Pune Warriors FC", "Pune Stadium", "Rahul Patil", "pune.warriors@footballclub.org", "9876543210", "2018", "Premier Club & Academy in Pune", "Approved", "Manage"));
                    clubDAO.saveClub(new Club("Mumbai Super Strikers", "Wankhede Complex", "Amit Deshmukh", "mumbai.strikers@footballclub.org", "9876543211", "2015", "Championship winning club in Mumbai", "Approved", "Manage"));
                    clubDAO.saveClub(new Club("Nagpur Lions FC", "Nagpur Ground", "Suresh Shinde", "nagpur.lions@footballclub.org", "9876543212", "2020", "Youth development club in Nagpur", "Approved", "Manage"));
                }

                // 2. Seed Players if empty
                List<Playermodel> players = playerDAO.getPlayers();
                if (players.isEmpty()) {
                    logger.info("Firestore 'Players' collection is empty. Seeding sample players...");
                    Playermodel p1 = new Playermodel("Rohit Sharma", "26", "Male", "Mumbai Super Strikers", "Active", "View");
                    p1.setEmail("rohit.sharma@footballclub.org");
                    p1.setClubName("Mumbai Super Strikers");
                    p1.setRequestStatus("Approved");
                    playerDAO.savePlayer(p1);

                    Playermodel p2 = new Playermodel("Virat Kohli", "25", "Male", "Pune Warriors FC", "Active", "View");
                    p2.setEmail("virat.kohli@footballclub.org");
                    p2.setClubName("Pune Warriors FC");
                    p2.setRequestStatus("Approved");
                    playerDAO.savePlayer(p2);

                    Playermodel p3 = new Playermodel("Ashwin Pawar", "22", "Male", "Pune Warriors FC", "Active", "View");
                    p3.setEmail("ashwin.pawar@footballclub.org");
                    p3.setClubName("Pune Warriors FC");
                    p3.setRequestStatus("Approved");
                    playerDAO.savePlayer(p3);
                }

                // 3. Seed Coaches if empty
                List<Coach> coaches = coachDAO.findAll();
                if (coaches.isEmpty()) {
                    logger.info("Firestore 'Coaches' collection is empty. Seeding sample coaches...");
                    Coach c1 = new Coach("Rahul Dravid", "rahul.dravid@footballclub.org", "9876500001", "Head Coach", "Pune Warriors FC", "Active");
                    c1.setClubName("Pune Warriors FC");
                    c1.setRequestStatus("Approved");
                    coachDAO.saveCoach(c1);

                    Coach c2 = new Coach("Ravi Shastri", "ravi.shastri@footballclub.org", "9876500002", "Tactical Coach", "Mumbai Super Strikers", "Active");
                    c2.setClubName("Mumbai Super Strikers");
                    c2.setRequestStatus("Approved");
                    coachDAO.saveCoach(c2);
                }

                // 4. Seed Tournaments if empty
                List<Tournament> tournaments = tournamentDAO.findAll();
                if (tournaments.isEmpty()) {
                    logger.info("Firestore 'Tournaments' collection is empty. Seeding sample tournaments...");
                    tournamentDAO.saveTournament(new Tournament("Maharashtra State Championship 2026", "2026-09-10", "2026-09-25", "Pune International Stadium", "8 Teams", "Upcoming"));
                    tournamentDAO.saveTournament(new Tournament("District Trophy 2026", "2026-09-01", "2026-09-15", "Mumbai Sports Arena", "12 Teams", "Ongoing"));
                }

                logger.info("Firestore check and seeding completed successfully.");
            } catch (Exception e) {
                logger.warn("Notice: Firestore seeding encountered an exception: {}", e.getMessage());
            }
        }).start();
    }
}
