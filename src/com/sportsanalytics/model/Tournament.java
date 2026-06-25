package com.sportsanalytics.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Tournament containing multiple matches.
 */
public class Tournament {
    private int id;
    private String name;
    private List<Integer> matchIds;

    public Tournament(int id, String name) {
        this.id = id;
        this.name = name;
        this.matchIds = new ArrayList<>();
    }

    public Tournament(int id, String name, List<Integer> matchIds) {
        this.id = id;
        this.name = name;
        this.matchIds = matchIds != null ? matchIds : new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Integer> getMatchIds() { return matchIds; }
    public void setMatchIds(List<Integer> matchIds) { this.matchIds = matchIds; }

    public void addMatch(int matchId) {
        if (!matchIds.contains(matchId)) {
            matchIds.add(matchId);
        }
    }

    @Override
    public String toString() {
        return String.format("Tournament[ID=%d, Name='%s', MatchesCount=%d]",
                id, name, matchIds.size());
    }
}
