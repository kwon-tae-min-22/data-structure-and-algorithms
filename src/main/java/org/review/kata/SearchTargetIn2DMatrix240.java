package org.review.kata;

import java.util.*;

public class SearchTargetIn2DMatrix240 {
    // O(m log n)
    public boolean searchMatrix(int[][] matrix, int target) {
        int[] tmp = new int[matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            tmp[i] = matrix[i][0];
        }

        int pivot = Arrays.binarySearch(tmp, target);
        if (pivot > -1) {
            return true;
        } else {
            pivot *= -1;
        }

        pivot = Math.min(matrix.length, pivot);

        for (int i = pivot - 1; i >= 0; i--) {
            if (Arrays.binarySearch(matrix[i], target) > -1) return true;
        }

        return false;
    }

    // O(m + n)
    public boolean searchMatrix2(int[][] matrix, int target) {
        return false;
    }
}
