package com.sportsanalytics.service;

import com.sportsanalytics.database.MatchDAO;
import com.sportsanalytics.database.TournamentDAO;
import com.sportsanalytics.datastructures.Graph;
import com.sportsanalytics.model.Match;
import com.sportsanalytics.model.Tournament;
import java.util.ArrayList;
import java.util.List;

/**
 * Service to manage Tournaments, matches, and scheduling dependencies.
 * Now also persists all changes to PostgreSQL via MatchDAO and TournamentDAO.
 */
public class TournamentService {
    private List<Match> matches;
    private List<Tournament> tournaments;
    private Graph matchDependencyGraph; // DAG representing match dependencies
    private MatchDAO matchDAO;
    private TournamentDAO tournamentDAO;

    public TournamentService() {
        this.matches = new ArrayList<>();
        this.tournaments = new ArrayList<>();
        // Directed graph for scheduling dependencies
        this.matchDependencyGraph = new Graph(true);
    }

    /**
     * Initializes DAOs (must be called after DatabaseManager is ready).
     */
    public void initDAO() {
        this.matchDAO = new MatchDAO();
        this.tournamentDAO = new TournamentDAO();
    }

    /**
     * Loads all matches, tournaments, and dependencies from the database.
     */
    public void loadFromDatabase() {
        if (matchDAO == null || tournamentDAO == null) return;

        // Load matches
        List<Match> dbMatches = matchDAO.getAllMatches();
        for (Match m : dbMatches) {
            matches.add(m);
            matchDependencyGraph.addVertex(m.getMatchId());
        }
        System.out.println("[DB] Loaded " + dbMatches.size() + " matches from database into memory.");

        // Load tournaments
        List<Tournament> dbTournaments = tournamentDAO.getAllTournaments();
        tournaments.addAll(dbTournaments);
        System.out.println("[DB] Loaded " + dbTournaments.size() + " tournaments from database into memory.");

        // Load match dependencies into the graph
        List<int[]> deps = tournamentDAO.getAllMatchDependencies();
        for (int[] dep : deps) {
            matchDependencyGraph.addVertex(dep[0]);
            matchDependencyGraph.addVertex(dep[1]);
            matchDependencyGraph.addEdge(dep[0], dep[1], 1.0);
        }
        System.out.println("[DB] Loaded " + deps.size() + " match dependencies from database into graph.");
    }

    public boolean createTournament(Tournament tournament) {
        if (tournament == null || getTournamentById(tournament.getId()) != null) {
            return false;
        }

        // Persist to database first
        if (tournamentDAO != null) {
            boolean dbSuccess = tournamentDAO.insertTournament(tournament);
            if (!dbSuccess) {
                return false;
            }
        }

        tournaments.add(tournament);
        return true;
    }

    public Tournament getTournamentById(int id) {
        for (Tournament t : tournaments) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public boolean addMatch(Match match) {
        if (match == null || getMatchById(match.getMatchId()) != null) {
            return false;
        }

        // Persist to database first
        if (matchDAO != null) {
            boolean dbSuccess = matchDAO.insertMatch(match);
            if (!dbSuccess) {
                return false;
            }
        }

        matches.add(match);
        matchDependencyGraph.addVertex(match.getMatchId());
        return true;
    }

    public Match getMatchById(int matchId) {
        for (Match m : matches) {
            if (m.getMatchId() == matchId) {
                return m;
            }
        }
        return null;
    }

    public boolean addMatchToTournament(int tournamentId, int matchId) {
        Tournament tournament = getTournamentById(tournamentId);
        Match match = getMatchById(matchId);

        if (tournament == null || match == null) {
            return false;
        }

        // Persist to database first
        if (tournamentDAO != null) {
            boolean dbSuccess = tournamentDAO.addMatchToTournament(tournamentId, matchId);
            if (!dbSuccess) {
                return false;
            }
        }

        tournament.addMatch(matchId);
        return true;
    }

    public boolean updateMatchResult(int matchId, int score1, int score2, int winnerId, TeamService teamService) {
        Match match = getMatchById(matchId);
        if (match == null) return false;

        // Persist to database first
        if (matchDAO != null) {
            boolean dbSuccess = matchDAO.updateMatchResult(matchId, score1, score2, winnerId);
            if (!dbSuccess) {
                return false;
            }
        }

        match.setScore1(score1);
        match.setScore2(score2);
        match.setWinnerId(winnerId);

        // Update team stats
        if (winnerId != -1) {
            int loserId = (winnerId == match.getTeam1Id()) ? match.getTeam2Id() : match.getTeam1Id();
            teamService.updateTeamStats(winnerId, true);
            teamService.updateTeamStats(loserId, false);
        }

        return true;
    }

    /**
     * Registers that matchB depends on matchA (matchA must finish before matchB starts).
     */
    public void addMatchDependency(int matchAId, int matchBId) {
        // Persist to database first
        if (tournamentDAO != null) {
            boolean dbSuccess = tournamentDAO.addMatchDependency(matchAId, matchBId);
            if (!dbSuccess) {
                System.err.println("[DB ERROR] Failed to register dependency in database for " + matchAId + " -> " + matchBId);
                return;
            }
        }

        // Ensure both vertices exist in our dependency graph
        matchDependencyGraph.addVertex(matchAId);
        matchDependencyGraph.addVertex(matchBId);
        matchDependencyGraph.addEdge(matchAId, matchBId, 1.0);
    }

    public Graph getMatchDependencyGraph() {
        return matchDependencyGraph;
    }

    public List<Match> getAllMatches() {
        return matches;
    }

    public List<Tournament> getAllTournaments() {
        return tournaments;
    }
}
