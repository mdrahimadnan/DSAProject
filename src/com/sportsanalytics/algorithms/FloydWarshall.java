package com.sportsanalytics.algorithms;

import com.sportsanalytics.datastructures.Graph;
import com.sportsanalytics.model.Edge;
import java.util.*;

/**
 * Custom implementation of the Floyd-Warshall all-pairs shortest path algorithm.
 */
public class FloydWarshall {

    /**
     * Computes the all-pairs shortest path matrix.
     * Returns a 2D matrix where matrix[i][j] is the shortest distance between vertexIds[i] and vertexIds[j].
     */
    public static double[][] computeAllPairs(Graph graph, int[] vertexIds) {
        int n = vertexIds.length;
        double[][] dist = new double[n][n];

        // Create a lookup map for vertex ID to matrix index
        Map<Integer, Integer> vertexIndexMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            vertexIndexMap.put(vertexIds[i], i);
        }

        // Initialize distances
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    dist[i][j] = 0.0;
                } else {
                    dist[i][j] = Double.MAX_VALUE;
                }
            }
        }

        // Populate direct edge weights
        for (int u : graph.getVertices()) {
            Integer uIdx = vertexIndexMap.get(u);
            if (uIdx == null) continue;

            for (Edge edge : graph.getNeighbors(u)) {
                int v = edge.getDestination();
                Integer vIdx = vertexIndexMap.get(v);
                if (vIdx == null) continue;

                // Handle multiple edges by taking the minimum weight
                dist[uIdx][vIdx] = Math.min(dist[uIdx][vIdx], edge.getWeight());
            }
        }

        // Floyd-Warshall main DP state transition
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] != Double.MAX_VALUE && dist[k][j] != Double.MAX_VALUE) {
                        if (dist[i][k] + dist[k][j] < dist[i][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                        }
                    }
                }
            }
        }

        return dist;
    }
}
