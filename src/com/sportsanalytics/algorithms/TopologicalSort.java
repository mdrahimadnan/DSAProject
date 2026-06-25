package com.sportsanalytics.algorithms;

import com.sportsanalytics.datastructures.Graph;
import com.sportsanalytics.model.Edge;
import java.util.*;

/**
 * Custom implementation of Topological Sort using Kahn's Algorithm (In-degree queue method).
 */
public class TopologicalSort {

    /**
     * Performs a topological sort on a Directed Acyclic Graph (DAG).
     * Returns a list of vertex IDs in topological order, or null if a cycle is detected.
     */
    public static List<Integer> sort(Graph graph) {
        if (!graph.isDirected()) {
            return null; // Topological sort is only defined for directed graphs
        }

        Map<Integer, Integer> inDegree = new HashMap<>();
        Set<Integer> vertices = graph.getVertices();

        // Initialize in-degrees to 0
        for (int v : vertices) {
            inDegree.put(v, 0);
        }

        // Compute in-degrees
        for (int u : vertices) {
            for (Edge edge : graph.getNeighbors(u)) {
                int v = edge.getDestination();
                inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
            }
        }

        // Enqueue all vertices with in-degree 0
        Queue<Integer> queue = new LinkedList<>();
        for (int v : vertices) {
            if (inDegree.get(v) == 0) {
                queue.add(v);
            }
        }

        List<Integer> sortedList = new ArrayList<>();

        while (!queue.isEmpty()) {
            int u = queue.poll();
            sortedList.add(u);

            for (Edge edge : graph.getNeighbors(u)) {
                int v = edge.getDestination();
                inDegree.put(v, inDegree.get(v) - 1);
                if (inDegree.get(v) == 0) {
                    queue.add(v);
                }
            }
        }

        // Check for cycles
        if (sortedList.size() != vertices.size()) {
            return null; // Cycle detected, topological sort not possible
        }

        return sortedList;
    }
}
