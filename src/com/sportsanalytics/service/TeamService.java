package com.sportsanalytics.service;

import com.sportsanalytics.database.TeamDAO;
import com.sportsanalytics.model.Athlete;
import com.sportsanalytics.model.Team;
import java.util.ArrayList;
import java.util.List;

/**
 * Service to manage Teams and rosters.
 * Now also persists all changes to PostgreSQL via TeamDAO.
 */
public class TeamService {
    private List<Team> teams;
    private TeamDAO teamDAO;

    public TeamService() {
        this.teams = new ArrayList<>();
    }

    /**
     * Initializes the DAO (must be called after DatabaseManager is ready).
     */
    public void initDAO() {
        this.teamDAO = new TeamDAO();
    }

    /**
     * Loads all teams from the database into the in-memory list.
     */
    public void loadFromDatabase() {
        if (teamDAO == null) return;
        List<Team> dbTeams = teamDAO.getAllTeams();
        teams.addAll(dbTeams);
        System.out.println("[DB] Loaded " + dbTeams.size() + " teams from database into memory.");
    }

    public boolean createTeam(Team team) {
        if (team == null || getTeamById(team.getId()) != null) {
            return false;
        }

        // Persist to database first
        if (teamDAO != null) {
            boolean dbSuccess = teamDAO.insertTeam(team);
            if (!dbSuccess) {
                return false;
            }
        }

        teams.add(team);
        return true;
    }

    public Team getTeamById(int teamId) {
        for (Team t : teams) {
            if (t.getId() == teamId) {
                return t;
            }
        }
        return null;
    }

    public boolean addAthleteToTeam(int teamId, int athleteId, AthleteService athleteService) {
        Team team = getTeamById(teamId);
        if (team == null) return false;

        Athlete athlete = athleteService.searchAVL(athleteId);
        if (athlete == null) return false;

        // Check if athlete is already in another team
        for (Team t : teams) {
            if (t.getAthleteIds().contains(athleteId)) {
                return false; // Already member of another team
            }
        }

        // Persist to database first
        if (teamDAO != null) {
            boolean dbSuccess = teamDAO.addAthleteToTeam(teamId, athleteId);
            if (!dbSuccess) {
                return false;
            }
        }

        team.addAthlete(athleteId);
        return true;
    }

    public boolean removeAthleteFromTeam(int teamId, int athleteId) {
        Team team = getTeamById(teamId);
        if (team == null) return false;

        if (!team.getAthleteIds().contains(athleteId)) {
            return false;
        }

        // Persist to database first
        if (teamDAO != null) {
            boolean dbSuccess = teamDAO.removeAthleteFromTeam(teamId, athleteId);
            if (!dbSuccess) {
                return false;
            }
        }

        team.removeAthlete(athleteId);
        return true;
    }

    public void updateTeamStats(int teamId, boolean isWin) {
        Team team = getTeamById(teamId);
        if (team == null) return;

        int targetWins = team.getWins() + (isWin ? 1 : 0);
        int targetLosses = team.getLosses() + (isWin ? 0 : 1);

        // Persist to database first
        if (teamDAO != null) {
            boolean dbSuccess = teamDAO.updateTeamStats(teamId, targetWins, targetLosses);
            if (!dbSuccess) {
                System.err.println("[DB ERROR] Failed to update team stats in database for team ID: " + teamId);
                return;
            }
        }

        if (isWin) {
            team.setWins(targetWins);
        } else {
            team.setLosses(targetLosses);
        }
    }

    public List<Team> getAllTeams() {
        return teams;
    }
}
