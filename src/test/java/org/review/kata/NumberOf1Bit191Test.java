package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumberOf1Bit191Test {
    private NumberOf1Bit191 numberOf1Bit191;
    @BeforeEach
    void setUp() {
        numberOf1Bit191 = new NumberOf1Bit191();
    }

    @Test
    void hammingWeight() {
        int result = numberOf1Bit191.hammingWeight(9);
        assertEquals(2, result);
    }
}