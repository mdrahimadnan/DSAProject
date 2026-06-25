package com.sportsanalytics.algorithms;

import com.sportsanalytics.model.Athlete;
import java.util.ArrayList;
import java.util.List;

/**
 * Custom implementation of Dynamic Programming algorithms.
 */
public class DynamicProgramming {

    /**
     * 0/1 Knapsack Algorithm for Team Selection.
     * Selects athletes that maximize total performance score within a budget.
     * Note: We assume budget and salaries are rounded to integers.
     */
    public static List<Athlete> selectRoster(List<Athlete> athletes, int maxBudget) {
        if (athletes == null || athletes.isEmpty() || maxBudget <= 0) {
            return new ArrayList<>();
        }

        int n = athletes.size();
        // dp[i][w] will store the maximum score with i athletes and budget w
        double[][] dp = new double[n + 1][maxBudget + 1];

        // Build table dp[][] in bottom-up manner
        for (int i = 1; i <= n; i++) {
            Athlete athlete = athletes.get(i - 1);
            int weight = (int) Math.round(athlete.getSalary());
            double val = athlete.getScore();

            for (int w = 0; w <= maxBudget; w++) {
                if (weight <= w) {
                    dp[i][w] = Math.max(val + dp[i - 1][w - weight], dp[i - 1][w]);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // Backtrack to find the selected athletes
        List<Athlete> selected = new ArrayList<>();
        int w = maxBudget;
        for (int i = n; i > 0; i--) {
            // If the value is different from the row above, this athlete was selected
            if (dp[i][w] != dp[i - 1][w]) {
                Athlete athlete = athletes.get(i - 1);
                selected.add(athlete);
                w -= (int) Math.round(athlete.getSalary());
            }
        }

        return selected;
    }

    /**
     * Longest Increasing Subsequence (LIS) to analyze athlete improvement trends.
     * Returns the actual sequence of scores that form the longest improving path.
     */
    public static int[] analyzeImprovement(int[] scores) {
        if (scores == null || scores.length == 0) {
            return new int[0];
        }

        int n = scores.length;
        int[] dp = new int[n]; // dp[i] stores the length of LIS ending at index i
        int[] parent = new int[n]; // to reconstruct the subsequence

        // Initialize values
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            parent[i] = -1;
        }

        int maxLength = 1;
        int maxIndex = 0;

        // DP transition
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (scores[j] < scores[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    parent[i] = j;
                }
            }
            if (dp[i] > maxLength) {
                maxLength = dp[i];
                maxIndex = i;
            }
        }

        // Reconstruct the LIS
        int[] temp = new int[maxLength];
        int curr = maxIndex;
        int idx = maxLength - 1;
        while (curr != -1) {
            temp[idx--] = scores[curr];
            curr = parent[curr];
        }

        return temp;
    }
}
