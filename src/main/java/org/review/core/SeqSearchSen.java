package org.review.core;

public class SeqSearchSen {
    private static int seqSearch(int[] x, int length, int key) {
        for (int i = 0; i < length; i++) { // 배열의 마지막에 도달했는지 판단한다.
            if (key == x[i]) return x[i];
        }
        return -1;
    }
    private static int seqSearchSen(int[] y, int length, int key) {
        int i = 0;
        y[length] = key;
        while (true) {
            if (y[i] == key) {
                break;
            }
            i++;
        }
        return i == length ? -1 : i;
    }

    public static void main(String[] args) {
        int key = 11;

        int[] x = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; // 일반 선형검색
        int[] y = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 0}; // 보초법

        System.out.println(seqSearch(x, x.length, key));
        System.out.println(seqSearchSen(y, y.length, key));
    }
}
