package com.sportsanalytics.algorithms;

import com.sportsanalytics.model.Match;
import java.util.ArrayList;
import java.util.List;

/**
 * Custom implementation of Greedy Algorithms.
 */
public class GreedyAlgorithms {

    /**
     * Activity Selection Algorithm: Selects the maximum number of non-overlapping matches.
     * Matches are sorted by end time ascending using a simple custom insertion sort.
     */
    public static List<Match> scheduleMatches(List<Match> matches) {
        if (matches == null || matches.isEmpty()) {
            return new ArrayList<>();
        }

        // Copy list to avoid modifying the original list order
        List<Match> sortedMatches = new ArrayList<>(matches);

        // Sort matches by end time ascending using a custom insertion sort
        for (int i = 1; i < sortedMatches.size(); i++) {
            Match key = sortedMatches.get(i);
            int j = i - 1;
            while (j >= 0 && sortedMatches.get(j).getEndTime() > key.getEndTime()) {
                sortedMatches.set(j + 1, sortedMatches.get(j));
                j--;
            }
            sortedMatches.set(j + 1, key);
        }

        List<Match> selected = new ArrayList<>();
        // Select first match
        Match lastSelected = sortedMatches.get(0);
        selected.add(lastSelected);

        for (int i = 1; i < sortedMatches.size(); i++) {
            Match current = sortedMatches.get(i);
            // If the start time of this match is >= the end time of the last selected match
            if (current.getStartTime() >= lastSelected.getEndTime()) {
                selected.add(current);
                lastSelected = current;
            }
        }

        return selected;
    }

    public static class TrainingResource {
        public String name;
        public double value; // Training benefit
        public double weight; // Cost / weight units

        public TrainingResource(String name, double value, double weight) {
            this.name = name;
            this.value = value;
            this.weight = weight;
        }

        public double getRatio() {
            return value / weight;
        }

        @Override
        public String toString() {
            return String.format("%s (Value: %.1f, Weight: %.1f, Ratio: %.2f)", name, value, weight, getRatio());
        }
    }

    public static class SelectedResource {
        public TrainingResource resource;
        public double fraction; // Fraction taken (between 0.0 and 1.0)

        public SelectedResource(TrainingResource resource, double fraction) {
            this.resource = resource;
            this.fraction = fraction;
        }

        public double getTakenValue() {
            return resource.value * fraction;
        }

        public double getTakenWeight() {
            return resource.weight * fraction;
        }
    }

    /**
     * Fractional Knapsack Algorithm: Allocates training resources to maximize benefit.
     * Items are sorted by value/weight ratio descending using custom insertion sort.
     */
    public static List<SelectedResource> allocateResources(List<TrainingResource> resources, double capacity) {
        List<SelectedResource> selected = new ArrayList<>();
        if (resources == null || resources.isEmpty() || capacity <= 0) {
            return selected;
        }

        // Copy list to sort
        List<TrainingResource> sortedList = new ArrayList<>(resources);

        // Custom Insertion Sort by value/weight ratio in descending order
        for (int i = 1; i < sortedList.size(); i++) {
            TrainingResource key = sortedList.get(i);
            int j = i - 1;
            while (j >= 0 && sortedList.get(j).getRatio() < key.getRatio()) {
                sortedList.set(j + 1, sortedList.get(j));
                j--;
            }
            sortedList.set(j + 1, key);
        }

        double remainingCapacity = capacity;
        for (TrainingResource resource : sortedList) {
            if (remainingCapacity == 0) break;

            if (resource.weight <= remainingCapacity) {
                // Take whole item
                selected.add(new SelectedResource(resource, 1.0));
                remainingCapacity -= resource.weight;
            } else {
                // Take fraction
                double fraction = remainingCapacity / resource.weight;
                selected.add(new SelectedResource(resource, fraction));
                remainingCapacity = 0; // Knapsack is full
            }
        }

        return selected;
    }
}
