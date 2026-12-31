package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TopKFrequentElements33Test {
    private TopKFrequentElements33 topKFrequentElems;

    @BeforeEach
    void setUp() {
        topKFrequentElems = new TopKFrequentElements33();
    }

    @Test
    void topKFrequent() {
        int[] nums1 = {1, 1, 2, 3, 4, 5, 3, 2, 2, 1, 1, 3, 4, 2};
        int[] nums2 = {5, 5, 4, 3, 2, 1, 3, 4, 4, 5, 5, 3, 2, 4};

        int[] result1 = topKFrequentElems.topKFrequent(nums1, 2);
        int[] result2 = topKFrequentElems.topKFrequent(nums2, 2);

        assertArrayEquals(new int[] {1, 2}, result1);
        assertArrayEquals(new int[] {4, 5}, result2);
    }
}