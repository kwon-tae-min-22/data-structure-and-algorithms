package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SearchTargetIn2DMatrix240Test {
    private SearchTargetIn2DMatrix240 searchTargetIn2DMatrix240;
    @BeforeEach
    void setUp() {
        searchTargetIn2DMatrix240 = new SearchTargetIn2DMatrix240();
    }

    @Test
    void searchMatrix() {
        int[][] matrix1 = {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
        int[][] matrix2 = {
                {1,4,7,11,15},
                {2,5,8,12,19},
                {3,6,9,16,22},
                {10,13,14,17,24},
                {18,21,23,26,30},
                {19,24,26,32,34}
        };

        boolean result1 = searchTargetIn2DMatrix240.searchMatrix(matrix1, 4);
        boolean result2 = searchTargetIn2DMatrix240.searchMatrix(matrix1, 20);
        boolean result3 = searchTargetIn2DMatrix240.searchMatrix(matrix2, 23);

        boolean result4 = searchTargetIn2DMatrix240.searchMatrix2(matrix1, 4);
        boolean result5 = searchTargetIn2DMatrix240.searchMatrix2(matrix1, 20);
        boolean result6 = searchTargetIn2DMatrix240.searchMatrix2(matrix2, 23);

        assertTrue(result1);
        assertFalse(result2);
        assertTrue(result3);

        assertTrue(result4);
        assertFalse(result5);
        assertTrue(result6);
    }
}