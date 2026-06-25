package com.sportsanalytics.datastructures;

/**
 * Custom Segment Tree implementation for Range Queries (Maximum and Sum) over performance data.
 */
public class SegmentTree {
    private int[] treeMax;
    private int[] treeSum;
    private int n;
    private int[] data;

    public SegmentTree(int[] arr) {
        if (arr == null || arr.length == 0) {
            this.n = 0;
            this.data = new int[0];
            this.treeMax = new int[0];
            this.treeSum = new int[0];
            return;
        }
        this.n = arr.length;
        this.data = new int[n];
        System.arraycopy(arr, 0, this.data, 0, n);
        this.treeMax = new int[4 * n];
        this.treeSum = new int[4 * n];
        build(1, 0, n - 1);
    }

    private void build(int node, int start, int end) {
        if (start == end) {
            treeMax[node] = data[start];
            treeSum[node] = data[start];
            return;
        }

        int mid = (start + end) / 2;
        int leftNode = 2 * node;
        int rightNode = 2 * node + 1;

        build(leftNode, start, mid);
        build(rightNode, mid + 1, end);

        treeMax[node] = Math.max(treeMax[leftNode], treeMax[rightNode]);
        treeSum[node] = treeSum[leftNode] + treeSum[rightNode];
    }

    /**
     * Query range maximum score in [L, R] (0-indexed inclusive)
     */
    public int queryMax(int L, int R) {
        if (n == 0 || L < 0 || R >= n || L > R) return -1;
        return queryMaxRec(1, 0, n - 1, L, R);
    }

    private int queryMaxRec(int node, int start, int end, int L, int R) {
        if (R < start || end < L) {
            return Integer.MIN_VALUE; // Out of range
        }
        if (L <= start && end <= R) {
            return treeMax[node]; // Current segment is completely inside range
        }

        int mid = (start + end) / 2;
        int p1 = queryMaxRec(2 * node, start, mid, L, R);
        int p2 = queryMaxRec(2 * node + 1, mid + 1, end, L, R);

        return Math.max(p1, p2);
    }

    /**
     * Query range sum of scores in [L, R] (0-indexed inclusive)
     */
    public int querySum(int L, int R) {
        if (n == 0 || L < 0 || R >= n || L > R) return 0;
        return querySumRec(1, 0, n - 1, L, R);
    }

    private int querySumRec(int node, int start, int end, int L, int R) {
        if (R < start || end < L) {
            return 0; // Out of range
        }
        if (L <= start && end <= R) {
            return treeSum[node];
        }

        int mid = (start + end) / 2;
        int p1 = querySumRec(2 * node, start, mid, L, R);
        int p2 = querySumRec(2 * node + 1, mid + 1, end, L, R);

        return p1 + p2;
    }

    /**
     * Update value at index to newVal
     */
    public void update(int idx, int newVal) {
        if (n == 0 || idx < 0 || idx >= n) return;
        data[idx] = newVal;
        updateRec(1, 0, n - 1, idx, newVal);
    }

    private void updateRec(int node, int start, int end, int idx, int newVal) {
        if (start == end) {
            treeMax[node] = newVal;
            treeSum[node] = newVal;
            return;
        }

        int mid = (start + end) / 2;
        if (idx <= mid) {
            updateRec(2 * node, start, mid, idx, newVal);
        } else {
            updateRec(2 * node + 1, mid + 1, end, idx, newVal);
        }

        treeMax[node] = Math.max(treeMax[2 * node], treeMax[2 * node + 1]);
        treeSum[node] = treeSum[2 * node] + treeSum[2 * node + 1];
    }

    public int size() {
        return n;
    }
}
