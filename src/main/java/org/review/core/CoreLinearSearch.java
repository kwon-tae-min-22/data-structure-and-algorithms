package org.review.core;

public class CoreLinearSearch {
    static int seqSearch(int[] a, int n, int key) {
        int i = 0;

        while (true) {
            if (i == n) {
                return -1;
            }
            if (a[i] == key) {
                return i;
            }
            i++;
        }
    }

    static int seqSearch2(int[] a, int n, int key) {
        for (int i = 0; i < n; i++) if (a[i] == key) return i;
        return -1;
    }

    static int seqSearchSen(int[] a, int n, int key) {
        int i = 0;
        a[n] = key;
        while (true) {
            if (a[i] == key) break;
            i++;
        }
        return i == n ? -1 : i;
    }

    public static void main(String[] args) {
        int[] x = {1, 3, 5, 67 ,8, 9, 11, 2, 34};
        int[] xSentinel = {1, 3, 5, 67 ,8, 9, 11, 2, 34, 0};
        System.out.println(seqSearch(x, x.length, 67));
        System.out.println(seqSearch2(x, x.length, 67));
        System.out.println(seqSearchSen(xSentinel, xSentinel.length - 1, 100));
    }
}
