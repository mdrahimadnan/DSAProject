# SportsAnalytics: Athlete Performance & Tournament Management System

Welcome to the **SportsAnalytics System**, a clean, modular Java Command Line Interface (CLI) application developed to demonstrate core Data Structures and Algorithms (DSA) concepts within a real-world sports management domain.

This project is written in pure Java (SE 8 or higher) with no GUI libraries (Swing, JavaFX) and no external frameworks (Spring Boot) or databases. All databases are managed in-memory using custom implementations of advanced data structures, combined with basic Java collections.

---

## Folders & Package Structure

The source code is organized into clean packages under `src/com/sportsanalytics/` to adhere to Object-Oriented Programming principles:

```
SportsAnalytics/
│
├── bin/                             # Compiled .class files directory (created on build)
│
├── src/                             # Source code root
│   └── com/
│       └── sportsanalytics/
│           ├── Main.java            # Entry point for the CLI program
│           │
│           ├── model/               # Pure model entities
│           │   ├── Athlete.java     # Athlete profile, stats, recent scores, and salary
│           │   ├── Team.java        # Team names, wins/losses, and athlete roster lists
│           │   ├── Match.java       # Match details, teams, scores, and schedule time slots
│           │   ├── Tournament.java  # Tournament name and reference match list
│           │   └── Edge.java        # Weighted edge wrapper for graph vertices
│           │
│           ├── datastructures/      # CUSTOM data structures implemented from scratch
│           │   ├── BST.java         # Binary Search Tree for Athlete ID indexing
│           │   ├── AVLTree.java     # Self-balancing AVL Tree for O(log N) operations
│           │   ├── SegmentTree.java # Range maximum & sum query tree for seasonal performance
│           │   ├── FenwickTree.java # Cumulative sum calculations (Binary Indexed Tree)
│           │   └── Graph.java       # Adjacency list graph with BFS, DFS, and Kruskal's MST
│           │
│           ├── algorithms/          # CUSTOM DSA algorithms implemented from scratch
│           │   ├── MergeSort.java   # Merge Sort (Ranks athletes by rating descending)
│           │   ├── QuickSort.java   # Quick Sort (Ranks athletes by wins descending)
│           │   ├── HeapSort.java    # Heap Sort (Ranks athletes by rating ascending)
│           │   ├── CountingSort.java# Counting Sort (Ranks athletes by age ascending)
│           │   ├── RadixSort.java   # Radix Sort (Sorts athletes by unique ID ascending)
│           │   ├── Dijkstra.java    # Single-source shortest path venue routing solver
│           │   ├── BellmanFord.java # Shortest paths with negative weight bounds & cycle checks
│           │   ├── FloydWarshall.java# All-Pairs shortest path distance matrix solver
│           │   ├── TopologicalSort.java# Kahn's scheduling topological sort for DAG match order
│           │   ├── GreedyAlgorithms.java# Greedy Activity Selection & Fractional Knapsack
│           │   └── DynamicProgramming.java# 0/1 Knapsack roster optimization & LIS scorer
│           │
│           ├── service/             # Controllers connecting CLI modules with data structures
│           │   ├── AthleteService.java# Manages athletes and tree indices (BST/AVL)
│           │   ├── TeamService.java   # Manages team roster structures
│           │   ├── TournamentService.java# Coordinates match dependencies and schedules
│           │   └── AnalyticsService.java# Coordinates graphs, sorting arrays, and range trees
│           │
│           └── utils/               # CLI and helper utilities
│               ├── InputHelper.java # Safe reader for console inputs with validations
│               ├── Menu.java        # Text menus, banner, and formatted table layouts
│               └── SampleData.java  # Preloads 15 athletes, 5 teams, and 20 matches
│
└── README.md                        # Project documentation (this file)
```

---

## Features & DSA Mappings

| Module / Requirement | Technical DSA | Real-world Sports Use Case |
| :--- | :--- | :--- |
| **Athlete Indexing** | **Binary Search Trees (BST)** | Rapid search retrieval of athlete profiles by `AthleteID`. |
| **Database Balancing** | **AVL Trees** | Ensures tree heights remain balanced at $O(\log N)$ for efficient insertion, deletion, and search. |
| **Peak Scorer Analysis** | **Segment Trees (Range Max)** | Queries an athlete's highest score within a range of games (e.g., games 2 to 5). |
| **Performance Trends** | **Segment Trees (Range Sum)** | Sums scores over a range of games to calculate average performance during a season window. |
| **Cumulative Statistics** | **Fenwick Trees (Binary Indexed Tree)** | Computes running totals of points earned by an athlete up to a specific game. |
| **Match Progression** | **Graph Traversals (BFS)** | BFS traces match progression networks or shortest unweighted path between stadium venues. |
| **Deadlock Verification** | **Graph Traversals (DFS)** | DFS detects circular scheduling dependencies or road loops in stadium routing networks. |
| **Optimal Infrastructure** | **Minimum Spanning Tree (Kruskal)** | Spans all stadiums using the minimum total road distance (optimal physical layout). |
| **Shortest Travel Route** | **Dijkstra's Algorithm** | Finds the shortest path and driving route from a home stadium to all other tournament locations. |
| **Alternative Scheduling** | **Bellman-Ford Algorithm** | Solves routing constraints with potential negative modifiers and flags illegal negative cycles. |
| **Full Travel Chart** | **Floyd-Warshall Algorithm** | Computes a complete distance matrix between all pairs of tournament stadiums for trip planning. |
| **Conflict-Free Schedule** | **Topological Sort (Kahn's)** | Orders matches linearly to respect prerequisites (e.g. Semi-Finals must happen after Quarter-Finals). |
| **Performance Ranking** | **Merge Sort / Heap Sort** | Sorted ranking lists of athletes by their performance ratings (overall rating). |
| **Roster Sorting** | **Quick Sort** | Ranks athletes by total match wins. |
| **Age Grouping** | **Counting Sort** | Sorts athletes by age (exploits small integer range). |
| **Index Alignment** | **Radix Sort** | Sorts athletes by their numerical `AthleteID` without key comparisons. |
| **Time Allocation** | **Greedy Activity Selection** | Schedules the maximum number of non-overlapping matches onto a single court. |
| **Resource Distribution** | **Greedy Fractional Knapsack** | Maximizes training nutrition/supplements benefits within a carrying weight limit. |
| **Roster Optimization** | **DP 0/1 Knapsack** | Selects the highest-rated roster of athletes without exceeding a salary cap budget. |
| **Progressive Improvement** | **DP Longest Increasing Subsequence** | Finds the longest sequence of matches where an athlete's score consistently increased. |

---

## How to Compile and Run

Make sure you have Java Development Kit (JDK) 8 or later installed on your system.

### Option 1: Compilation via PowerShell / Command Prompt (Windows)

1. Open a terminal (PowerShell or Command Prompt) and navigate to the project directory:
   ```cmd
   cd c:\adnan\java
   ```

2. Compile all source files into a `bin/` directory:
   ```cmd
   javac -d bin src/com/sportsanalytics/model/*.java src/com/sportsanalytics/datastructures/*.java src/com/sportsanalytics/algorithms/*.java src/com/sportsanalytics/service/*.java src/com/sportsanalytics/utils/*.java src/com/sportsanalytics/Main.java
   ```

3. Run the compiled application:
   ```cmd
   java -cp bin com.sportsanalytics.Main
   ```

### Option 2: Linux / macOS Terminal

1. Open your terminal and navigate to the project directory.
2. Compile the source code:
   ```bash
   mkdir -p bin
   find src -name "*.java" > sources.txt
   javac -d bin @sources.txt
   rm sources.txt
   ```
3. Run the application:
   ```bash
   java -cp bin com.sportsanalytics.Main
   ```

---

## Verifying the Algorithms (Menu Navigation)

When you run the application, it will boot with **15 pre-loaded athletes, 5 teams, 20 scheduled matches, a preconfigured tournament, and an 8-stadium venue graph**. You can test each algorithm immediately:

1. **Athlete Management**: Select Option 1. Search for ID `101` using BST (Option 2) or AVL (Option 3). You will see search execution times in nanoseconds. Choose Option 6 to see the inorder AVL tree traversal listing all athletes in ID order.
2. **Topological Sort**: Select Option 3, then Option 7. It will automatically resolve the match dependency graph and print a deadlock-free tournament progression order.
3. **Range Trees**: Select Option 4, enter athlete ID `101`. Use Option 1 (Segment Tree Range Max) or Option 2 (Segment Tree Range Sum) to query values across indices (e.g. index 2 to 6). Use Option 4 to update a score and see the trees query updated values in real-time.
4. **Sorting**: Select Option 5. You can trigger any of the 5 custom sorts. They will sort the list of athletes in memory and display a formatted table alongside execution times in nanoseconds.
5. **Graph Solvers**: Select Option 6. Execute Dijkstra (Option 1) from stadium `1` to trace travel distances and reconstruct driving directions. Choose Floyd-Warshall (Option 3) to print the full $8 \times 8$ distance matrix.
6. **DP & Greedy**: Select Option 7. Choose Option 1 (Activity Selection) to filter the 10 scheduled matches on Day 1 into the maximum non-overlapping set. Choose Option 3 (0/1 Knapsack) and enter a salary cap (e.g., `250`) to see the optimal team roster selection. Choose Option 4 (LIS) to view the longest sequence of improving match scores for any athlete (e.g., LeBron James).
