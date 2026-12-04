package com.chitkara.sementtree;

import java.util.Arrays;
import java.util.Random;

public class SegmentTreeTest {

    private static final int max = 10;
    private static final int elementRange = 20;
    private static final boolean isPrint = max <= 10;
    private static final Random random = new Random();

    private static void runUpdateQuery(SegmentTree st, int[] input) {
        int L = random.nextInt(max);
        int R = random.nextInt(L, max);
        int val = random.nextInt(elementRange);
        System.out.println("updating (" + L + "," + R + ") with val = " + val);
        st.update(L, R, val);
        for (int i = L; i <= R; i++) {
            input[i] += val;
        }
        if(isPrint) {
            System.out.println("input = " + Arrays.toString(input));
            System.out.println(st);
        }
    }

    private static void validateUsingQueries(SegmentTree st, int[] input) {
        for (int i = 0; i < 10; i++) {
            int L = random.nextInt(max);
            int R = random.nextInt(L, max);
            int actual = st.query(L, R);
            int expected = 0;
            for (int j = L; j <= R; j++) {
                expected += input[j];
            }
            System.out.println(i + " : Testing for  (" + L + "," + R + ")  :  expected = " + expected + " and actual = " + actual);
            if (actual != expected) {
                System.out.println("input: " + Arrays.toString(input));
                System.out.println(st);
            }
            assert actual == expected;
        }

    }

    public static void main(String[] args) {
        int[] input = new int[max];

        for (int i = 0; i < max; i++) {
            input[i] = random.nextInt(elementRange);
        }
        SegmentTree st = new SegmentTree(input);
        if(isPrint) {
            System.out.println("input = " + Arrays.toString(input));
            System.out.println(st);
        }
        validateUsingQueries(st, input);
        runUpdateQuery(st, input);
        validateUsingQueries(st, input);
        runUpdateQuery(st, input);
        validateUsingQueries(st, input);
        runUpdateQuery(st, input);
        validateUsingQueries(st, input);
        runUpdateQuery(st, input);
        validateUsingQueries(st, input);
        runUpdateQuery(st, input);
        validateUsingQueries(st, input);
    }
}
