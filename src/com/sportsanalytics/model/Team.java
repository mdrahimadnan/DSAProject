package com.sportsanalytics.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Team of athletes.
 */
public class Team {
    private int id;
    private String name;
    private List<Integer> athleteIds;
    private int wins;
    private int losses;

    public Team(int id, String name) {
        this.id = id;
        this.name = name;
        this.athleteIds = new ArrayList<>();
        this.wins = 0;
        this.losses = 0;
    }

    public Team(int id, String name, List<Integer> athleteIds, int wins, int losses) {
        this.id = id;
        this.name = name;
        this.athleteIds = athleteIds != null ? athleteIds : new ArrayList<>();
        this.wins = wins;
        this.losses = losses;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Integer> getAthleteIds() { return athleteIds; }
    public void setAthleteIds(List<Integer> athleteIds) { this.athleteIds = athleteIds; }

    public void addAthlete(int athleteId) {
        if (!athleteIds.contains(athleteId)) {
            athleteIds.add(athleteId);
        }
    }

    public void removeAthlete(int athleteId) {
        athleteIds.remove(Integer.valueOf(athleteId));
    }

    public int getWins() { return wins; }
    public void setWins(int wins) { this.wins = wins; }

    public int getLosses() { return losses; }
    public void setLosses(int losses) { this.losses = losses; }

    @Override
    public String toString() {
        return String.format("Team[ID=%d, Name='%s', AthletesCount=%d, Wins=%d, Losses=%d]",
                id, name, athleteIds.size(), wins, losses);
    }
}
