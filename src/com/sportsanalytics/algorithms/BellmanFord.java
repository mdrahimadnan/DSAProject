package com.sportsanalytics.algorithms;

import com.sportsanalytics.datastructures.Graph;
import com.sportsanalytics.model.Edge;
import java.util.*;

/**
 * Custom implementation of the Bellman-Ford algorithm to compute shortest paths and detect negative cycles.
 */
public class BellmanFord {

    public static class Result {
        public boolean hasNegativeCycle;
        public Map<Integer, Double> distances;
        public Map<Integer, Integer> parents;

        public Result(boolean hasNegativeCycle, Map<Integer, Double> distances, Map<Integer, Integer> parents) {
            this.hasNegativeCycle = hasNegativeCycle;
            this.distances = distances;
            this.parents = parents;
        }
    }

    /**
     * Computes the shortest distance from start node to all other nodes in the graph.
     * Detects negative-weight cycles.
     */
    public static Result computeShortestPaths(Graph graph, int start) {
        Map<Integer, Double> distances = new HashMap<>();
        Map<Integer, Integer> parents = new HashMap<>();
        Set<Integer> vertices = graph.getVertices();
        int vCount = vertices.size();

        // Initialize distances
        for (int v : vertices) {
            distances.put(v, Double.MAX_VALUE);
            parents.put(v, -1);
        }
        distances.put(start, 0.0);

        List<Edge> allEdges = graph.getAllEdges();

        // Relax all edges V - 1 times
        for (int i = 1; i <= vCount - 1; i++) {
            for (Edge edge : allEdges) {
                int u = edge.getSource();
                int v = edge.getDestination();
                double weight = edge.getWeight();

                if (distances.get(u) != Double.MAX_VALUE && distances.get(u) + weight < distances.get(v)) {
                    distances.put(v, distances.get(u) + weight);
                    parents.put(v, u);
                }
            }
        }

        // Check for negative-weight cycles
        boolean hasNegativeCycle = false;
        for (Edge edge : allEdges) {
            int u = edge.getSource();
            int v = edge.getDestination();
            double weight = edge.getWeight();

            if (distances.get(u) != Double.MAX_VALUE && distances.get(u) + weight < distances.get(v)) {
                hasNegativeCycle = true;
                break;
            }
        }

        return new Result(hasNegativeCycle, distances, parents);
    }
}
