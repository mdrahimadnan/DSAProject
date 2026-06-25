package com.sportsanalytics.datastructures;

import com.sportsanalytics.model.Edge;
import java.util.*;

/**
 * Custom Graph data structure representing teams, matches, or venue connections.
 * Uses an adjacency list representation with support for weights and directedness.
 */
public class Graph {
    private Map<Integer, List<Edge>> adjMap;
    private boolean directed;

    public Graph(boolean directed) {
        this.directed = directed;
        this.adjMap = new HashMap<>();
    }

    public void addVertex(int v) {
        adjMap.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(int u, int v, double weight) {
        addVertex(u);
        addVertex(v);
        adjMap.get(u).add(new Edge(u, v, weight));
        if (!directed) {
            adjMap.get(v).add(new Edge(v, u, weight));
        }
    }

    public List<Edge> getNeighbors(int u) {
        return adjMap.getOrDefault(u, new ArrayList<>());
    }

    public Set<Integer> getVertices() {
        return adjMap.keySet();
    }

    public boolean isDirected() {
        return directed;
    }

    public Map<Integer, List<Edge>> getAdjMap() {
        return adjMap;
    }

    public int getVertexCount() {
        return adjMap.size();
    }

    /**
     * Helper to retrieve all edges in the graph (useful for Kruskal's MST).
     */
    public List<Edge> getAllEdges() {
        List<Edge> edges = new ArrayList<>();
        for (int u : adjMap.keySet()) {
            for (Edge e : adjMap.get(u)) {
                // If undirected, add each edge only once by enforcing u < v
                if (!directed) {
                    if (e.getSource() < e.getDestination()) {
                        edges.add(e);
                    }
                } else {
                    edges.add(e);
                }
            }
        }
        return edges;
    }

    /**
     * BFS traversal to find a progression path from start to target.
     * Returns a list of vertex IDs in the path, or empty if no path exists.
     */
    public List<Integer> bfsPath(int start, int target) {
        if (!adjMap.containsKey(start) || !adjMap.containsKey(target)) {
            return Collections.emptyList();
        }

        Queue<Integer> queue = new LinkedList<>();
        Map<Integer, Integer> parentMap = new HashMap<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        boolean found = false;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (curr == target) {
                found = true;
                break;
            }

            for (Edge e : getNeighbors(curr)) {
                int neighbor = e.getDestination();
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parentMap.put(neighbor, curr);
                    queue.add(neighbor);
                }
            }
        }

        if (!found) return Collections.emptyList();

        // Reconstruct path
        List<Integer> path = new LinkedList<>();
        int curr = target;
        while (curr != start) {
            path.add(0, curr);
            curr = parentMap.get(curr);
        }
        path.add(0, start);
        return path;
    }

    /**
     * DFS-based cycle detection.
     * Returns true if there is a cycle/loop in the tournament structures/graph.
     */
    public boolean hasCycle() {
        Set<Integer> visited = new HashSet<>();
        if (directed) {
            Set<Integer> recStack = new HashSet<>();
            for (int v : adjMap.keySet()) {
                if (hasCycleDirectedRec(v, visited, recStack)) {
                    return true;
                }
            }
        } else {
            for (int v : adjMap.keySet()) {
                if (!visited.contains(v)) {
                    if (hasCycleUndirectedRec(v, -1, visited)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean hasCycleDirectedRec(int v, Set<Integer> visited, Set<Integer> recStack) {
        if (recStack.contains(v)) return true;
        if (visited.contains(v)) return false;

        visited.add(v);
        recStack.add(v);

        for (Edge e : getNeighbors(v)) {
            if (hasCycleDirectedRec(e.getDestination(), visited, recStack)) {
                return true;
            }
        }

        recStack.remove(v);
        return false;
    }

    private boolean hasCycleUndirectedRec(int v, int parent, Set<Integer> visited) {
        visited.add(v);

        for (Edge e : getNeighbors(v)) {
            int neighbor = e.getDestination();
            if (!visited.contains(neighbor)) {
                if (hasCycleUndirectedRec(neighbor, v, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }

    /**
     * Disjoint Set Utility for Kruskal's MST.
     */
    private static class DisjointSet {
        private Map<Integer, Integer> parent = new HashMap<>();

        public void makeSet(int v) {
            parent.put(v, v);
        }

        public int find(int v) {
            if (parent.get(v) == v) return v;
            int root = find(parent.get(v));
            parent.put(v, root); // Path compression
            return root;
        }

        public boolean union(int u, int v) {
            int rootU = find(u);
            int rootV = find(v);
            if (rootU != rootV) {
                parent.put(rootU, rootV);
                return true;
            }
            return false;
        }
    }

    /**
     * Kruskal's Minimum Spanning Tree algorithm.
     * Returns a list of edges that form the MST.
     */
    public List<Edge> kruskalMST() {
        List<Edge> mst = new ArrayList<>();
        List<Edge> allEdges = getAllEdges();

        // Sort all edges in non-decreasing order of weights (using basic bubble sort or custom sorting)
        // Since we are writing our own sorting, let's use a quick insertion sort for edges
        for (int i = 1; i < allEdges.size(); i++) {
            Edge key = allEdges.get(i);
            int j = i - 1;
            while (j >= 0 && allEdges.get(j).getWeight() > key.getWeight()) {
                allEdges.set(j + 1, allEdges.get(j));
                j--;
            }
            allEdges.set(j + 1, key);
        }

        DisjointSet ds = new DisjointSet();
        for (int v : adjMap.keySet()) {
            ds.makeSet(v);
        }

        for (Edge e : allEdges) {
            if (ds.union(e.getSource(), e.getDestination())) {
                mst.add(e);
            }
        }
        return mst;
    }
}
