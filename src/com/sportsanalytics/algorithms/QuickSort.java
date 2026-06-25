package com.sportsanalytics.algorithms;

import com.sportsanalytics.model.Athlete;
import java.util.List;

/**
 * Custom Quick Sort implementation to sort Athletes by their wins (descending).
 */
public class QuickSort {

    public static void sort(List<Athlete> athletes) {
        if (athletes == null || athletes.size() < 2) {
            return;
        }
        quickSort(athletes, 0, athletes.size() - 1);
    }

    private static void quickSort(List<Athlete> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private static int partition(List<Athlete> list, int low, int high) {
        // Pivot is chosen as the last element
        Athlete pivot = list.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            // Sort descending: elements with higher wins go to the left
            if (list.get(j).getWins() >= pivot.getWins()) {
                i++;
                swap(list, i, j);
            }
        }
        swap(list, i + 1, high);
        return i + 1;
    }

    private static void swap(List<Athlete> list, int i, int j) {
        Athlete temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}
