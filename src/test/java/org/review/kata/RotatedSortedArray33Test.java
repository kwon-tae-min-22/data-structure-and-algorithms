package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RotatedSortedArray33Test {
    private RotatedSortedArray33 rotatedSortedArray33;
    @BeforeEach
    void setUp() {
        rotatedSortedArray33 = new RotatedSortedArray33();
    }

    @Test
    void search() {
        int[] nums1 = {4, 5, 6, 7, 0, 1, 2};
        int[] nums2 = {1, 2, 3, 4, 5, 6, 0};

        int result1 = rotatedSortedArray33.search(nums1, 0);
        int result2 = rotatedSortedArray33.search(nums2, 3);

        assertEquals(4, result1);
        assertEquals(2, result2);
    }
}