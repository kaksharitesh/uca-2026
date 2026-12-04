package com.chitkara.sementtree;

import java.util.Arrays;

public class SegmentTree {
    private final int[] st;
    private final int[] pendingUpdates;
    private final int size;

    public SegmentTree(int[] input) {
        size = input.length;
        this.st = new int[4 * size];
        this.pendingUpdates = new int[4 * size];
        build(0, 0, size - 1, input);
    }


    private int getLeft(int i) {
        return 2 * i + 1;
    }

    private int getRight(int i) {
        return 2 * i + 2;
    }

    @Override
    public String toString() {
        return
                "segmentTree = " + Arrays.toString(st) +
                        "\npendingUpdates = " + Arrays.toString(pendingUpdates);
    }

    private void build(int index, int L, int R, int[] input) {
        if (index >= st.length) return;
        if (L == R) {
            st[index] = input[L];
            return;
        }
        int mid = (L + R) / 2;
        build(getLeft(index), L, mid, input);
        build(getRight(index), mid + 1, R, input);
        st[index] = st[getLeft(index)] + st[getRight(index)];
    }

    public int query(final int l, final int r) {
        return query(0, 0, size - 1, l, r);
    }

    private int query(int index, int L, int R, final int l, final int r) {
        if (index >= st.length) return 0;
        applyPendingUpdates(index, L, R);
        if (R < l || L > r) return 0;
        if (L >= l && R <= r) return st[index];
        int mid = (L + R) / 2;
        int left = query(getLeft(index), L, mid, l, r);
        int right = query(getRight(index), mid + 1, R, l, r);
        return left + right;
    }

    public void update(int l, int r, int val) {
        update(0, 0, size - 1, l, r, val);
    }

    private void update(int index, int L, int R, int l, int r, int val) {
        if (index >= st.length) return;
        applyPendingUpdates(index, L, R);
        if (R < l || L > r) return;
        if (L == R) {
            st[index] += val;
            return;
        }
        if (L >= l && R <= r) {
            st[index] += val * (R - L + 1);
            pendingUpdates[getLeft(index)] += val;
            pendingUpdates[getRight(index)] += val;
            return;
        }
        int mid = (L + R) / 2;
        update(getLeft(index), L, mid, l, r, val);
        update(getRight(index), mid + 1, R, l, r, val);
        st[index] = st[getLeft(index)] + st[getRight(index)];

    }

    private void applyPendingUpdates(int index, int L, int R) {
        if (pendingUpdates[index] > 0) {
            st[index] += pendingUpdates[index] * (R - L + 1);
            if (L != R) {
                pendingUpdates[getLeft(index)] += pendingUpdates[index];
                pendingUpdates[getRight(index)] += pendingUpdates[index];
            }
            pendingUpdates[index] = 0;
        }
    }
}
