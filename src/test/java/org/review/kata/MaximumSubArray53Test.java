package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaximumSubArray53Test {
    private MaximumSubArray53 maximumSubArray53;
    @BeforeEach
    void setUp() {
        maximumSubArray53 = new MaximumSubArray53();
    }

    @Test
    void maxSubArray() {
        int result1 = maximumSubArray53.maxSubArray(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4});
        int result2 = maximumSubArray53.maxSubArray(new int[] {1});
        int result3 = maximumSubArray53.maxSubArray(new int[] {5, 4, -1, 7, 8});

        assertEquals(6, result1);
        assertEquals(1, result2);
        assertEquals(23, result3);
    }
}