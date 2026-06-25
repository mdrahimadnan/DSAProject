package com.sportsanalytics.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Singleton manager for the PostgreSQL database connection.
 * Handles connection lifecycle and schema initialization.
 */
public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection connection;

    // ==============================
    // CONNECTION SETTINGS
    // Change these if your PostgreSQL setup is different
    // ==============================
    private static final String HOST = "localhost";
    private static final String PORT = "5432";
    private static final String DATABASE = "javadata";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";

    private static final String URL = "jdbc:postgresql://" + HOST + ":" + PORT + "/" + DATABASE;

    private DatabaseManager() {
        try {
            // Load PostgreSQL JDBC Driver
            Class.forName("org.postgresql.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            connection.setAutoCommit(true);
            System.out.println("[DB] Connected to PostgreSQL database: " + DATABASE);
        } catch (ClassNotFoundException e) {
            System.err.println("[DB ERROR] PostgreSQL JDBC Driver not found! Make sure postgresql-42.7.4.jar is in the classpath.");
            throw new RuntimeException(e);
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to connect to PostgreSQL. Make sure:");
            System.err.println("  1. PostgreSQL is running on " + HOST + ":" + PORT);
            System.err.println("  2. Database '" + DATABASE + "' exists (create it in pgAdmin first!)");
            System.err.println("  3. Username/Password is correct (current: " + USER + "/" + PASSWORD + ")");
            throw new RuntimeException(e);
        }
    }

    /**
     * Returns the singleton DatabaseManager instance.
     */
    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    /**
     * Returns the active database connection.
     */
    public Connection getConnection() {
        return connection;
    }

    /**
     * Creates all required tables if they don't already exist.
     */
    public void initializeDatabase() {
        try (Statement stmt = connection.createStatement()) {

            // Athletes table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS athletes (" +
                "    id          INTEGER PRIMARY KEY," +
                "    name        VARCHAR(100) NOT NULL," +
                "    age         INTEGER NOT NULL," +
                "    sport       VARCHAR(50) NOT NULL," +
                "    score       DOUBLE PRECISION NOT NULL," +
                "    wins        INTEGER NOT NULL," +
                "    salary      DOUBLE PRECISION NOT NULL," +
                "    performances TEXT" +
                ")"
            );

            // Teams table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS teams (" +
                "    id     INTEGER PRIMARY KEY," +
                "    name   VARCHAR(100) NOT NULL," +
                "    wins   INTEGER DEFAULT 0," +
                "    losses INTEGER DEFAULT 0" +
                ")"
            );

            // Team-Athlete membership junction table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS team_athletes (" +
                "    team_id    INTEGER NOT NULL," +
                "    athlete_id INTEGER NOT NULL," +
                "    PRIMARY KEY (team_id, athlete_id)," +
                "    FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE," +
                "    FOREIGN KEY (athlete_id) REFERENCES athletes(id) ON DELETE CASCADE" +
                ")"
            );

            // Matches table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS matches (" +
                "    match_id   INTEGER PRIMARY KEY," +
                "    team1_id   INTEGER NOT NULL," +
                "    team2_id   INTEGER NOT NULL," +
                "    score1     INTEGER DEFAULT 0," +
                "    score2     INTEGER DEFAULT 0," +
                "    winner_id  INTEGER DEFAULT -1," +
                "    start_time INTEGER NOT NULL," +
                "    end_time   INTEGER NOT NULL," +
                "    FOREIGN KEY (team1_id) REFERENCES teams(id)," +
                "    FOREIGN KEY (team2_id) REFERENCES teams(id)" +
                ")"
            );

            // Tournaments table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS tournaments (" +
                "    id   INTEGER PRIMARY KEY," +
                "    name VARCHAR(100) NOT NULL" +
                ")"
            );

            // Tournament-Match junction table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS tournament_matches (" +
                "    tournament_id INTEGER NOT NULL," +
                "    match_id      INTEGER NOT NULL," +
                "    PRIMARY KEY (tournament_id, match_id)," +
                "    FOREIGN KEY (tournament_id) REFERENCES tournaments(id) ON DELETE CASCADE," +
                "    FOREIGN KEY (match_id) REFERENCES matches(match_id) ON DELETE CASCADE" +
                ")"
            );

            // Match dependency edges for the scheduling DAG
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS match_dependencies (" +
                "    match_a_id INTEGER NOT NULL," +
                "    match_b_id INTEGER NOT NULL," +
                "    PRIMARY KEY (match_a_id, match_b_id)," +
                "    FOREIGN KEY (match_a_id) REFERENCES matches(match_id) ON DELETE CASCADE," +
                "    FOREIGN KEY (match_b_id) REFERENCES matches(match_id) ON DELETE CASCADE" +
                ")"
            );

            System.out.println("[DB] All tables initialized successfully.");
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Failed to initialize tables: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Checks if a table has any rows (used to determine if sample data should be loaded).
     */
    public boolean isTableEmpty(String tableName) {
        try (Statement stmt = connection.createStatement()) {
            var rs = stmt.executeQuery("SELECT COUNT(*) FROM " + tableName);
            if (rs.next()) {
                return rs.getInt(1) == 0;
            }
        } catch (SQLException e) {
            System.err.println("[DB WARNING] Could not check table '" + tableName + "': " + e.getMessage());
        }
        return true;
    }

    /**
     * Closes the database connection cleanly.
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("[DB] Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Error closing connection: " + e.getMessage());
        }
        instance = null;
    }
}
