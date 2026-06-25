package com.sportsanalytics.database;

import com.sportsanalytics.model.Athlete;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Athlete records in PostgreSQL.
 */
public class AthleteDAO {
    private final Connection connection;

    public AthleteDAO() {
        this.connection = DatabaseManager.getInstance().getConnection();
    }

    /**
     * Inserts a new athlete into the database.
     */
    public boolean insertAthlete(Athlete athlete) {
        String sql = "INSERT INTO athletes (id, name, age, sport, score, wins, salary, performances) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, athlete.getId());
            ps.setString(2, athlete.getName());
            ps.setInt(3, athlete.getAge());
            ps.setString(4, athlete.getSport());
            ps.setDouble(5, athlete.getScore());
            ps.setInt(6, athlete.getWins());
            ps.setDouble(7, athlete.getSalary());
            ps.setString(8, performancesToString(athlete.getPerformances()));
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to insert athlete ID " + athlete.getId() + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Updates an existing athlete in the database.
     */
    public boolean updateAthlete(Athlete athlete) {
        String sql = "UPDATE athletes SET name=?, age=?, sport=?, score=?, wins=?, salary=?, performances=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, athlete.getName());
            ps.setInt(2, athlete.getAge());
            ps.setString(3, athlete.getSport());
            ps.setDouble(4, athlete.getScore());
            ps.setInt(5, athlete.getWins());
            ps.setDouble(6, athlete.getSalary());
            ps.setString(7, performancesToString(athlete.getPerformances()));
            ps.setInt(8, athlete.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to update athlete ID " + athlete.getId() + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Deletes an athlete from the database by ID.
     */
    public boolean deleteAthlete(int id) {
        String sql = "DELETE FROM athletes WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to delete athlete ID " + id + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Retrieves a single athlete by ID.
     */
    public Athlete getAthleteById(int id) {
        String sql = "SELECT * FROM athletes WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToAthlete(rs);
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to fetch athlete ID " + id + ": " + e.getMessage());
        }
        return null;
    }

    /**
     * Retrieves all athletes from the database.
     */
    public List<Athlete> getAllAthletes() {
        List<Athlete> athletes = new ArrayList<>();
        String sql = "SELECT * FROM athletes ORDER BY id";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                athletes.add(mapResultSetToAthlete(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to fetch all athletes: " + e.getMessage());
        }
        return athletes;
    }

    // ---- Helper Methods ----

    private Athlete mapResultSetToAthlete(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        int age = rs.getInt("age");
        String sport = rs.getString("sport");
        double score = rs.getDouble("score");
        int wins = rs.getInt("wins");
        double salary = rs.getDouble("salary");
        String perfStr = rs.getString("performances");
        int[] performances = stringToPerformances(perfStr);
        return new Athlete(id, name, age, sport, score, wins, salary, performances);
    }

    /**
     * Converts an int array to a comma-separated string for storage.
     */
    private String performancesToString(int[] performances) {
        if (performances == null || performances.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < performances.length; i++) {
            sb.append(performances[i]);
            if (i < performances.length - 1) sb.append(",");
        }
        return sb.toString();
    }

    /**
     * Converts a comma-separated string back to an int array.
     */
    private int[] stringToPerformances(String str) {
        if (str == null || str.trim().isEmpty()) {
            return new int[0];
        }
        String[] tokens = str.split(",");
        int[] arr = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            arr[i] = Integer.parseInt(tokens[i].trim());
        }
        return arr;
    }
}
