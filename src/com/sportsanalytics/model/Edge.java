package com.sportsanalytics.model;

/**
 * Represents a weighted edge between two nodes in a graph (e.g., travel times/distances between venues).
 */
public class Edge implements Comparable<Edge> {
    private int source;
    private int destination;
    private double weight;

    public Edge(int source, int destination, double weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    public int getSource() { return source; }
    public int getDestination() { return destination; }
    public double getWeight() { return weight; }

    @Override
    public int compareTo(Edge other) {
        return Double.compare(this.weight, other.weight);
    }

    @Override
    public String toString() {
        return String.format("Edge[%d -> %d, Weight=%.2f]", source, destination, weight);
    }
}
