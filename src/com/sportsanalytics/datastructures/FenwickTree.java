package com.sportsanalytics.datastructures;

/**
 * Custom Fenwick Tree (Binary Indexed Tree) implementation for cumulative sum/score queries.
 * External API is 0-indexed for consistency with SegmentTree.
 */
public class FenwickTree {
    private int[] tree;
    private int n;

    public FenwickTree(int n) {
        this.n = n;
        this.tree = new int[n + 1];
    }

    public FenwickTree(int[] arr) {
        if (arr == null) {
            this.n = 0;
            this.tree = new int[1];
            return;
        }
        this.n = arr.length;
        this.tree = new int[n + 1];
        for (int i = 0; i < n; i++) {
            update(i, arr[i]);
        }
    }

    /**
     * Adds val to the element at index idx (0-indexed externally)
     */
    public void update(int idx, int val) {
        int i = idx + 1; // Convert to 1-indexed
        while (i <= n) {
            tree[i] += val;
            i += i & (-i); // Go to next node (add LSB)
        }
    }

    /**
     * Returns cumulative sum from index 0 to idx (0-indexed externally)
     */
    public int query(int idx) {
        if (idx < 0) return 0;
        if (idx >= n) idx = n - 1;
        int sum = 0;
        int i = idx + 1; // Convert to 1-indexed
        while (i > 0) {
            sum += tree[i];
            i -= i & (-i); // Go to parent (subtract LSB)
        }
        return sum;
    }

    /**
     * Returns cumulative sum in range [L, R] (0-indexed externally, inclusive)
     */
    public int queryRange(int L, int R) {
        if (L > R || L < 0 || R >= n) return 0;
        return query(R) - query(L - 1);
    }

    public int size() {
        return n;
    }
}
