# Existing architecture and upgrade plan

## Current system

The application is an existing Maven/Java 17 JavaFX project under
`com.footballmanager`. It already has `config`, `model`, `dao`, `controller`,
`util`, and `view` packages. It contains 86 original Java source files and uses
Firebase Authentication REST calls plus the Firebase Admin SDK/Cloud Firestore.

Existing functionality retained by the upgrade:

- `Login` and `SignUp` own the current authentication entry flow.
- `FirebaseConfig` initializes one Firebase app and supplies the shared
  `Firestore` instance through `FirestoreClient`.
- Firestore DAOs already cover associations, clubs, players, coaches, teams,
  tournaments, matches, attendance, performance, payments, notifications,
  locations, users, and audit logs.
- The Association, Club Admin, Coach, and Player views are connected by callback
  navigation methods in `Login`.
- Club, tournament, player, coach, attendance, performance, profile, and
  notification screens are reused rather than duplicated.

## Findings

- Collection names are inconsistent: `users` is lower-case while most existing
  collections use title-case names such as `Clubs`, `Players`, and `Tournaments`.
- Several views mix layout, navigation, data loading, and interaction logic.
- Most DAO methods block while waiting on Firestore; callers must keep those
  operations off the JavaFX Application Thread.
- There was no central authenticated session or role-aware navigation boundary.
- Dashboard styling was predominantly large inline CSS strings and had no shared
  component library.
- The Firebase REST authentication response was logged in full, which could
  expose an ID token. Response bodies are no longer printed.
- A service-account JSON is currently tracked in resources. New deployments
  should set `FIREBASE_CREDENTIALS_PATH`, remove the tracked file, and rotate that
  credential. The classpath fallback remains temporarily for compatibility.

## First implementation slice

Phase 1 introduces `SessionManager`, `NavigationManager`, `AuthService`, global
CSS, and reusable sidebar/stat/loading/status components. Login now verifies the
selected role against the persisted Firestore role and refuses an incomplete
profile instead of trusting a role chosen in the UI.

The Association dashboard now uses an explicit controller/service/read-DAO path,
loads asynchronously, and displays eight metrics, five charts, searchable club
requests, loading/error states, status badges, profile context, and connected
quick actions.

## Compatible Firestore schema

The long-term canonical collection names are lower camel-case. Existing
title-case collections remain readable during incremental migration; renaming a
collection in place is not supported by Firestore, so data should be copied and
validated module by module before DAOs switch names.

| Collection | Key relationships and fields |
| --- | --- |
| `users/{uid}` | `name`, `email`, `role`, `clubId`, `playerId`, `coachId`, `status`, `createdAt` |
| `associations/{associationId}` | `name`, contact fields, `status`, `createdAt` |
| `clubs/{clubId}` | `associationId`, `adminUserId`, contact/ground fields, `affiliationStatus`, `renewalDate`, `createdAt` |
| `players/{playerId}` | `userId`, `clubId`, `teamId`, profile/cricket fields, `registrationStatus`, `membershipStatus`, `createdAt` |
| `coaches/{coachId}` | `userId`, `clubId`, `teamIds`, qualification/specialization fields, `status`, `createdAt` |
| `memberships/{membershipId}` | `clubId`, `playerId`, type, dates, status, `paymentStatus` |
| `teams/{teamId}` | `clubId`, `coachId`, `playerIds`, captain IDs, category/type |
| `tournaments/{tournamentId}` | `associationId`, dates, type/category, fee, capacity, venue/team IDs, rules, status |
| `matches/{matchId}` | `tournamentId`, team/venue IDs, date/time, toss, status, winner, result |
| `matchInnings/{inningsId}` | `matchId`, `teamId`, runs, wickets, overs |
| `battingScores/{scoreId}` | `matchId`, `inningsId`, `playerId`, batting figures |
| `bowlingFigures/{figureId}` | `matchId`, `inningsId`, `playerId`, bowling figures |
| `attendance/{attendanceId}` | `clubId`, `teamId`, `playerId`, date, state, reason |
| `trainingSessions/{sessionId}` | `clubId`, `teamId`, coach/date/time/location/focus fields |
| `performances/{performanceId}` | `matchId`, `playerId`, batting/bowling/fielding aggregates |
| `payments/{paymentId}` | `clubId`, `playerId`, fee type, amount, status, date, reference |
| `grounds/{groundId}` | association/club IDs, address/capacity/availability fields |
| `notifications/{notificationId}` | `userId`, `role`, `clubId`, title/message/type, `isRead`, `createdAt` |
| `announcements/{announcementId}` | author/target IDs, publish/expiry dates, content |
| `transfers/{transferId}` | `playerId`, source/target club IDs, player/club/association statuses |
| `fitnessRecords/{fitnessId}` | `playerId`, date, fitness metrics, injury/availability/notes |
| `equipment/{equipmentId}` | `clubId`, item, quantities, damaged/assigned counts |

All new records should use Firestore timestamps for `createdAt`/`updatedAt` and
document IDs for relationships. DAO migration must preserve dual-read
compatibility until every existing title-case collection has been copied and
validated.

## Sequential work remaining

1. Complete Association club/tournament workflows, approvals, venues, fixtures,
   points, discipline, transfers, notices, and reports.
2. Upgrade Club Admin membership, teams, staff, fees, players, trials, squads,
   bookings, inventory, finance, and announcements.
3. Upgrade Coach attendance, sessions/calendar, performance, fitness, skills,
   feedback, selection, strategy, and comparisons.
4. Upgrade Player profile/status/membership, tournaments, schedule, attendance,
   training, availability, statistics, awards, feedback, fitness, and transfers.
5. Complete central match, innings, score, result, fixture, playing-XI, and
   points-table persistence.
