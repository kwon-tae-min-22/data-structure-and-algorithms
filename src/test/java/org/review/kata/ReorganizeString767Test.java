package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReorganizeString767Test {
    private ReorganizeString767 reorganizeString767;

    @BeforeEach
    void setUp() {
        reorganizeString767 = new ReorganizeString767();
    }

    @Test
    void reorganizeString() {
        String result1 = reorganizeString767.reorganizeString("aab");
        String result2 = reorganizeString767.reorganizeString("aaab");

        assertEquals("aba", result1);
        assertEquals("", result2);
    }
}