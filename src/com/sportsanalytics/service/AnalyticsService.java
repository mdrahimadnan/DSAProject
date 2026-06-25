package com.sportsanalytics.service;

import com.sportsanalytics.algorithms.*;
import com.sportsanalytics.datastructures.FenwickTree;
import com.sportsanalytics.datastructures.Graph;
import com.sportsanalytics.datastructures.SegmentTree;
import com.sportsanalytics.model.Athlete;
import com.sportsanalytics.model.Match;
import java.util.*;

/**
 * Service providing high-level analytics operations using manual DSA algorithms.
 */
public class AnalyticsService {
    private Graph venueGraph; // Network of stadium venues and travel distances
    private Map<Integer, String> venueNames;

    public AnalyticsService() {
        this.venueGraph = new Graph(false); // Undirected travel paths
        this.venueNames = new HashMap<>();
        initializeVenueNetwork();
    }

    private void initializeVenueNetwork() {
        // Define stadium nodes
        venueNames.put(1, "Central Stadium (Metro)");
        venueNames.put(2, "Olympic Arena (North)");
        venueNames.put(3, "Westside Field (Suburbs)");
        venueNames.put(4, "East Coast Aquatic Center");
        venueNames.put(5, "North Gymnasium (Coliseum)");
        venueNames.put(6, "South Track Park");
        venueNames.put(7, "Summit Dome (High Altitude)");
        venueNames.put(8, "Valley Sports Complex");

        for (int id : venueNames.keySet()) {
            venueGraph.addVertex(id);
        }

        // Add weighted edges (distances/travel times in kilometers)
        venueGraph.addEdge(1, 2, 10.5); // Central -> Olympic
        venueGraph.addEdge(1, 3, 15.0); // Central -> Westside
        venueGraph.addEdge(1, 6, 8.2);  // Central -> South Track
        venueGraph.addEdge(2, 5, 12.0); // Olympic -> North Gym
        venueGraph.addEdge(2, 7, 25.4); // Olympic -> Summit Dome
        venueGraph.addEdge(3, 4, 18.3); // Westside -> East Coast
        venueGraph.addEdge(3, 8, 14.1); // Westside -> Valley
        venueGraph.addEdge(4, 8, 9.5);  // East Coast -> Valley
        venueGraph.addEdge(5, 7, 16.2); // North Gym -> Summit Dome
        venueGraph.addEdge(6, 8, 22.1); // South Track -> Valley
    }

    public Graph getVenueGraph() {
        return venueGraph;
    }

    public String getVenueName(int id) {
        return venueNames.getOrDefault(id, "Unknown Venue #" + id);
    }

    public Map<Integer, String> getVenueNames() {
        return venueNames;
    }

    // --- Tree Analytics Helpers ---

    /**
     * Executes a Segment Tree range maximum query on an athlete's performances.
     */
    public int queryPeakPerformance(Athlete athlete, int startIdx, int endIdx) {
        if (athlete == null || athlete.getPerformances().length == 0) {
            return -1;
        }
        SegmentTree segmentTree = new SegmentTree(athlete.getPerformances());
        return segmentTree.queryMax(startIdx, endIdx);
    }

    /**
     * Executes a Segment Tree range sum query on an athlete's performances.
     */
    public int queryPerformanceSum(Athlete athlete, int startIdx, int endIdx) {
        if (athlete == null || athlete.getPerformances().length == 0) {
            return 0;
        }
        SegmentTree segmentTree = new SegmentTree(athlete.getPerformances());
        return segmentTree.querySum(startIdx, endIdx);
    }

    /**
     * Executes a Fenwick Tree cumulative sum query on an athlete's performances.
     */
    public int queryCumulativePerformance(Athlete athlete, int endIdx) {
        if (athlete == null || athlete.getPerformances().length == 0) {
            return 0;
        }
        FenwickTree fenwickTree = new FenwickTree(athlete.getPerformances());
        return fenwickTree.query(endIdx);
    }

    // --- Custom Sorting Helpers ---

    public List<Athlete> sortByScoreDescending(List<Athlete> list) {
        List<Athlete> sorted = new ArrayList<>(list);
        MergeSort.sort(sorted);
        return sorted;
    }

    public List<Athlete> sortByWinsDescending(List<Athlete> list) {
        List<Athlete> sorted = new ArrayList<>(list);
        QuickSort.sort(sorted);
        return sorted;
    }

    public List<Athlete> sortByScoreAscending(List<Athlete> list) {
        List<Athlete> sorted = new ArrayList<>(list);
        HeapSort.sort(sorted);
        return sorted;
    }

    public List<Athlete> sortByAgeAscending(List<Athlete> list) {
        List<Athlete> sorted = new ArrayList<>(list);
        CountingSort.sort(sorted);
        return sorted;
    }

    public List<Athlete> sortByIdAscending(List<Athlete> list) {
        List<Athlete> sorted = new ArrayList<>(list);
        RadixSort.sort(sorted);
        return sorted;
    }
}
