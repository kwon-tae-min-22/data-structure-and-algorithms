package org.review.core;

import java.util.Scanner;

public class SeqSearch {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        System.out.println("요솟수: ");
        int length = stdIn.nextInt();
        int[] x = new int[length];

        for (int i = 0; i < length; i++){
        System.out.println("배열 입력: ");
            x[i] = stdIn.nextInt();
        }

        System.out.println("검색할 값: ");
        int key = stdIn.nextInt();

        System.out.println(seqSearch(x, length, key));
    }

    public static int seqSearch(int[] a, int length, int key) {
        for (int i = 0; i < length; i++) {
            if (a[i] == key) return i;
        }
        return -1;
    }
}
