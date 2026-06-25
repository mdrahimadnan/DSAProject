package com.sportsanalytics.algorithms;

import com.sportsanalytics.model.Athlete;
import java.util.List;

/**
 * Custom Counting Sort implementation to sort Athletes by age (ascending).
 */
public class CountingSort {

    public static void sort(List<Athlete> athletes) {
        if (athletes == null || athletes.size() < 2) {
            return;
        }

        // Find the min and max age to construct count array size dynamically
        int minAge = athletes.get(0).getAge();
        int maxAge = athletes.get(0).getAge();
        for (Athlete a : athletes) {
            if (a.getAge() < minAge) minAge = a.getAge();
            if (a.getAge() > maxAge) maxAge = a.getAge();
        }

        int range = maxAge - minAge + 1;
        int[] count = new int[range];
        Athlete[] output = new Athlete[athletes.size()];

        // Store count of each age
        for (Athlete a : athletes) {
            count[a.getAge() - minAge]++;
        }

        // Change count[i] so that count[i] contains actual position of this age in output array
        for (int i = 1; i < range; i++) {
            count[i] += count[i - 1];
        }

        // Build the output array (backward for stable sorting)
        for (int i = athletes.size() - 1; i >= 0; i--) {
            Athlete a = athletes.get(i);
            output[count[a.getAge() - minAge] - 1] = a;
            count[a.getAge() - minAge]--;
        }

        // Copy the output array to athletes list
        for (int i = 0; i < athletes.size(); i++) {
            athletes.set(i, output[i]);
        }
    }
}
