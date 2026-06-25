package com.sportsanalytics;

import com.sportsanalytics.algorithms.*;
import com.sportsanalytics.database.DatabaseManager;
import com.sportsanalytics.datastructures.Graph;
import com.sportsanalytics.model.*;
import com.sportsanalytics.service.*;
import com.sportsanalytics.utils.*;
import java.util.*;

/**
 * Entry point and main CLI application runner.
 */
public class Main {
    private static final AthleteService athleteService = new AthleteService();
    private static final TeamService teamService = new TeamService();
    private static final TournamentService tournamentService = new TournamentService();
    private static final AnalyticsService analyticsService = new AnalyticsService();

    public static void main(String[] args) {
        // ============================
        // DATABASE INITIALIZATION
        // ============================
        // Step 1: Connect to PostgreSQL and create tables if they don't exist
        DatabaseManager dbManager = DatabaseManager.getInstance();
        dbManager.initializeDatabase();

        // Step 2: Initialize DAOs in each service
        athleteService.initDAO();
        teamService.initDAO();
        tournamentService.initDAO();

        // Step 3: Load existing data from database into in-memory structures (BST, AVL, lists, graph)
        athleteService.loadFromDatabase();
        teamService.loadFromDatabase();
        tournamentService.loadFromDatabase();

        // Step 4: Seed sample data ONLY if the database is empty (first run)
        SampleData.loadSampleData(athleteService, teamService, tournamentService);

        Menu.printBanner();
        boolean running = true;

        while (running) {
            Menu.printMainMenu();
            int choice = InputHelper.readInt("Enter your choice: ", 0, 7);
            switch (choice) {
                case 1:
                    handleAthleteManagement();
                    break;
                case 2:
                    handleTeamManagement();
                    break;
                case 3:
                    handleTournamentManagement();
                    break;
                case 4:
                    handleTreeAnalytics();
                    break;
                case 5:
                    handleSortingDemonstrations();
                    break;
                case 6:
                    handleGraphAlgorithms();
                    break;
                case 7:
                    handleOptimizationAlgorithms();
                    break;
                case 0:
                    running = false;
                    System.out.println("\nThank you for using SportsAnalytics System. Goodbye!");
                    // Close database connection cleanly
                    dbManager.closeConnection();
                    break;
            }
        }
    }

    // ==========================================
    // MODULE 1: ATHLETE MANAGEMENT
    // ==========================================
    private static void handleAthleteManagement() {
        boolean back = false;
        while (!back) {
            Menu.printAthleteMenu();
            int choice = InputHelper.readInt("Enter choice (0-6): ", 0, 6);
            switch (choice) {
                case 1: {
                    System.out.println("\n--- Add New Athlete ---");
                    int id = InputHelper.readInt("Enter Unique ID (Integer): ");
                    if (athleteService.searchAVL(id) != null) {
                        System.out.println("Error: Athlete with ID " + id + " already exists!");
                        break;
                    }
                    String name = InputHelper.readString("Enter Name: ");
                    int age = InputHelper.readInt("Enter Age: ", 10, 100);
                    String sport = InputHelper.readString("Enter Sport: ");
                    double score = InputHelper.readDouble("Enter Rating/Score (0.0-100.0): ", 0.0, 100.0);
                    int wins = InputHelper.readInt("Enter Total Wins: ", 0, 10000);
                    double salary = InputHelper.readDouble("Enter Salary/Cost ($): ", 0.0, 10000000.0);
                    int[] performances = InputHelper.readIntArray("Enter recent game scores (e.g. 80 85 90): ");
                    
                    Athlete a = new Athlete(id, name, age, sport, score, wins, salary, performances);
                    if (athleteService.addAthlete(a)) {
                        System.out.println("Athlete profile successfully added and indexed!");
                    } else {
                        System.out.println("Failed to add athlete.");
                    }
                    break;
                }
                case 2: {
                    System.out.println("\n--- Search Athlete (BST Index Lookup) ---");
                    int id = InputHelper.readInt("Enter Athlete ID to search: ");
                    long start = System.nanoTime();
                    Athlete a = athleteService.searchBST(id);
                    long end = System.nanoTime();
                    if (a != null) {
                        System.out.println("Found! " + a);
                    } else {
                        System.out.println("Athlete not found in BST.");
                    }
                    System.out.printf("BST Query Time: %d nanoseconds.\n", (end - start));
                    break;
                }
                case 3: {
                    System.out.println("\n--- Search Athlete (AVL Tree balanced Lookup) ---");
                    int id = InputHelper.readInt("Enter Athlete ID to search: ");
                    long start = System.nanoTime();
                    Athlete a = athleteService.searchAVL(id);
                    long end = System.nanoTime();
                    if (a != null) {
                        System.out.println("Found! " + a);
                    } else {
                        System.out.println("Athlete not found in AVL.");
                    }
                    System.out.printf("AVL Query Time: %d nanoseconds.\n", (end - start));
                    break;
                }
                case 4: {
                    System.out.println("\n--- Update Athlete Profile ---");
                    int id = InputHelper.readInt("Enter Athlete ID to update: ");
                    if (athleteService.searchAVL(id) == null) {
                        System.out.println("Athlete not found.");
                        break;
                    }
                    String name = InputHelper.readString("Enter New Name: ");
                    int age = InputHelper.readInt("Enter New Age: ", 10, 100);
                    String sport = InputHelper.readString("Enter New Sport: ");
                    double score = InputHelper.readDouble("Enter New Score (0.0-100.0): ", 0.0, 100.0);
                    int wins = InputHelper.readInt("Enter New Wins: ", 0, 10000);
                    double salary = InputHelper.readDouble("Enter New Salary ($): ", 0.0, 10000000.0);
                    int[] performances = InputHelper.readIntArray("Enter new recent game scores: ");
                    if (athleteService.updateAthlete(id, name, age, sport, score, wins, salary, performances)) {
                        System.out.println("Athlete profile updated and indices rebuilt!");
                    } else {
                        System.out.println("Failed to update athlete.");
                    }
                    break;
                }
                case 5: {
                    System.out.println("\n--- Delete Athlete Profile ---");
                    int id = InputHelper.readInt("Enter Athlete ID to delete: ");
                    if (athleteService.deleteAthlete(id)) {
                        System.out.println("Athlete successfully deleted from list, BST, and AVL Tree!");
                    } else {
                        System.out.println("Athlete not found.");
                    }
                    break;
                }
                case 6: {
                    System.out.println("\n--- List All Athletes (Inorder AVL Traversal) ---");
                    Menu.printAthleteTable(athleteService.getAllAthletesSortedById());
                    break;
                }
                case 0:
                    back = true;
                    break;
            }
        }
    }

    // ==========================================
    // MODULE 2: TEAM MANAGEMENT
    // ==========================================
    private static void handleTeamManagement() {
        boolean back = false;
        while (!back) {
            Menu.printTeamMenu();
            int choice = InputHelper.readInt("Enter choice (0-5): ", 0, 5);
            switch (choice) {
                case 1: {
                    System.out.println("\n--- Create Team ---");
                    int id = InputHelper.readInt("Enter Team ID: ");
                    String name = InputHelper.readString("Enter Team Name: ");
                    if (teamService.createTeam(new Team(id, name))) {
                        System.out.println("Team created successfully!");
                    } else {
                        System.out.println("Error: Team ID already exists.");
                    }
                    break;
                }
                case 2: {
                    System.out.println("\n--- Add Athlete to Team ---");
                    int teamId = InputHelper.readInt("Enter Team ID: ");
                    int athleteId = InputHelper.readInt("Enter Athlete ID: ");
                    if (teamService.addAthleteToTeam(teamId, athleteId, athleteService)) {
                        System.out.println("Athlete successfully added to team roster!");
                    } else {
                        System.out.println("Error: Check if Team ID exists, Athlete ID exists, and Athlete is not already on another team.");
                    }
                    break;
                }
                case 3: {
                    System.out.println("\n--- Remove Athlete from Team ---");
                    int teamId = InputHelper.readInt("Enter Team ID: ");
                    int athleteId = InputHelper.readInt("Enter Athlete ID: ");
                    if (teamService.removeAthleteFromTeam(teamId, athleteId)) {
                        System.out.println("Athlete successfully removed from team roster.");
                    } else {
                        System.out.println("Error: Team ID not found or Athlete not on roster.");
                    }
                    break;
                }
                case 4: {
                    System.out.println("\n--- List Teams ---");
                    Menu.printTeamTable(teamService.getAllTeams());
                    break;
                }
                case 5: {
                    System.out.println("\n--- View Team Roster Details ---");
                    int teamId = InputHelper.readInt("Enter Team ID: ");
                    Team t = teamService.getTeamById(teamId);
                    if (t == null) {
                        System.out.println("Team not found.");
                        break;
                    }
                    System.out.println("\nTeam: " + t.getName() + " (Roster)");
                    List<Athlete> roster = new ArrayList<>();
                    for (int aId : t.getAthleteIds()) {
                        Athlete a = athleteService.searchAVL(aId);
                        if (a != null) roster.add(a);
                    }
                    Menu.printAthleteTable(roster);
                    break;
                }
                case 0:
                    back = true;
                    break;
            }
        }
    }

    // ==========================================
    // MODULE 3: TOURNAMENT & MATCH MANAGEMENT
    // ==========================================
    private static void handleTournamentManagement() {
        boolean back = false;
        while (!back) {
            Menu.printTournamentMenu();
            int choice = InputHelper.readInt("Enter choice (0-7): ", 0, 7);
            switch (choice) {
                case 1: {
                    System.out.println("\n--- Create Tournament ---");
                    int id = InputHelper.readInt("Enter Tournament ID: ");
                    String name = InputHelper.readString("Enter Tournament Name: ");
                    if (tournamentService.createTournament(new Tournament(id, name))) {
                        System.out.println("Tournament successfully registered!");
                    } else {
                        System.out.println("Error: Tournament ID already exists.");
                    }
                    break;
                }
                case 2: {
                    System.out.println("\n--- Add Match to System ---");
                    int matchId = InputHelper.readInt("Enter Match ID: ");
                    int t1Id = InputHelper.readInt("Enter Team 1 ID: ");
                    int t2Id = InputHelper.readInt("Enter Team 2 ID: ");
                    if (teamService.getTeamById(t1Id) == null || teamService.getTeamById(t2Id) == null) {
                        System.out.println("Error: Both teams must exist in the system!");
                        break;
                    }
                    int start = InputHelper.readInt("Enter Start Time (hour, 24h format): ", 0, 23);
                    int end = InputHelper.readInt("Enter End Time (hour, 24h format): ", start + 1, 24);
                    Match m = new Match(matchId, t1Id, t2Id, 0, 0, -1, start, end);
                    if (tournamentService.addMatch(m)) {
                        System.out.println("Match added successfully!");
                    } else {
                        System.out.println("Error: Match ID already exists.");
                    }
                    break;
                }
                case 3: {
                    System.out.println("\n--- Add Match to Tournament ---");
                    int tournamentId = InputHelper.readInt("Enter Tournament ID: ");
                    int matchId = InputHelper.readInt("Enter Match ID: ");
                    if (tournamentService.addMatchToTournament(tournamentId, matchId)) {
                        System.out.println("Match successfully assigned to tournament!");
                    } else {
                        System.out.println("Error: Invalid Tournament ID or Match ID.");
                    }
                    break;
                }
                case 4: {
                    System.out.println("\n--- Log Match Result ---");
                    int matchId = InputHelper.readInt("Enter Match ID: ");
                    Match m = tournamentService.getMatchById(matchId);
                    if (m == null) {
                        System.out.println("Match not found.");
                        break;
                    }
                    int scr1 = InputHelper.readInt("Enter Score for Team " + m.getTeam1Id() + ": ", 0, 500);
                    int scr2 = InputHelper.readInt("Enter Score for Team " + m.getTeam2Id() + ": ", 0, 500);
                    
                    int winnerId = -1;
                    if (scr1 > scr2) winnerId = m.getTeam1Id();
                    else if (scr2 > scr1) winnerId = m.getTeam2Id();

                    if (tournamentService.updateMatchResult(matchId, scr1, scr2, winnerId, teamService)) {
                        System.out.println("Match scores updated! Wins/Losses calculated for team rosters.");
                    } else {
                        System.out.println("Failed to update match.");
                    }
                    break;
                }
                case 5: {
                    System.out.println("\n--- List Tournaments ---");
                    List<Tournament> tournaments = tournamentService.getAllTournaments();
                    Menu.printTournamentTable(tournaments);
                    if (!tournaments.isEmpty()) {
                        int id = InputHelper.readInt("Enter Tournament ID to inspect matches (or 0 to skip): ");
                        if (id > 0) {
                            Tournament t = tournamentService.getTournamentById(id);
                            if (t != null) {
                                List<Match> tMatches = new ArrayList<>();
                                for (int mId : t.getMatchIds()) {
                                    Match m = tournamentService.getMatchById(mId);
                                    if (m != null) tMatches.add(m);
                                }
                                System.out.println("\nMatches inside " + t.getName() + ":");
                                Menu.printMatchTable(tMatches, teamService);
                            } else {
                                System.out.println("Tournament not found.");
                            }
                        }
                    }
                    break;
                }
                case 6: {
                    System.out.println("\n--- View Directed Match Scheduling Dependencies ---");
                    Graph depGraph = tournamentService.getMatchDependencyGraph();
                    System.out.println("Edges in Match Dependencies DAG (u -> v implies u must finish before v):");
                    for (int u : depGraph.getVertices()) {
                        for (Edge e : depGraph.getNeighbors(u)) {
                            System.out.printf("  Match %d -> Match %d\n", e.getSource(), e.getDestination());
                        }
                    }
                    break;
                }
                case 7: {
                    System.out.println("\n--- Compute Topological Scheduling Order ---");
                    Graph depGraph = tournamentService.getMatchDependencyGraph();
                    List<Integer> schedule = TopologicalSort.sort(depGraph);
                    if (schedule != null) {
                        System.out.println("Scheduling order is valid! No deadlocks detected.");
                        System.out.println("Optimal Match Ordering: " + schedule);
                    } else {
                        System.out.println("WARNING: Scheduling conflict detected! There is a cyclic dependency loop between matches.");
                    }
                    break;
                }
                case 0:
                    back = true;
                    break;
            }
        }
    }

    // ==========================================
    // MODULE 4: TREE ANALYTICS
    // ==========================================
    private static void handleTreeAnalytics() {
        boolean back = false;
        while (!back) {
            Menu.printAnalyticsMenu();
            int choice = InputHelper.readInt("Enter choice (0-4): ", 0, 4);
            if (choice == 0) {
                back = true;
                break;
            }

            int athleteId = InputHelper.readInt("Enter Athlete ID to analyze: ");
            Athlete athlete = athleteService.searchAVL(athleteId);
            if (athlete == null) {
                System.out.println("Athlete not found.");
                continue;
            }

            System.out.println("Selected Athlete: " + athlete.getName());
            System.out.println("Historical Match Scores: " + Arrays.toString(athlete.getPerformances()));
            int n = athlete.getPerformances().length;
            if (n == 0) {
                System.out.println("No historical performance data available.");
                continue;
            }

            switch (choice) {
                case 1: {
                    System.out.println("\n--- Range Maximum Performance (Segment Tree Query) ---");
                    System.out.printf("Valid query index range: [0, %d].\n", n - 1);
                    int start = InputHelper.readInt("Enter range start index: ", 0, n - 1);
                    int end = InputHelper.readInt("Enter range end index: ", start, n - 1);
                    int maxVal = analyticsService.queryPeakPerformance(athlete, start, end);
                    System.out.printf("Maximum score in match index [%d, %d] is: %d\n", start, end, maxVal);
                    break;
                }
                case 2: {
                    System.out.println("\n--- Range Sum of Performance (Segment Tree Query) ---");
                    System.out.printf("Valid query index range: [0, %d].\n", n - 1);
                    int start = InputHelper.readInt("Enter range start index: ", 0, n - 1);
                    int end = InputHelper.readInt("Enter range end index: ", start, n - 1);
                    int sumVal = analyticsService.queryPerformanceSum(athlete, start, end);
                    System.out.printf("Sum of scores in match index [%d, %d] is: %d (Average: %.2f)\n", 
                            start, end, sumVal, (double) sumVal / (end - start + 1));
                    break;
                }
                case 3: {
                    System.out.println("\n--- Cumulative Score Analytics (Fenwick Tree Prefix Sum) ---");
                    System.out.printf("Valid query index range: [0, %d].\n", n - 1);
                    int idx = InputHelper.readInt("Enter index up to which to compute cumulative sum: ", 0, n - 1);
                    int cumulativeSum = analyticsService.queryCumulativePerformance(athlete, idx);
                    System.out.printf("Cumulative sum of scores up to match index %d is: %d\n", idx, cumulativeSum);
                    break;
                }
                case 4: {
                    System.out.println("\n--- Update Performance Score ---");
                    System.out.printf("Valid index range: [0, %d].\n", n - 1);
                    int idx = InputHelper.readInt("Enter match index to update: ", 0, n - 1);
                    int score = InputHelper.readInt("Enter new score (0-100): ", 0, 100);
                    int[] perfs = athlete.getPerformances();
                    perfs[idx] = score;
                    athlete.setPerformances(perfs);
                    // Indices in trees are automatically rebuilt upon next query since we instantiate them fresh
                    System.out.println("Performance data updated successfully!");
                    System.out.println("Updated array: " + Arrays.toString(athlete.getPerformances()));
                    break;
                }
            }
        }
    }

    // ==========================================
    // MODULE 5: SORTING DEMONSTRATIONS
    // ==========================================
    private static void handleSortingDemonstrations() {
        boolean back = false;
        while (!back) {
            Menu.printSortingMenu();
            int choice = InputHelper.readInt("Enter choice (0-5): ", 0, 5);
            if (choice == 0) {
                back = true;
                break;
            }

            List<Athlete> list = athleteService.getRawAthletesList();
            if (list.isEmpty()) {
                System.out.println("No athletes available to sort.");
                continue;
            }

            List<Athlete> sorted;
            long start, end;

            switch (choice) {
                case 1:
                    System.out.println("\n--- Merge Sort (Rank by Score - Descending) ---");
                    start = System.nanoTime();
                    sorted = analyticsService.sortByScoreDescending(list);
                    end = System.nanoTime();
                    Menu.printAthleteTable(sorted);
                    System.out.printf("Merge Sort execution time: %d ns.\n", (end - start));
                    break;
                case 2:
                    System.out.println("\n--- Quick Sort (Rank by Wins - Descending) ---");
                    start = System.nanoTime();
                    sorted = analyticsService.sortByWinsDescending(list);
                    end = System.nanoTime();
                    Menu.printAthleteTable(sorted);
                    System.out.printf("Quick Sort execution time: %d ns.\n", (end - start));
                    break;
                case 3:
                    System.out.println("\n--- Heap Sort (Rank by Score - Ascending) ---");
                    start = System.nanoTime();
                    sorted = analyticsService.sortByScoreAscending(list);
                    end = System.nanoTime();
                    Menu.printAthleteTable(sorted);
                    System.out.printf("Heap Sort execution time: %d ns.\n", (end - start));
                    break;
                case 4:
                    System.out.println("\n--- Counting Sort (Rank by Age - Ascending) ---");
                    start = System.nanoTime();
                    sorted = analyticsService.sortByAgeAscending(list);
                    end = System.nanoTime();
                    Menu.printAthleteTable(sorted);
                    System.out.printf("Counting Sort execution time: %d ns.\n", (end - start));
                    break;
                case 5:
                    System.out.println("\n--- Radix Sort (Sort by unique ID - Ascending) ---");
                    start = System.nanoTime();
                    sorted = analyticsService.sortByIdAscending(list);
                    end = System.nanoTime();
                    Menu.printAthleteTable(sorted);
                    System.out.printf("Radix Sort execution time: %d ns.\n", (end - start));
                    break;
            }
        }
    }

    // ==========================================
    // MODULE 6: VENUE ROUTING & GRAPH ALGORITHMS
    // ==========================================
    private static void handleGraphAlgorithms() {
        boolean back = false;
        Graph graph = analyticsService.getVenueGraph();
        
        while (!back) {
            Menu.printGraphMenu();
            int choice = InputHelper.readInt("Enter choice (0-6): ", 0, 6);
            switch (choice) {
                case 1: {
                    System.out.println("\n--- Dijkstra's Shortest Paths ---");
                    int start = InputHelper.readInt("Enter starting Venue ID (1-8): ", 1, 8);
                    Dijkstra.PathResult result = Dijkstra.computeShortestPaths(graph, start);
                    
                    System.out.printf("\nShortest Travel Distances from Starting Venue: %s\n", analyticsService.getVenueName(start));
                    System.out.println("+----+----------------------------------+---------------+-----------------------+");
                    System.out.println("| ID | Venue Name                       | Distance (km) | Reconstructed Path    |");
                    System.out.println("+----+----------------------------------+---------------+-----------------------+");
                    for (int v : graph.getVertices()) {
                        double dist = result.distances.get(v);
                        String distStr = dist == Double.MAX_VALUE ? "Unreachable" : String.format("%.2f km", dist);
                        List<Integer> path = Dijkstra.reconstructPath(result.parents, start, v);
                        System.out.printf("| %-2d | %-32s | %-13s | %-21s |\n",
                                v, analyticsService.getVenueName(v), distStr, path.toString());
                    }
                    System.out.println("+----+----------------------------------+---------------+-----------------------+");
                    break;
                }
                case 2: {
                    System.out.println("\n--- Bellman-Ford Cycle & Path Solver ---");
                    System.out.println("The current venue graph has positive distances. We can run Bellman-Ford on it.");
                    int start = InputHelper.readInt("Enter starting Venue ID (1-8): ", 1, 8);
                    
                    // Allow demonstrating negative cycle detection by injecting a negative road temporarily
                    int inject = InputHelper.readInt("Do you want to temporarily inject a negative weight cycle to test cycle detection? (1=Yes, 0=No): ", 0, 1);
                    if (inject == 1) {
                        Graph copyGraph = new Graph(true); // Create a directed copy
                        for (int u : graph.getVertices()) {
                            copyGraph.addVertex(u);
                            for (Edge e : graph.getNeighbors(u)) {
                                copyGraph.addEdge(e.getSource(), e.getDestination(), e.getWeight());
                            }
                        }
                        // Inject negative cycle e.g. 5 -> 7 (-10 km), 7 -> 5 (-10 km)
                        copyGraph.addEdge(5, 7, -10.0);
                        copyGraph.addEdge(7, 5, -10.0);
                        System.out.println("Injected Directed Negative Cycle: 5 -> 7 (-10.0 km) and 7 -> 5 (-10.0 km)");
                        
                        BellmanFord.Result res = BellmanFord.computeShortestPaths(copyGraph, start);
                        System.out.println("\nBellman-Ford Result:");
                        System.out.println("Has Negative Cycle: " + res.hasNegativeCycle);
                        if (res.hasNegativeCycle) {
                            System.out.println("SUCCESS: Bellman-Ford correctly detected a negative cycle constraint violation!");
                        }
                    } else {
                        BellmanFord.Result res = BellmanFord.computeShortestPaths(graph, start);
                        System.out.println("\nBellman-Ford Result:");
                        System.out.println("Has Negative Cycle: " + res.hasNegativeCycle);
                        System.out.println("Distances: " + res.distances);
                    }
                    break;
                }
                case 3: {
                    System.out.println("\n--- Floyd-Warshall All-Pairs Matrix ---");
                    Set<Integer> vSet = graph.getVertices();
                    int[] vertexIds = new int[vSet.size()];
                    int idx = 0;
                    for (int v : vSet) vertexIds[idx++] = v;
                    Arrays.sort(vertexIds); // Sort IDs for cleaner header mapping
                    
                    double[][] matrix = FloydWarshall.computeAllPairs(graph, vertexIds);
                    Menu.printVenueDistanceMatrix(matrix, vertexIds, analyticsService);
                    break;
                }
                case 4: {
                    System.out.println("\n--- BFS Path Finder (Unweighted Step Routing) ---");
                    int start = InputHelper.readInt("Enter Start Venue ID (1-8): ", 1, 8);
                    int target = InputHelper.readInt("Enter Target Venue ID (1-8): ", 1, 8);
                    List<Integer> path = graph.bfsPath(start, target);
                    if (!path.isEmpty()) {
                        System.out.println("BFS Route Found (Minimum segment transfers):");
                        System.out.println("Path: " + path);
                        for (int v : path) {
                            System.out.printf("  -> %s\n", analyticsService.getVenueName(v));
                        }
                    } else {
                        System.out.println("No path exists between these venues.");
                    }
                    break;
                }
                case 5: {
                    System.out.println("\n--- DFS Cycle Checker ---");
                    boolean hasCycle = graph.hasCycle();
                    System.out.println("DFS Cycle Detection in Venue Network:");
                    System.out.println("Graph has loops/cycles: " + hasCycle);
                    if (hasCycle) {
                        System.out.println("Info: The venue network is cyclic (contains alternative loop paths). This is normal for a map.");
                    } else {
                        System.out.println("Info: The venue network is acyclic (a tree structure).");
                    }
                    break;
                }
                case 6: {
                    System.out.println("\n--- Kruskal's MST (Stadium Spanning Tree) ---");
                    System.out.println("Designing optimal, non-cyclic road connections linking all venues (minimum total cost):");
                    List<Edge> mst = graph.kruskalMST();
                    double totalWeight = 0;
                    System.out.println("\nSelected Connections in MST:");
                    for (Edge e : mst) {
                        System.out.printf("  Link: %s <---> %s (Dist: %.2f km)\n",
                                analyticsService.getVenueName(e.getSource()),
                                analyticsService.getVenueName(e.getDestination()),
                                e.getWeight());
                        totalWeight += e.getWeight();
                    }
                    System.out.printf("\nTotal network cable/road distance to span all venues: %.2f km\n", totalWeight);
                    break;
                }
                case 0:
                    back = true;
                    break;
            }
        }
    }

    // ==========================================
    // MODULE 7: DP & GREEDY OPTIMIZATIONS
    // ==========================================
    private static void handleOptimizationAlgorithms() {
        boolean back = false;
        while (!back) {
            Menu.printDpGreedyMenu();
            int choice = InputHelper.readInt("Enter choice (0-4): ", 0, 4);
            switch (choice) {
                case 1: {
                    System.out.println("\n--- Activity Selection: Stadium Match Scheduling ---");
                    System.out.println("Maximizes matches in a single stadium court. Preloaded matches 1-10 are Day 1 schedules.");
                    List<Match> day1Matches = new ArrayList<>();
                    for (int i = 1; i <= 10; i++) {
                        Match m = tournamentService.getMatchById(i);
                        if (m != null) day1Matches.add(m);
                    }
                    System.out.println("\nAll Candidate Day 1 Matches:");
                    Menu.printMatchTable(day1Matches, teamService);

                    List<Match> scheduled = GreedyAlgorithms.scheduleMatches(day1Matches);
                    System.out.println("\nGreedy Activity Selection Schedule (Maximum non-overlapping matches):");
                    Menu.printMatchTable(scheduled, teamService);
                    System.out.printf("Total matches scheduled: %d out of %d\n", scheduled.size(), day1Matches.size());
                    break;
                }
                case 2: {
                    System.out.println("\n--- Fractional Knapsack: Training Resource Allocation ---");
                    List<GreedyAlgorithms.TrainingResource> items = new ArrayList<>();
                    items.add(new GreedyAlgorithms.TrainingResource("High-Tech Recovery Tech", 100.0, 5.0)); // benefit: 100, cost: 5
                    items.add(new GreedyAlgorithms.TrainingResource("Whey Protein Bulk", 60.0, 10.0));    // benefit: 60, cost: 10
                    items.add(new GreedyAlgorithms.TrainingResource("Creatine Powder", 45.0, 1.0));       // benefit: 45, cost: 1
                    items.add(new GreedyAlgorithms.TrainingResource("Sports Nutrition Gel", 30.0, 3.0));   // benefit: 30, cost: 3
                    items.add(new GreedyAlgorithms.TrainingResource("Premium Multi-Vitamins", 20.0, 0.5)); // benefit: 20, cost: 0.5

                    System.out.println("\nAvailable Training Resources:");
                    for (GreedyAlgorithms.TrainingResource item : items) {
                        System.out.println("  - " + item);
                    }

                    double W = InputHelper.readDouble("\nEnter maximum budget/weight capacity (e.g. 8.5): ", 0.1, 100.0);
                    List<GreedyAlgorithms.SelectedResource> allocation = GreedyAlgorithms.allocateResources(items, W);
                    
                    System.out.println("\nOptimal Resource Allocation (Greedy ratio selection):");
                    double totalValue = 0;
                    double totalWeight = 0;
                    for (GreedyAlgorithms.SelectedResource sel : allocation) {
                        System.out.printf("  Take %5.1f%% of %-25s (Allocated Weight: %4.1f, Benefit: %5.1f)\n",
                                sel.fraction * 100.0, sel.resource.name, sel.getTakenWeight(), sel.getTakenValue());
                        totalValue += sel.getTakenValue();
                        totalWeight += sel.getTakenWeight();
                    }
                    System.out.printf("\nSummary: Allocated Weight = %.1f / %.1f, Total Benefit Value = %.2f\n",
                            totalWeight, W, totalValue);
                    break;
                }
                case 3: {
                    System.out.println("\n--- 0/1 Knapsack: Team Roster Selection Optimization ---");
                    System.out.println("Maximizes total athlete performance score under a salary cap budget.");
                    List<Athlete> allAthletes = athleteService.getRawAthletesList();
                    if (allAthletes.isEmpty()) {
                        System.out.println("No athletes in the system.");
                        break;
                    }

                    System.out.println("\nAvailable Athletes, Scores, and Salaries:");
                    Menu.printAthleteTable(allAthletes);

                    int budget = InputHelper.readInt("Enter maximum salary cap budget (e.g. 250): ", 1, 10000);
                    List<Athlete> roster = DynamicProgramming.selectRoster(allAthletes, budget);

                    System.out.println("\nOptimal Roster Selected (0/1 Knapsack DP):");
                    Menu.printAthleteTable(roster);
                    
                    double totalSalary = 0;
                    double totalScore = 0;
                    for (Athlete a : roster) {
                        totalSalary += a.getSalary();
                        totalScore += a.getScore();
                    }
                    System.out.printf("Summary: Athletes Selected = %d, Total Salary Spent = $%.2f / $%d.00, Total Performance Rating = %.2f\n",
                            roster.size(), totalSalary, budget, totalScore);
                    break;
                }
                case 4: {
                    System.out.println("\n--- LIS: Athlete Performance Improvement Trend Analysis ---");
                    int id = InputHelper.readInt("Enter Athlete ID to analyze: ");
                    Athlete athlete = athleteService.searchAVL(id);
                    if (athlete == null) {
                        System.out.println("Athlete not found.");
                        break;
                    }

                    int[] scores = athlete.getPerformances();
                    System.out.printf("\nAthlete: %s\n", athlete.getName());
                    System.out.println("Historical Match Scores: " + Arrays.toString(scores));

                    int[] lis = DynamicProgramming.analyzeImprovement(scores);
                    System.out.println("Longest Increasing Subsequence (LIS) of Steadily Improving Scores:");
                    
                    if (lis.length > 0) {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < lis.length; i++) {
                            sb.append(lis[i]);
                            if (i < lis.length - 1) {
                                sb.append(" -> ");
                            }
                        }
                        System.out.println("  " + sb.toString());
                        System.out.printf("Length of steadily improving matches: %d consecutive milestones.\n", lis.length);
                    } else {
                        System.out.println("  No performance scores recorded.");
                    }
                    break;
                }
                case 0:
                    back = true;
                    break;
            }
        }
    }
}
