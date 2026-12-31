package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SingleNumber76Test {
    private SingleNumber76 singleNumber76;

    @BeforeEach
    void setUp() {
        singleNumber76 = new SingleNumber76();
    }

    @Test
    void singleNumber() {
        int[] numbers = {1, 3, 2, 1, 3, 5, 5};
        int result = singleNumber76.singleNumber(numbers);
        assertEquals(2, result);
    }
}