package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TwoSum07Test {
    private TwoSum07 twoSum;

    @BeforeEach
    void setUp() {
        twoSum = new TwoSum07();
    }

    @Test
    void twoSum() {
        int[] nums1 = {2, 7, 11, 15};
        int[] nums2 = {3, 2, 4};
        int[] nums3 = {3, 3};

        int[] result1 = twoSum.twoSum(nums1, 9);
        int[] expected1 = {0, 1};

        int[] result2 = twoSum.twoSum(nums2, 6);
        int[] expected2 = {1, 2};

        int[] result3 = twoSum.twoSum(nums3, 6);
        int[] expected3 = {0, 1};

        assertArrayEquals(expected1, result1);
        assertArrayEquals(expected2, result2);
        assertArrayEquals(expected3, result3);
    }
}