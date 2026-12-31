package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MajorityElement169Test {
    private MajorityElement169 majorityElement169;

    @BeforeEach
    void setUp() {
        majorityElement169 = new MajorityElement169();
    }

    @Test
    void majorityElement() {
        int result1 = majorityElement169.majorityElement(new int[] {3,2,3});
        int result2 = majorityElement169.majorityElement(new int[] {5, 8, 1, 1, 1, 1, 1, 2, 2});
        int result3 = majorityElement169.majorityElement(new int[] {2, 1, 1, 1, 1, 2, 2, 3, 4, 1});

        assertEquals(3, result1);
        assertEquals(1, result2);
        assertEquals(1, result3);
    }
}