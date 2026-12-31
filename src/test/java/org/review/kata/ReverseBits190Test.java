package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReverseBits190Test {
    private ReverseBits190 reverseBits190;

    @BeforeEach
    void setUp() {
        reverseBits190 = new ReverseBits190();
    }

    @Test
    void reverseBits() {
        assertEquals(964176192, reverseBits190.reverseBits(43261596));
        assertEquals(0, reverseBits190.reverseBits(0));
    }

    @Test
    void reverseBits2() {
        assertEquals(964176192, reverseBits190.reverseBits2(43261596));
        assertEquals(0, reverseBits190.reverseBits2(0));
    }
}