package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScovilleScale29Test {
    private ScovilleScale29 scovilleScale29;

    @BeforeEach
    void setUp() {
        scovilleScale29 = new ScovilleScale29();
    }

    @Test
    void solution() {
        int[] scoville1 = {1, 2, 3, 9, 10, 12};
        int[] scoville2 = {1, 2};
        int[] scoville3 = {9, 10, 12};

        int result1 = scovilleScale29.solution(scoville1, 7);
        int result2 = scovilleScale29.solution(scoville2, 7);
        int result3 = scovilleScale29.solution(scoville3, 7);

        assertEquals(2, result1);
        assertEquals(-1, result2);
        assertEquals(0, result3);
    }
}
