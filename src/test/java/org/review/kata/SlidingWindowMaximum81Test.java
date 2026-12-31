package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SlidingWindowMaximum81Test {
    private SlidingWindowMaximum81 slidingWindowMaximum81;

    @BeforeEach
    void setUp() {
        slidingWindowMaximum81 = new SlidingWindowMaximum81();
    }

    @Test
    void maxSlidingWindow() {
        int[] nums1 = {1, 3, -1, -3, 5, 3, 6, 7};
        int[] nums2 = {1, -1};
        int[] expected1 = {3,3,5,5,6,7};
        int[] expected2 = {1, -1};

        int[] result1 = slidingWindowMaximum81.maxSlidingWindow(nums1, 3);
        int[] result2 = slidingWindowMaximum81.maxSlidingWindow(nums2, 1);

        assertArrayEquals(expected1, result1);
        assertArrayEquals(expected2, result2);
    }
}