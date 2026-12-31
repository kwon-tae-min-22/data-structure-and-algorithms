package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MergeIntervals65Test {
    private MergeIntervals65 mergeIntervals;

    @BeforeEach
    void setUp() {
        mergeIntervals = new MergeIntervals65();
    }

    @Test
    void merge() {
        int[][] nums = {{1, 3}, {2, 8}, {10, 13}, {15, 18}};
        int[][] expected = {{1, 8}, {10, 13}, {15, 18}};
        int[][] result = mergeIntervals.merge(nums);
        assertArrayEquals(expected, result);
    }
}