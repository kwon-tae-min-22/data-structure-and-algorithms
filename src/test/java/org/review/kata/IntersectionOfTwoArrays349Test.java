package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class IntersectionOfTwoArrays349Test {
    private IntersectionOfTwoArrays349 intersectionOfTwoArrays349;

    @BeforeEach
    void setUp() {
        intersectionOfTwoArrays349 = new IntersectionOfTwoArrays349();
    }

    @Test
    void intersection() {
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};

        int[] nums3 = {4, 9, 5};
        int[] nums4 = {9, 4, 9, 8, 4};

        int[] result1 = intersectionOfTwoArrays349.intersection(nums1, nums2);
        int[] result2 = intersectionOfTwoArrays349.intersection(nums3, nums4);

        assertArrayEquals(new int[] {2}, result1);
        assertArrayEquals(new int[] {4, 9}, result2);
    }
}