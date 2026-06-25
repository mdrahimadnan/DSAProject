package com.sportsanalytics.algorithms;

import com.sportsanalytics.model.Athlete;
import java.util.List;

/**
 * Custom Heap Sort implementation to sort Athletes by their score (ascending).
 */
public class HeapSort {

    public static void sort(List<Athlete> athletes) {
        if (athletes == null || athletes.size() < 2) {
            return;
        }
        int n = athletes.size();

        // Build heap (rearrange array)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(athletes, n, i);
        }

        // One by one extract an element from heap
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            swap(athletes, 0, i);

            // call max heapify on the reduced heap
            heapify(athletes, i, 0);
        }
    }

    private static void heapify(List<Athlete> list, int n, int i) {
        int largest = i; // Initialize largest as root
        int l = 2 * i + 1; // left = 2*i + 1
        int r = 2 * i + 2; // right = 2*i + 2

        // If left child is larger than root
        if (l < n && list.get(l).getScore() > list.get(largest).getScore()) {
            largest = l;
        }

        // If right child is larger than largest so far
        if (r < n && list.get(r).getScore() > list.get(largest).getScore()) {
            largest = r;
        }

        // If largest is not root
        if (largest != i) {
            swap(list, i, largest);

            // Recursively heapify the affected sub-tree
            heapify(list, n, largest);
        }
    }

    private static void swap(List<Athlete> list, int i, int j) {
        Athlete temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}
