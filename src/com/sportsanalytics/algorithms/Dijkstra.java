package com.sportsanalytics.algorithms;

import com.sportsanalytics.datastructures.Graph;
import com.sportsanalytics.model.Edge;
import java.util.*;

/**
 * Custom implementation of Dijkstra's Algorithm for shortest path routing between venues.
 */
public class Dijkstra {

    public static class PathResult {
        public Map<Integer, Double> distances;
        public Map<Integer, Integer> parents;

        public PathResult(Map<Integer, Double> distances, Map<Integer, Integer> parents) {
            this.distances = distances;
            this.parents = parents;
        }
    }

    private static class NodeDistance implements Comparable<NodeDistance> {
        int node;
        double distance;

        NodeDistance(int node, double distance) {
            this.node = node;
            this.distance = distance;
        }

        @Override
        public int compareTo(NodeDistance other) {
            return Double.compare(this.distance, other.distance);
        }
    }

    /**
     * Computes the shortest distance from start node to all other nodes in the graph.
     */
    public static PathResult computeShortestPaths(Graph graph, int start) {
        Map<Integer, Double> distances = new HashMap<>();
        Map<Integer, Integer> parents = new HashMap<>();
        PriorityQueue<NodeDistance> pq = new PriorityQueue<>();
        Set<Integer> settled = new HashSet<>();

        // Initialize distances
        for (int v : graph.getVertices()) {
            distances.put(v, Double.MAX_VALUE);
            parents.put(v, -1);
        }

        distances.put(start, 0.0);
        pq.add(new NodeDistance(start, 0.0));

        while (!pq.isEmpty()) {
            int u = pq.poll().node;

            if (settled.contains(u)) continue;
            settled.add(u);

            for (Edge edge : graph.getNeighbors(u)) {
                int v = edge.getDestination();
                if (!settled.contains(v)) {
                    double newDist = distances.get(u) + edge.getWeight();
                    if (newDist < distances.get(v)) {
                        distances.put(v, newDist);
                        parents.put(v, u);
                        pq.add(new NodeDistance(v, newDist));
                    }
                }
            }
        }

        return new PathResult(distances, parents);
    }

    /**
     * Reconstructs the path from start to end using the parent map.
     */
    public static List<Integer> reconstructPath(Map<Integer, Integer> parents, int start, int end) {
        List<Integer> path = new LinkedList<>();
        if (parents.get(end) == null && start != end) {
            return path; // No path exists
        }

        int curr = end;
        while (curr != -1) {
            path.add(0, curr);
            if (curr == start) break;
            curr = parents.get(curr);
        }

        if (path.isEmpty() || path.get(0) != start) {
            return new ArrayList<>(); // Path is broken
        }
        return path;
    }
}
