package com.sportsanalytics.algorithms;

import com.sportsanalytics.model.Athlete;
import java.util.List;

/**
 * Custom Radix Sort implementation to sort Athletes by ID (ascending).
 */
public class RadixSort {

    public static void sort(List<Athlete> athletes) {
        if (athletes == null || athletes.size() < 2) {
            return;
        }

        // Find the maximum ID to know number of digits
        int maxId = athletes.get(0).getId();
        for (Athlete a : athletes) {
            if (a.getId() > maxId) {
                maxId = a.getId();
            }
        }

        // Do counting sort for every digit. Note that instead of passing digit number, exp is passed.
        // exp is 10^i where i is current digit number
        for (int exp = 1; maxId / exp > 0; exp *= 10) {
            countingSortForRadix(athletes, exp);
        }
    }

    private static void countingSortForRadix(List<Athlete> list, int exp) {
        int n = list.size();
        Athlete[] output = new Athlete[n];
        int[] count = new int[10];

        // Store count of occurrences of (ID / exp) % 10
        for (int i = 0; i < n; i++) {
            int digit = (list.get(i).getId() / exp) % 10;
            count[digit]++;
        }

        // Change count[i] so that count[i] now contains actual position of this digit in output[]
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Build the output array
        for (int i = n - 1; i >= 0; i--) {
            int digit = (list.get(i).getId() / exp) % 10;
            output[count[digit] - 1] = list.get(i);
            count[digit]--;
        }

        // Copy the output array to list, so that list now contains sorted numbers according to current digit
        for (int i = 0; i < n; i++) {
            list.set(i, output[i]);
        }
    }
}
