package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KthLargestElement215Test {
    private KthLargestElement215 kthElement215;

    @Test
    void findKthLargest() {
        int[] arr = {3, 2, 1, 5, 6, 4, 4, 5, 6};
        kthElement215 = new KthLargestElement215(arr.length);
        int result = kthElement215.findKthLargest(arr, 6);
        assertEquals(4, result);
    }
}