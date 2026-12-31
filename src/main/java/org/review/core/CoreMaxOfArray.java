package org.review.core;

/**
 * 최대값 구하기
 */

public class CoreMaxOfArray {
    static int maxOf(int[] x) {
        int maxNum = x[0];
        for (int i = 1; i < x.length; i++) {
            maxNum = (x[i] > x[i - 1]) ? x[i] : x[i - 1];
        }
        return maxNum;
    }

    public static void main(String[] args) {
        int[] x = {1, 4, 2, 67, 9 ,2, 33, 145};
        System.out.println(maxOf(x));
    }
}
