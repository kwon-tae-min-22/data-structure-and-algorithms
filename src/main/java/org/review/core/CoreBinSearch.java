package org.review.core;

public class CoreBinSearch {
    public static void main(String[] args) {
        int[] x = {1, 2, 3, 4, 6, 7, 8, 8, 9, 10};
        System.out.println(binSearch(x, x.length, 8));
    }

    public static int binSearch(int[] a, int length, int key) {
        int pl = 0; // 첫 시작점
        int pr = length - 1;

        do {
            int index = (pl + pr) / 2;
            if (key == a[index]) return index;
            else if (key > a[index]) pl = index + 1;
            else pr = index - 1;
        } while (pl <= pr);

        return -1;
    }
}
