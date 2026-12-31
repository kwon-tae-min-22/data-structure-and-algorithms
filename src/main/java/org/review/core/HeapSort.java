package org.review.core;

public class HeapSort {
    static Swap swap = new Swap();

    public static void downHeap(int[] a, int left, int right) {
        int tmp = a[left];
        int child;
        int parent;

        for (parent = left; parent < (right + 1) / 2; parent = child) {
            int cl = parent * 2 + 1;
            int cr = cl + 1;
            child = (cr <= right && a[cr] > a[cl]) ? cr : cl;
            if (tmp >= a[child]) break;
            a[parent] = a[child];
        }
        a[parent] = tmp;
    }

    static int[] heapSort(int[] a, int n) {
        for (int i = (n - 1) / 2; i >= 0; i--)
            downHeap(a, i, n - 1);

        for (int i = n - 1; i > 0; i--) {
            swap.swap(a, 0, i);
            downHeap(a, 0, i - 1);
        }

        return a;
    }
}
