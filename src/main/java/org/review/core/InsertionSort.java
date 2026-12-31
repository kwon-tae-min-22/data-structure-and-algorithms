package org.review.core;

import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int[] a = {5, 3, 67, 1, 2, 8};
        int n = a.length;

        for (int i = 1; i < n; i++) {
            int j;
            int tmp = a[i];
            for(j = i; j > 0 && a[j - 1] > tmp; j--){
                a[j] = a[j - 1];
            }
            a[j] = tmp;
        }
        System.out.println(Arrays.toString(a));


        int[] b = {5, 3, 67, 1, 2, 8};
        int m = b.length;

        for (int i = 1; i < m; i++) {
            int j;

            for(j = i; j > 0 && b[j - 1] > b[i]; j--){
                b[j] = b[j - 1];
            }
            b[j] = b[i]; // b[i]의 값은 28행에서 변경됐음으로 tmp라는 변수를 별도로 선언하고 사용해줘야 됨.
        }

        System.out.println(Arrays.toString(b));
    }
}
