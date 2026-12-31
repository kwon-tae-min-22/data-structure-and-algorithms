package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinimumWindow82Test {
    private MinimumWindow82 minimumWindow;

    @BeforeEach
    void setUp() {
        minimumWindow = new MinimumWindow82();
    }

    @Test
    void minWindow() {
        String result1 = minimumWindow.minWindow("ABDOBECODEBANC", "ABC");
        String result2 = minimumWindow.minWindow("ABBBBCCCAAABBCCACCBBABC", "ABC");
        String result3 = minimumWindow.minWindow("DDDDDDDDDDDDDDDDDDDDABC", "ABC");
        assertEquals("BANC", result1);
        assertEquals("ABC", result2);
        assertEquals("ABC", result3);
    }
}
