package org.review.wrong_answer_archive;

public class CutNSquareArray {
    public int[] solution(int n, long left, long right) {
        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {
            arr[i / n][i % n] = i;
            arr[i % n][i / n] = i;
        }

        return new int[] {};
    }
}
