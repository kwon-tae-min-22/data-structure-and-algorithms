package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SingleNumber136Test {
    private SingleNumber136 singleNumber136;
    @BeforeEach
    void setUp() {
        singleNumber136 = new SingleNumber136();
    }

    @Test
    void singleNumber() {
        int[] nums = {4, 1, 2, 1, 2};
        int result = singleNumber136.singleNumber(nums);
        assertEquals(4, result);
    }
}