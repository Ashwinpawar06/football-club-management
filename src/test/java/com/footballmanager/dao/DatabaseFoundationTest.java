package com.footballmanager.dao;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.footballmanager.config.FirebaseConfig;
import com.footballmanager.model.Club;
import com.footballmanager.model.Coach;
import com.footballmanager.model.Playermodel;
import com.footballmanager.model.Tournament;
import com.footballmanager.util.PasswordUtil;

public class DatabaseFoundationTest {

    @BeforeAll
    public static void setup() {
        FirebaseConfig.initialize();
        Assertions.assertNotNull(FirebaseConfig.getFirestore(), "Firestore client should be initialized.");
    }

    @Test
    public void testPasswordHashing() {
        String plain = "Cricket@2026";
        String hashed = PasswordUtil.hashPassword(plain);
        Assertions.assertNotNull(hashed);
        Assertions.assertTrue(PasswordUtil.checkPassword(plain, hashed));
        Assertions.assertFalse(PasswordUtil.checkPassword("WrongPass", hashed));
    }

    @Test
    public void testFirestoreConnection() {
        Assertions.assertNotNull(FirebaseConfig.getFirestore(), "Firebase Firestore connection must not be null.");
    }

    @Test
    public void testFirestoreClubs() {
        ClubDAO dao = new ClubDAO();
        Club testClub = new Club("Test Club FC", "Pune", "President", "test@club.org", "9876543210", "2026", "Test Club", "Approved", "Manage");
        boolean saved = dao.saveClub(testClub);
        Assertions.assertTrue(saved, "Club should be saved to Firestore.");

        Club fetched = dao.findByName("Test Club FC");
        Assertions.assertNotNull(fetched, "Club should be retrieved from Firestore.");
        Assertions.assertEquals("Test Club FC", fetched.getClubName());

        dao.deleteClub("Test Club FC");
    }

    @Test
    public void testFirestorePlayers() {
        PlayerDAO dao = new PlayerDAO();
        Playermodel pm = new Playermodel("Test Player", "24", "Male", "Pune Warriors FC", "Active", "View");
        pm.setEmail("testplayer@test.com");
        pm.setFirebaseUid("test_uid_123");
        boolean saved = dao.savePlayer(pm);
        Assertions.assertTrue(saved, "Player should be saved to Firestore.");

        Playermodel fetched = dao.getPlayerByEmail("testplayer@test.com");
        Assertions.assertNotNull(fetched, "Player should be fetched by email from Firestore.");

        dao.deletePlayer("test_uid_123");
    }
}
