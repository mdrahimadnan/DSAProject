package com.sportsanalytics.database;

import com.sportsanalytics.model.Match;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Match records in PostgreSQL.
 */
public class MatchDAO {
    private final Connection connection;

    public MatchDAO() {
        this.connection = DatabaseManager.getInstance().getConnection();
    }

    /**
     * Inserts a new match into the database.
     */
    public boolean insertMatch(Match match) {
        String sql = "INSERT INTO matches (match_id, team1_id, team2_id, score1, score2, winner_id, start_time, end_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, match.getMatchId());
            ps.setInt(2, match.getTeam1Id());
            ps.setInt(3, match.getTeam2Id());
            ps.setInt(4, match.getScore1());
            ps.setInt(5, match.getScore2());
            ps.setInt(6, match.getWinnerId());
            ps.setInt(7, match.getStartTime());
            ps.setInt(8, match.getEndTime());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to insert match ID " + match.getMatchId() + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Updates match result (scores and winner) in the database.
     */
    public boolean updateMatchResult(int matchId, int score1, int score2, int winnerId) {
        String sql = "UPDATE matches SET score1=?, score2=?, winner_id=? WHERE match_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, score1);
            ps.setInt(2, score2);
            ps.setInt(3, winnerId);
            ps.setInt(4, matchId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to update match ID " + matchId + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Retrieves a single match by ID.
     */
    public Match getMatchById(int matchId) {
        String sql = "SELECT * FROM matches WHERE match_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, matchId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToMatch(rs);
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to fetch match ID " + matchId + ": " + e.getMessage());
        }
        return null;
    }

    /**
     * Retrieves all matches from the database.
     */
    public List<Match> getAllMatches() {
        List<Match> matches = new ArrayList<>();
        String sql = "SELECT * FROM matches ORDER BY match_id";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                matches.add(mapResultSetToMatch(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to fetch all matches: " + e.getMessage());
        }
        return matches;
    }

    private Match mapResultSetToMatch(ResultSet rs) throws SQLException {
        return new Match(
                rs.getInt("match_id"),
                rs.getInt("team1_id"),
                rs.getInt("team2_id"),
                rs.getInt("score1"),
                rs.getInt("score2"),
                rs.getInt("winner_id"),
                rs.getInt("start_time"),
                rs.getInt("end_time")
        );
    }
}
