package org.review.core;

import java.util.Arrays;

public class CoreReversArray {

    public static void main(String[] args) {
        int[] x = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] y = reverse(x);
        System.out.println(Arrays.toString(y));
    }

    private static int[] reverse(int[] x) {
        int lengthOfX = x.length;
        int[] reversedIntArray = new int[lengthOfX];
        for (int i = 0; i < lengthOfX / 2; i++) {
            reversedIntArray[i] = x[lengthOfX - i - 1];
            reversedIntArray[lengthOfX - i - 1] = x[i];
        }
        return reversedIntArray;
    }
}
