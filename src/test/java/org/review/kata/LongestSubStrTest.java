package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestSubStrTest {
    private LongestSubStr longestSubStr;

    @BeforeEach
    void setUp() {
        longestSubStr = new LongestSubStr();
    }

    @Test
    void solution() {
        int result = longestSubStr.solution("abcabefcbbc");
        assertEquals(5, result);
    }
}