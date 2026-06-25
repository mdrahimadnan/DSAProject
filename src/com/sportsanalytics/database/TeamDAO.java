package com.sportsanalytics.database;

import com.sportsanalytics.model.Team;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Team records and roster memberships in PostgreSQL.
 */
public class TeamDAO {
    private final Connection connection;

    public TeamDAO() {
        this.connection = DatabaseManager.getInstance().getConnection();
    }

    /**
     * Inserts a new team into the database.
     */
    public boolean insertTeam(Team team) {
        String sql = "INSERT INTO teams (id, name, wins, losses) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, team.getId());
            ps.setString(2, team.getName());
            ps.setInt(3, team.getWins());
            ps.setInt(4, team.getLosses());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to insert team ID " + team.getId() + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Updates team win/loss stats in the database.
     */
    public boolean updateTeamStats(int teamId, int wins, int losses) {
        String sql = "UPDATE teams SET wins=?, losses=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, wins);
            ps.setInt(2, losses);
            ps.setInt(3, teamId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to update team stats for ID " + teamId + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Retrieves a single team by ID, including its roster of athlete IDs.
     */
    public Team getTeamById(int teamId) {
        String sql = "SELECT * FROM teams WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, teamId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Team team = new Team(rs.getInt("id"), rs.getString("name"),
                        getAthleteIdsForTeam(teamId), rs.getInt("wins"), rs.getInt("losses"));
                return team;
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to fetch team ID " + teamId + ": " + e.getMessage());
        }
        return null;
    }

    /**
     * Retrieves all teams from the database, including their rosters.
     */
    public List<Team> getAllTeams() {
        List<Team> teams = new ArrayList<>();
        String sql = "SELECT * FROM teams ORDER BY id";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                Team team = new Team(id, rs.getString("name"),
                        getAthleteIdsForTeam(id), rs.getInt("wins"), rs.getInt("losses"));
                teams.add(team);
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to fetch all teams: " + e.getMessage());
        }
        return teams;
    }

    /**
     * Adds an athlete to a team roster in the database.
     */
    public boolean addAthleteToTeam(int teamId, int athleteId) {
        String sql = "INSERT INTO team_athletes (team_id, athlete_id) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, teamId);
            ps.setInt(2, athleteId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to add athlete " + athleteId + " to team " + teamId + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Removes an athlete from a team roster in the database.
     */
    public boolean removeAthleteFromTeam(int teamId, int athleteId) {
        String sql = "DELETE FROM team_athletes WHERE team_id=? AND athlete_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, teamId);
            ps.setInt(2, athleteId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to remove athlete " + athleteId + " from team " + teamId + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Checks if an athlete is already a member of any team.
     */
    public boolean isAthleteOnAnyTeam(int athleteId) {
        String sql = "SELECT COUNT(*) FROM team_athletes WHERE athlete_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, athleteId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to check athlete membership: " + e.getMessage());
        }
        return false;
    }

    /**
     * Gets all athlete IDs belonging to a specific team.
     */
    private List<Integer> getAthleteIdsForTeam(int teamId) {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT athlete_id FROM team_athletes WHERE team_id=? ORDER BY athlete_id";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, teamId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ids.add(rs.getInt("athlete_id"));
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to get roster for team " + teamId + ": " + e.getMessage());
        }
        return ids;
    }
}
