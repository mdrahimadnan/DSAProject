package com.sportsanalytics.database;

import com.sportsanalytics.model.Tournament;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Tournament records, tournament-match mappings,
 * and match scheduling dependencies in PostgreSQL.
 */
public class TournamentDAO {
    private final Connection connection;

    public TournamentDAO() {
        this.connection = DatabaseManager.getInstance().getConnection();
    }

    /**
     * Inserts a new tournament into the database.
     */
    public boolean insertTournament(Tournament tournament) {
        String sql = "INSERT INTO tournaments (id, name) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, tournament.getId());
            ps.setString(2, tournament.getName());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to insert tournament ID " + tournament.getId() + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Retrieves a single tournament by ID, including its match IDs.
     */
    public Tournament getTournamentById(int id) {
        String sql = "SELECT * FROM tournaments WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Tournament(rs.getInt("id"), rs.getString("name"), getMatchIdsForTournament(id));
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to fetch tournament ID " + id + ": " + e.getMessage());
        }
        return null;
    }

    /**
     * Retrieves all tournaments from the database.
     */
    public List<Tournament> getAllTournaments() {
        List<Tournament> tournaments = new ArrayList<>();
        String sql = "SELECT * FROM tournaments ORDER BY id";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                tournaments.add(new Tournament(id, rs.getString("name"), getMatchIdsForTournament(id)));
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to fetch all tournaments: " + e.getMessage());
        }
        return tournaments;
    }

    /**
     * Adds a match to a tournament in the junction table.
     */
    public boolean addMatchToTournament(int tournamentId, int matchId) {
        String sql = "INSERT INTO tournament_matches (tournament_id, match_id) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, tournamentId);
            ps.setInt(2, matchId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to add match " + matchId + " to tournament " + tournamentId + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Adds a scheduling dependency (matchA must finish before matchB).
     */
    public boolean addMatchDependency(int matchAId, int matchBId) {
        String sql = "INSERT INTO match_dependencies (match_a_id, match_b_id) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, matchAId);
            ps.setInt(2, matchBId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to add dependency " + matchAId + " -> " + matchBId + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Retrieves all match dependencies as pairs [matchA, matchB].
     */
    public List<int[]> getAllMatchDependencies() {
        List<int[]> deps = new ArrayList<>();
        String sql = "SELECT match_a_id, match_b_id FROM match_dependencies ORDER BY match_a_id, match_b_id";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                deps.add(new int[]{rs.getInt("match_a_id"), rs.getInt("match_b_id")});
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to fetch match dependencies: " + e.getMessage());
        }
        return deps;
    }

    /**
     * Gets all match IDs belonging to a specific tournament.
     */
    private List<Integer> getMatchIdsForTournament(int tournamentId) {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT match_id FROM tournament_matches WHERE tournament_id=? ORDER BY match_id";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, tournamentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ids.add(rs.getInt("match_id"));
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to get matches for tournament " + tournamentId + ": " + e.getMessage());
        }
        return ids;
    }
}
