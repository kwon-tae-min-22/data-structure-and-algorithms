package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestSubstring32Test {
    private LongestSubstring32 longestSubstring32;
    @BeforeEach
    void setUp() {
        longestSubstring32 = new LongestSubstring32();
    }

    @Test
    void solution() {
        String s1 = "abcabcbb";
        String s2 = "bbbbb";
        String s3 = "pwwkew";

        int expected1 = 3;
        int expected2 = 1;
        int expected3 = 3;

        int result1 = longestSubstring32.lengthOfLongestSubstring(s1);
        int result2 = longestSubstring32.lengthOfLongestSubstring(s2);
        int result3 = longestSubstring32.lengthOfLongestSubstring(s3);

        assertEquals(expected1, result1);
        assertEquals(expected2, result2);
        assertEquals(expected3, result3);
    }
}