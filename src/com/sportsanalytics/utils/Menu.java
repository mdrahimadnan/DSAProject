package com.sportsanalytics.utils;

import com.sportsanalytics.model.*;
import com.sportsanalytics.service.AnalyticsService;
import com.sportsanalytics.service.TeamService;
import java.util.List;

/**
 * Utility class to print CLI menus and tabular data in a clean, professional format.
 */
public class Menu {

    public static void printBanner() {
        System.out.println("==================================================================================");
        System.out.println("     SPORTS ANALYTICS - ATHLETE PERFORMANCE & TOURNAMENT MANAGEMENT SYSTEM       ");
        System.out.println("==================================================================================");
    }

    public static void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Athlete Management (BST & AVL Indexed)");
        System.out.println("2. Team Management (Roster Building)");
        System.out.println("3. Tournament & Match Management");
        System.out.println("4. Range Queries & Cumulative Score Analytics (Segment & Fenwick Trees)");
        System.out.println("5. Sorting & Rankings Demonstrations (Merge, Quick, Heap, Counting, Radix)");
        System.out.println("6. Venue Routing & Graph Algorithms (Dijkstra, Bellman-Ford, Floyd-Warshall, MST)");
        System.out.println("7. Dynamic Programming & Greedy Optimizations (Knapsack, LIS, Activity Selection)");
        System.out.println("0. Exit System");
    }

    public static void printAthleteMenu() {
        System.out.println("\n--- ATHLETE MANAGEMENT ---");
        System.out.println("1. Add New Athlete Profile");
        System.out.println("2. Search Athlete (BST Index Lookup)");
        System.out.println("3. Search Athlete (AVL Tree balanced Lookup)");
        System.out.println("4. Update Athlete Profile");
        System.out.println("5. Delete Athlete Profile");
        System.out.println("6. List All Athletes (Sorted by ID via AVL Traversal)");
        System.out.println("0. Back to Main Menu");
    }

    public static void printTeamMenu() {
        System.out.println("\n--- TEAM MANAGEMENT ---");
        System.out.println("1. Create New Team");
        System.out.println("2. Add Athlete to Team Roster");
        System.out.println("3. Remove Athlete from Team Roster");
        System.out.println("4. List All Teams");
        System.out.println("5. View Team Roster Details");
        System.out.println("0. Back to Main Menu");
    }

    public static void printTournamentMenu() {
        System.out.println("\n--- TOURNAMENT & MATCH MANAGEMENT ---");
        System.out.println("1. Create Tournament");
        System.out.println("2. Add Match to System");
        System.out.println("3. Add Match to Tournament");
        System.out.println("4. Log Match Result (Auto-Updates Win/Loss Stats)");
        System.out.println("5. List Tournaments & Associated Matches");
        System.out.println("6. View Directed Match Scheduling Dependencies");
        System.out.println("7. Compute Topological Scheduling Order (Detects Cycles)");
        System.out.println("0. Back to Main Menu");
    }

    public static void printAnalyticsMenu() {
        System.out.println("\n--- SEGMENT & FENWICK TREE ANALYTICS ---");
        System.out.println("1. Query Peak Performance in Match Range (Segment Tree Range Max Query)");
        System.out.println("2. Query Sum of Scores in Match Range (Segment Tree Range Sum Query)");
        System.out.println("3. Query Cumulative Performance Sum up to Match index (Fenwick Tree Prefix Sum)");
        System.out.println("4. Update Historical Match Score (Auto-updates trees)");
        System.out.println("0. Back to Main Menu");
    }

    public static void printSortingMenu() {
        System.out.println("\n--- SORTING & RANKINGS DEMONSTRATIONS ---");
        System.out.println("1. Rank Athletes by Overall Rating (Merge Sort - Descending)");
        System.out.println("2. Rank Athletes by Wins (Quick Sort - Descending)");
        System.out.println("3. Rank Athletes by Overall Rating (Heap Sort - Ascending)");
        System.out.println("4. Rank Athletes by Age (Counting Sort - Ascending)");
        System.out.println("5. Sort Athletes by unique ID (Radix Sort - Ascending)");
        System.out.println("0. Back to Main Menu");
    }

    public static void printGraphMenu() {
        System.out.println("\n--- VENUE ROUTING & GRAPH ALGORITHMS ---");
        System.out.println("1. Dijkstra: Find Shortest Travel Routes from a Venue to all others");
        System.out.println("2. Bellman-Ford: Detect negative cycles / compute distances with negative bounds");
        System.out.println("3. Floyd-Warshall: All-Pairs Shortest Path Matrix between all Venues");
        System.out.println("4. BFS Path: Find path progression from Start Venue to End Venue");
        System.out.println("5. DFS Check: Detect travel loops or scheduling cycles in the network");
        System.out.println("6. Kruskal's MST: Form optimal training network spanning all venues");
        System.out.println("0. Back to Main Menu");
    }

    public static void printDpGreedyMenu() {
        System.out.println("\n--- DP & GREEDY OPTIMIZATIONS ---");
        System.out.println("1. Activity Selection: Schedule maximum non-overlapping matches on a single court");
        System.out.println("2. Fractional Knapsack: Allocate training budget resources to maximize benefit");
        System.out.println("3. 0/1 Knapsack: Optimize team roster selection within a salary budget cap");
        System.out.println("4. LIS: Find longest increasing subsequence of improvement in athlete scores");
        System.out.println("0. Back to Main Menu");
    }

    public static void printAthleteTable(List<Athlete> athletes) {
        if (athletes == null || athletes.isEmpty()) {
            System.out.println("No athletes found.");
            return;
        }
        System.out.println("+-----+----------------------+-------+-----------------+--------+------+------------+");
        System.out.println("| ID  | Name                 | Age   | Sport           | Score  | Wins | Salary ($) |");
        System.out.println("+-----+----------------------+-------+-----------------+--------+------+------------+");
        for (Athlete a : athletes) {
            System.out.printf("| %-3d | %-20s | %-5d | %-15s | %-6.2f | %-4d | %-10.2f |\n",
                    a.getId(), a.getName(), a.getAge(), a.getSport(), a.getScore(), a.getWins(), a.getSalary());
        }
        System.out.println("+-----+----------------------+-------+-----------------+--------+------+------------+");
    }

    public static void printTeamTable(List<Team> teams) {
        if (teams == null || teams.isEmpty()) {
            System.out.println("No teams found.");
            return;
        }
        System.out.println("+----+---------------------------+----------------+------+--------+");
        System.out.println("| ID | Team Name                 | Roster Count   | Wins | Losses |");
        System.out.println("+----+---------------------------+----------------+------+--------+");
        for (Team t : teams) {
            System.out.printf("| %-2d | %-25s | %-14d | %-4d | %-6d |\n",
                    t.getId(), t.getName(), t.getAthleteIds().size(), t.getWins(), t.getLosses());
        }
        System.out.println("+----+---------------------------+----------------+------+--------+");
    }

    public static void printMatchTable(List<Match> matches, TeamService teamService) {
        if (matches == null || matches.isEmpty()) {
            System.out.println("No matches scheduled.");
            return;
        }
        System.out.println("+-----+----------------------+----------------------+-------+-------+--------------------+-----------+");
        System.out.println("| ID  | Team 1               | Team 2               | Scr 1 | Scr 2 | Winner             | Time Slot |");
        System.out.println("+-----+----------------------+----------------------+-------+-------+--------------------+-----------+");
        for (Match m : matches) {
            Team t1 = teamService.getTeamById(m.getTeam1Id());
            Team t2 = teamService.getTeamById(m.getTeam2Id());
            String t1Name = t1 != null ? t1.getName() : "Team " + m.getTeam1Id();
            String t2Name = t2 != null ? t2.getName() : "Team " + m.getTeam2Id();

            String winnerStr = "Draw / TBD";
            if (m.getWinnerId() != -1) {
                Team winner = teamService.getTeamById(m.getWinnerId());
                winnerStr = winner != null ? winner.getName() : "Team " + m.getWinnerId();
            }

            System.out.printf("| %-3d | %-20s | %-20s | %-5d | %-5d | %-18s | %02d:00-%02d:00 |\n",
                    m.getMatchId(), t1Name, t2Name, m.getScore1(), m.getScore2(), winnerStr, m.getStartTime(), m.getEndTime());
        }
        System.out.println("+-----+----------------------+----------------------+-------+-------+--------------------+-----------+");
    }

    public static void printTournamentTable(List<Tournament> tournaments) {
        if (tournaments == null || tournaments.isEmpty()) {
            System.out.println("No tournaments registered.");
            return;
        }
        System.out.println("+----+---------------------------+---------------+");
        System.out.println("| ID | Tournament Name           | Match Count   |");
        System.out.println("+----+---------------------------+---------------+");
        for (Tournament t : tournaments) {
            System.out.printf("| %-2d | %-25s | %-13d |\n",
                    t.getId(), t.getName(), t.getMatchIds().size());
        }
        System.out.println("+----+---------------------------+---------------+");
    }

    public static void printVenueDistanceMatrix(double[][] matrix, int[] vertexIds, AnalyticsService analyticsService) {
        int n = vertexIds.length;
        System.out.println("\nAll-Pairs Shortest Paths (Floyd-Warshall Distance Matrix in km):");
        
        // Print header
        System.out.print("      ");
        for (int id : vertexIds) {
            System.out.printf(" V%-4d", id);
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.printf("V%-4d ", vertexIds[i]);
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == Double.MAX_VALUE) {
                    System.out.print("  INF ");
                } else {
                    System.out.printf("%5.1f ", matrix[i][j]);
                }
            }
            System.out.println();
        }

        System.out.println("\nVenue Legend:");
        for (int id : vertexIds) {
            System.out.printf("V%-2d: %s\n", id, analyticsService.getVenueName(id));
        }
    }
}
