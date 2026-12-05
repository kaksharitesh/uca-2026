package com.chitkara;

import org.jetbrains.annotations.NotNull;

import java.util.Iterator;

public class MyList implements Iterable<Integer> {

    private int size;
    private int[] data;
    private int initialSize = 8;

    public MyList() {
        this.size = 0;
        data = new int[initialSize];
    }

    public static void main(String[] args) {
        MyList l = new MyList();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);

        for (int x : l) {
            System.out.println(x);
        }

        //below code is same as for each
        Iterator<Integer> ite = l.iterator();
        while (ite.hasNext()) {
            System.out.println(ite.next());
        }

    }

    public void add(int item) {
        data[size++] = item;
        if (size * 2 > initialSize) {
            int[] temp = new int[2 * initialSize];
            initialSize = 2 * initialSize;
            if (size >= 0) System.arraycopy(data, 0, temp, 0, size);
            data = temp;
        }

    }

    @Override
    public @NotNull Iterator<Integer> iterator() {
        return new Iterator<>() {
            int curr = 0;

            @Override
            public boolean hasNext() {
                return curr < size;
            }

            @Override
            public Integer next() {
                int temp = data[curr];
                curr++;
                curr++;
                return temp;
            }
        };
    }
}
