package com.sportsanalytics.model;

/**
 * Represents a Match between two teams.
 */
public class Match {
    private int matchId;
    private int team1Id;
    private int team2Id;
    private int score1;
    private int score2;
    private int winnerId; // ID of the winning team, or -1 if draw / not played yet
    private int startTime; // Start time in 24h format (e.g., 9 for 9:00 AM, used for Activity Selection)
    private int endTime;   // End time in 24h format (e.g., 11 for 11:00 AM)

    public Match(int matchId, int team1Id, int team2Id, int score1, int score2, int winnerId, int startTime, int endTime) {
        this.matchId = matchId;
        this.team1Id = team1Id;
        this.team2Id = team2Id;
        this.score1 = score1;
        this.score2 = score2;
        this.winnerId = winnerId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getMatchId() { return matchId; }
    public void setMatchId(int matchId) { this.matchId = matchId; }

    public int getTeam1Id() { return team1Id; }
    public void setTeam1Id(int team1Id) { this.team1Id = team1Id; }

    public int getTeam2Id() { return team2Id; }
    public void setTeam2Id(int team2Id) { this.team2Id = team2Id; }

    public int getScore1() { return score1; }
    public void setScore1(int score1) { this.score1 = score1; }

    public int getScore2() { return score2; }
    public void setScore2(int score2) { this.score2 = score2; }

    public int getWinnerId() { return winnerId; }
    public void setWinnerId(int winnerId) { this.winnerId = winnerId; }

    public int getStartTime() { return startTime; }
    public void setStartTime(int startTime) { this.startTime = startTime; }

    public int getEndTime() { return endTime; }
    public void setEndTime(int endTime) { this.endTime = endTime; }

    @Override
    public String toString() {
        return String.format("Match[ID=%d, Team1=%d (Score: %d), Team2=%d (Score: %d), Winner=%d, Schedule=%02d:00-%02d:00]",
                matchId, team1Id, score1, team2Id, score2, winnerId, startTime, endTime);
    }
}
