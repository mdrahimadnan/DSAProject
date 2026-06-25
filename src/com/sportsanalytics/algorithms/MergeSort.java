package com.sportsanalytics.algorithms;

import com.sportsanalytics.model.Athlete;
import java.util.ArrayList;
import java.util.List;

/**
 * Custom Merge Sort implementation to sort Athletes by their score (descending).
 */
public class MergeSort {

    public static void sort(List<Athlete> athletes) {
        if (athletes == null || athletes.size() < 2) {
            return;
        }
        mergeSort(athletes, 0, athletes.size() - 1);
    }

    private static void mergeSort(List<Athlete> list, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(list, left, mid);
            mergeSort(list, mid + 1, right);
            merge(list, left, mid, right);
        }
    }

    private static void merge(List<Athlete> list, int left, int mid, int right) {
        List<Athlete> temp = new ArrayList<>(right - left + 1);

        int i = left;
        int j = mid + 1;

        // Merge in descending order of score
        while (i <= mid && j <= right) {
            if (list.get(i).getScore() >= list.get(j).getScore()) {
                temp.add(list.get(i));
                i++;
            } else {
                temp.add(list.get(j));
                j++;
            }
        }

        while (i <= mid) {
            temp.add(list.get(i));
            i++;
        }

        while (j <= right) {
            temp.add(list.get(j));
            j++;
        }

        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }
    }
}
