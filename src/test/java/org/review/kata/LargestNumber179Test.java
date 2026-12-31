package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LargestNumber179Test {
    private LargestNumber179 largestNumber179;
    @BeforeEach
    void setUp() {
        largestNumber179 = new LargestNumber179();
    }

    @Test
    void largestNumber() {
        int[] nums = {30, 5, 3, 34, 9};
        String result = largestNumber179.largestNumber(nums);
        assertEquals("9534330", result);
    }
}