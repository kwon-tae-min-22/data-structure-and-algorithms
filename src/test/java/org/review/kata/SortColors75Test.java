package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SortColors75Test {
    private SortColors75 sortColors75;
    @BeforeEach
    void setUp() {
        sortColors75 = new SortColors75();
    }

    @Test
    void sortColors() {
        int[] nums1 = {2, 0, 1, 2, 1, 0};
        int[] expected1 = {0, 0, 1, 1, 2, 2};

        int[] nums2 = {2, 0, 1};
        int[] expected2 = {0, 1, 2};

        sortColors75.sortColors(nums1);
        sortColors75.sortColors(nums2);

        assertArrayEquals(expected1, nums1);
        assertArrayEquals(expected2, nums2);
    }
}