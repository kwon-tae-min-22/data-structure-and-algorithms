package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearch704Test {
    private BinarySearch704 binarySearch704;

    @BeforeEach
    void setUp() {
        binarySearch704 = new BinarySearch704();
    }

    @Test
    void search() {
        int[] nums1 = {-1, 0, 3, 5, 9, 12};
        int[] nums2 = {2, 5};

        int result1 = binarySearch704.search(nums1, 9);
        int result2 = binarySearch704.search(nums1, 2);
        int result3 = binarySearch704.search(nums2, 2);

        assertEquals(4, result1);
        assertEquals(-1, result2);
        assertEquals(0, result3);
    }
}