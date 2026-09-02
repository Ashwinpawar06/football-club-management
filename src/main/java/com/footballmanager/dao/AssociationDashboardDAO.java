package com.footballmanager.dao;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.footballmanager.model.AssociationDashboardSnapshot;
import com.footballmanager.model.Club;
import com.footballmanager.model.Coach;
import com.footballmanager.model.Match;
import com.footballmanager.model.Payment;
import com.footballmanager.model.Playermodel;
import com.footballmanager.model.Tournament;
import com.google.cloud.Timestamp;
import com.google.cloud.firestore.QueryDocumentSnapshot;

/** Read model for the Association dashboard, backed by existing Firestore collections. */
public class AssociationDashboardDAO extends BaseDAO {

    private static final DateTimeFormatter MONTH_LABEL = DateTimeFormatter.ofPattern("MMM", Locale.ENGLISH);

    private final ClubDAO clubDAO = new ClubDAO();
    private final PlayerDAO playerDAO = new PlayerDAO();
    private final CoachDAO coachDAO = new CoachDAO();
    private final TournamentDAO tournamentDAO = new TournamentDAO();
    private final MatchDAO matchDAO = new MatchDAO();
    private final PaymentDAO paymentDAO = new PaymentDAO();

    public AssociationDashboardSnapshot loadSnapshot() {
        List<Club> clubs = clubDAO.findAll();
        List<Playermodel> players = playerDAO.getPlayers();
        List<Coach> coaches = coachDAO.findAll();
        List<Tournament> tournaments = tournamentDAO.findAll();
        List<Match> matches = matchDAO.findAll();
        List<Payment> payments = paymentDAO.findAll();

        int activeTournaments = (int) tournaments.stream()
                .filter(t -> statusIs(t.getStatus(), "ACTIVE", "ONGOING"))
                .count();
        int upcomingMatches = (int) matches.stream()
                .filter(match -> statusIs(match.getStatus(), "SCHEDULED", "UPCOMING"))
                .count();
        int completedMatches = (int) matches.stream()
                .filter(match -> statusIs(match.getStatus(), "COMPLETED"))
                .count();
        int pendingApprovals = (int) clubs.stream()
                .filter(club -> statusIs(club.getStatus(), "PENDING"))
                .count()
                + (int) players.stream()
                        .filter(player -> statusIs(player.getRequestStatus(), "PENDING"))
                        .count();

        BigDecimal revenue = payments.stream()
                .filter(payment -> statusIs(payment.getStatus(), "PAID"))
                .map(Payment::getAmount)
                .filter(amount -> amount != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<Club> recentRequests = clubs.stream()
                .filter(club -> statusIs(club.getStatus(), "PENDING"))
                .limit(8)
                .toList();
        if (recentRequests.isEmpty()) {
            recentRequests = clubs.stream().limit(8).toList();
        }

        return new AssociationDashboardSnapshot(
                clubs.size(),
                players.size(),
                coaches.size(),
                activeTournaments,
                upcomingMatches,
                completedMatches,
                pendingApprovals,
                revenue,
                recentRequests,
                countPlayersByClub(players),
                countTournamentParticipation(tournaments),
                loadMonthlyCounts("Players", "createdAt", "registrationDate"),
                loadMonthlyCounts("Clubs", "createdAt", "registrationDate", "affiliationDate"),
                revenueByMonth(payments));
    }

    private Map<String, Integer> countPlayersByClub(List<Playermodel> players) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        players.stream()
                .map(Playermodel::getClubName)
                .filter(name -> name != null && !name.isBlank())
                .forEach(name -> counts.merge(name.trim(), 1, Integer::sum));
        return limitTopEntries(counts, 8);
    }

    private Map<String, Integer> countTournamentParticipation(List<Tournament> tournaments) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (Tournament tournament : tournaments) {
            String name = tournament.getName();
            if (name == null || name.isBlank()) {
                name = tournament.getTournament();
            }
            if (name == null || name.isBlank()) {
                continue;
            }
            String teams = tournament.getTeams();
            int participants = teams == null || teams.isBlank()
                    ? 0
                    : (int) java.util.Arrays.stream(teams.split("[,;]"))
                            .filter(team -> !team.isBlank())
                            .count();
            counts.put(name, participants);
        }
        return limitTopEntries(counts, 8);
    }

    private Map<String, Integer> loadMonthlyCounts(String collection, String... dateFields) {
        Map<YearMonth, Integer> counts = createMonthBuckets();
        try {
            for (QueryDocumentSnapshot document : getFirestore().collection(collection).get().get().getDocuments()) {
                YearMonth month = null;
                for (String field : dateFields) {
                    month = toYearMonth(document.get(field));
                    if (month != null) {
                        break;
                    }
                }
                if (month != null && counts.containsKey(month)) {
                    counts.merge(month, 1, Integer::sum);
                }
            }
        } catch (Exception e) {
            logger.error("Unable to load monthly dashboard data from {}", collection, e);
        }
        return labelMonthBuckets(counts);
    }

    private Map<String, BigDecimal> revenueByMonth(List<Payment> payments) {
        Map<YearMonth, BigDecimal> totals = new LinkedHashMap<>();
        YearMonth current = YearMonth.now().minusMonths(5);
        for (int i = 0; i < 6; i++) {
            totals.put(current.plusMonths(i), BigDecimal.ZERO);
        }
        for (Payment payment : payments) {
            if (!statusIs(payment.getStatus(), "PAID") || payment.getPaymentDate() == null || payment.getAmount() == null) {
                continue;
            }
            YearMonth month = YearMonth.from(payment.getPaymentDate());
            if (totals.containsKey(month)) {
                totals.merge(month, payment.getAmount(), BigDecimal::add);
            }
        }
        Map<String, BigDecimal> labelled = new LinkedHashMap<>();
        totals.forEach((month, total) -> labelled.put(month.format(MONTH_LABEL), total));
        return labelled;
    }

    private Map<YearMonth, Integer> createMonthBuckets() {
        Map<YearMonth, Integer> buckets = new LinkedHashMap<>();
        YearMonth current = YearMonth.now().minusMonths(5);
        for (int i = 0; i < 6; i++) {
            buckets.put(current.plusMonths(i), 0);
        }
        return buckets;
    }

    private Map<String, Integer> labelMonthBuckets(Map<YearMonth, Integer> buckets) {
        Map<String, Integer> labelled = new LinkedHashMap<>();
        buckets.forEach((month, count) -> labelled.put(month.format(MONTH_LABEL), count));
        return labelled;
    }

    private YearMonth toYearMonth(Object value) {
        if (value instanceof Timestamp timestamp) {
            Instant instant = Instant.ofEpochSecond(timestamp.getSeconds(), timestamp.getNanos());
            return YearMonth.from(instant.atZone(ZoneId.systemDefault()));
        }
        if (value instanceof java.util.Date date) {
            return YearMonth.from(date.toInstant().atZone(ZoneId.systemDefault()));
        }
        if (value instanceof String text && !text.isBlank()) {
            for (DateTimeFormatter formatter : List.of(
                    DateTimeFormatter.ISO_LOCAL_DATE_TIME,
                    DateTimeFormatter.ISO_LOCAL_DATE,
                    DateTimeFormatter.ofPattern("dd-MM-yyyy"),
                    DateTimeFormatter.ofPattern("dd/MM/yyyy"))) {
                try {
                    if (formatter == DateTimeFormatter.ISO_LOCAL_DATE_TIME) {
                        return YearMonth.from(LocalDateTime.parse(text, formatter));
                    }
                    return YearMonth.from(LocalDate.parse(text, formatter));
                } catch (DateTimeParseException ignored) {
                    // Try the next supported persisted date format.
                }
            }
        }
        return null;
    }

    private boolean statusIs(String actual, String... expected) {
        if (actual == null) {
            return false;
        }
        for (String value : expected) {
            if (value.equalsIgnoreCase(actual.trim())) {
                return true;
            }
        }
        return false;
    }

    private Map<String, Integer> limitTopEntries(Map<String, Integer> source, int limit) {
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(source.entrySet());
        sorted.sort(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                .thenComparing(Map.Entry.comparingByKey()));
        Map<String, Integer> result = new LinkedHashMap<>();
        sorted.stream().limit(limit).forEach(entry -> result.put(entry.getKey(), entry.getValue()));
        return result;
    }
}
