package com.sportsanalytics.model;

import java.util.Arrays;

/**
 * Represents an Athlete profile with performance attributes.
 */
public class Athlete {
    private int id;
    private String name;
    private int age;
    private String sport;
    private double score; // Overall score or performance rating
    private int wins;
    private double salary; // Salary or cost (used for 0/1 Knapsack optimization)
    private int[] performances; // Historical scores across games for range query analysis

    public Athlete(int id, String name, int age, String sport, double score, int wins, double salary, int[] performances) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.sport = sport;
        this.score = score;
        this.wins = wins;
        this.salary = salary;
        this.performances = performances != null ? performances : new int[0];
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getSport() { return sport; }
    public void setSport(String sport) { this.sport = sport; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public int getWins() { return wins; }
    public void setWins(int wins) { this.wins = wins; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public int[] getPerformances() { return performances; }
    public void setPerformances(int[] performances) { this.performances = performances; }

    @Override
    public String toString() {
        return String.format("Athlete[ID=%d, Name='%s', Age=%d, Sport='%s', Score=%.2f, Wins=%d, Salary=$%.2f, Performances=%s]",
                id, name, age, sport, score, wins, salary, Arrays.toString(performances));
    }
}
