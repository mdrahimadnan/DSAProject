package com.sportsanalytics.utils;

import com.sportsanalytics.database.DatabaseManager;
import com.sportsanalytics.model.*;
import com.sportsanalytics.service.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility to preload sample data (Athletes, Teams, Matches, Tournaments) for immediate DSA demonstration.
 * Now checks if the database already has data before inserting — prevents duplicates on restarts.
 */
public class SampleData {

    public static void loadSampleData(AthleteService athleteService, TeamService teamService, TournamentService tournamentService) {
        
        // Check if the database already has data. If yes, skip sample loading.
        DatabaseManager db = DatabaseManager.getInstance();
        if (!db.isTableEmpty("athletes")) {
            System.out.println("[SampleData] Database already contains data. Skipping sample data insertion.");
            return;
        }

        System.out.println("[SampleData] Database is empty. Loading sample data into database...");

        // 1. Preload 15 Athletes
        athleteService.addAthlete(new Athlete(101, "LeBron James", 38, "Basketball", 96.5, 48, 95.0, new int[]{85, 88, 92, 90, 96, 94, 98, 99}));
        athleteService.addAthlete(new Athlete(102, "Stephen Curry", 35, "Basketball", 95.2, 44, 90.0, new int[]{80, 89, 91, 93, 95, 92, 97, 98}));
        athleteService.addAthlete(new Athlete(103, "Kevin Durant", 34, "Basketball", 94.0, 38, 88.0, new int[]{78, 85, 89, 92, 90, 94, 93, 95}));
        athleteService.addAthlete(new Athlete(104, "Lionel Messi", 36, "Soccer", 97.8, 52, 98.0, new int[]{90, 92, 95, 98, 97, 99, 96, 100}));
        athleteService.addAthlete(new Athlete(105, "Cristiano Ronaldo", 38, "Soccer", 93.5, 50, 92.0, new int[]{88, 89, 90, 92, 94, 91, 93, 95}));
        athleteService.addAthlete(new Athlete(106, "Kylian Mbappe", 24, "Soccer", 92.0, 30, 85.0, new int[]{70, 78, 82, 85, 89, 92, 90, 94}));
        athleteService.addAthlete(new Athlete(107, "Roger Federer", 41, "Tennis", 91.0, 42, 75.0, new int[]{85, 87, 88, 89, 91, 90, 92, 93}));
        athleteService.addAthlete(new Athlete(108, "Rafael Nadal", 37, "Tennis", 92.5, 46, 80.0, new int[]{82, 85, 89, 91, 93, 90, 94, 95}));
        athleteService.addAthlete(new Athlete(109, "Novak Djokovic", 36, "Tennis", 96.0, 49, 92.0, new int[]{86, 88, 91, 93, 95, 97, 96, 98}));
        athleteService.addAthlete(new Athlete(110, "Serena Williams", 41, "Tennis", 90.0, 35, 70.0, new int[]{80, 83, 85, 87, 89, 91, 88, 92}));
        athleteService.addAthlete(new Athlete(111, "Michael Phelps", 38, "Swimming", 98.5, 55, 99.0, new int[]{92, 95, 96, 98, 99, 100, 97, 99}));
        athleteService.addAthlete(new Athlete(112, "Usain Bolt", 36, "Athletics", 97.2, 50, 95.0, new int[]{91, 94, 96, 97, 98, 99, 98, 100}));
        athleteService.addAthlete(new Athlete(113, "Simone Biles", 26, "Gymnastics", 96.8, 32, 85.0, new int[]{88, 91, 94, 96, 97, 98, 96, 99}));
        athleteService.addAthlete(new Athlete(114, "Virat Kohli", 34, "Cricket", 91.8, 28, 78.0, new int[]{70, 75, 82, 88, 90, 92, 89, 93}));
        athleteService.addAthlete(new Athlete(115, "Lewis Hamilton", 38, "Racing", 93.0, 40, 88.0, new int[]{84, 87, 89, 91, 93, 92, 94, 95}));

        // 2. Preload 5 Teams
        teamService.createTeam(new Team(1, "Golden Eagles"));
        teamService.createTeam(new Team(2, "Blue Waves"));
        teamService.createTeam(new Team(3, "Red Bulls"));
        teamService.createTeam(new Team(4, "Green Giants"));
        teamService.createTeam(new Team(5, "Silver Stars"));

        // Assign Athletes to Teams (Rosters)
        // Golden Eagles: 101, 102, 103
        teamService.addAthleteToTeam(1, 101, athleteService);
        teamService.addAthleteToTeam(1, 102, athleteService);
        teamService.addAthleteToTeam(1, 103, athleteService);

        // Blue Waves: 104, 105, 106
        teamService.addAthleteToTeam(2, 104, athleteService);
        teamService.addAthleteToTeam(2, 105, athleteService);
        teamService.addAthleteToTeam(2, 106, athleteService);

        // Red Bulls: 107, 108, 109
        teamService.addAthleteToTeam(3, 107, athleteService);
        teamService.addAthleteToTeam(3, 108, athleteService);
        teamService.addAthleteToTeam(3, 109, athleteService);

        // Green Giants: 110, 113, 114
        teamService.addAthleteToTeam(4, 110, athleteService);
        teamService.addAthleteToTeam(4, 113, athleteService);
        teamService.addAthleteToTeam(4, 114, athleteService);

        // Silver Stars: 111, 112, 115
        teamService.addAthleteToTeam(5, 111, athleteService);
        teamService.addAthleteToTeam(5, 112, athleteService);
        teamService.addAthleteToTeam(5, 115, athleteService);

        // 3. Preload 20 Matches (with staggered start and end times to demo Activity Selection)
        // Parameters: matchId, team1Id, team2Id, score1, score2, winnerId, startTime, endTime
        tournamentService.addMatch(new Match(1, 1, 2, 85, 80, 1, 9, 11));  // 9:00 - 11:00
        tournamentService.addMatch(new Match(2, 3, 4, 70, 72, 4, 10, 12)); // 10:00 - 12:00
        tournamentService.addMatch(new Match(3, 2, 5, 90, 88, 2, 11, 13)); // 11:00 - 13:00
        tournamentService.addMatch(new Match(4, 1, 3, 65, 70, 3, 13, 14)); // 13:00 - 14:00 (1h duration)
        tournamentService.addMatch(new Match(5, 4, 5, 80, 80, -1, 14, 16)); // 14:00 - 16:00
        tournamentService.addMatch(new Match(6, 1, 4, 92, 88, 1, 15, 17)); // 15:00 - 17:00
        tournamentService.addMatch(new Match(7, 2, 3, 75, 78, 3, 9, 10));  // 9:00 - 10:00 (1h duration)
        tournamentService.addMatch(new Match(8, 5, 1, 88, 90, 1, 12, 14)); // 12:00 - 14:00
        tournamentService.addMatch(new Match(9, 2, 4, 82, 85, 4, 16, 18)); // 16:00 - 18:00
        tournamentService.addMatch(new Match(10, 3, 5, 95, 92, 3, 17, 19)); // 17:00 - 19:00

        tournamentService.addMatch(new Match(11, 1, 2, 80, 85, 2, 8, 10));  // Day 2 schedule
        tournamentService.addMatch(new Match(12, 3, 4, 76, 74, 3, 10, 11)); // 10:00 - 11:00
        tournamentService.addMatch(new Match(13, 2, 5, 92, 94, 5, 11, 12)); // 11:00 - 12:00
        tournamentService.addMatch(new Match(14, 1, 3, 85, 89, 3, 13, 15)); // 13:00 - 15:00
        tournamentService.addMatch(new Match(15, 4, 5, 82, 80, 4, 15, 16)); // 15:00 - 16:00
        tournamentService.addMatch(new Match(16, 1, 4, 88, 86, 1, 16, 17)); // 16:00 - 17:00
        tournamentService.addMatch(new Match(17, 2, 3, 70, 75, 3, 14, 15)); // 14:00 - 15:00
        tournamentService.addMatch(new Match(18, 5, 1, 91, 93, 1, 18, 20)); // 18:00 - 20:00
        tournamentService.addMatch(new Match(19, 2, 4, 79, 81, 4, 19, 21)); // 19:00 - 21:00
        tournamentService.addMatch(new Match(20, 3, 5, 90, 85, 3, 20, 22)); // 20:00 - 22:00

        // 4. Preload 1 Tournament and add matches to it
        Tournament tournament = new Tournament(1, "Championship Series 2026");
        tournamentService.createTournament(tournament);
        for (int i = 1; i <= 20; i++) {
            tournamentService.addMatchToTournament(1, i);
        }

        // 5. Preload Match Dependencies in the Tournament DAG
        // E.g., Match 1 and Match 2 are qualifiers.
        // Match 3 depends on Match 1 and 2 (e.g., winner of Match 1 plays winner of Match 2).
        // Let's create a beautiful dependency chain:
        // 1 -> 3
        // 2 -> 3
        // 3 -> 6
        // 4 -> 6
        // 5 -> 7
        // 6 -> 10
        // 7 -> 10
        tournamentService.addMatchDependency(1, 3);
        tournamentService.addMatchDependency(2, 3);
        tournamentService.addMatchDependency(3, 6);
        tournamentService.addMatchDependency(4, 6);
        tournamentService.addMatchDependency(5, 7);
        tournamentService.addMatchDependency(6, 10);
        tournamentService.addMatchDependency(7, 10);

        System.out.println("[SampleData] Sample data loaded and persisted to database successfully!");
    }
}
