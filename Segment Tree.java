class SegmentTree {
    int[] tree;
    int[] lazy;

    SegmentTree(int n) {
        tree = new int[4 * n];
        lazy = new int[4 * n];
    }

    void pushDown(int node) {
        if (lazy[node] != 0) {
            tree[node * 2] += lazy[node];
            tree[node * 2 + 1] += lazy[node];

            lazy[node * 2] += lazy[node];
            lazy[node * 2 + 1] += lazy[node];

            lazy[node] = 0;
        }
    }

    void updateRange(int node, int lo, int hi,
                     int l, int r, int delta) {

        // No Overlap
        if (r < lo || l > hi)
            return;

        // Complete Overlap
        if (l <= lo && hi <= r) {
            tree[node] += delta;
            lazy[node] += delta;
            return;
        }

        // Partial Overlap
        pushDown(node);

        int mid = (lo + hi) / 2;

        updateRange(node * 2, lo, mid, l, r, delta);
        updateRange(node * 2 + 1, mid + 1, hi, l, r, delta);

        tree[node] = Math.max(tree[node * 2],
                              tree[node * 2 + 1]);
    }

    int queryMax(int node, int lo, int hi,
                 int l, int r) {

        if (r < lo || l > hi)
            return Integer.MIN_VALUE;

        if (l <= lo && hi <= r)
            return tree[node];

        pushDown(node);

        int mid = (lo + hi) / 2;

        return Math.max(
            queryMax(node * 2, lo, mid, l, r),
            queryMax(node * 2 + 1, mid + 1, hi, l, r)
        );
    }
}