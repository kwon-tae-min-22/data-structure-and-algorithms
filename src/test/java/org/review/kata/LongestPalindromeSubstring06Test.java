package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestPalindromeSubstring06Test {
    private LongestPalindromeSubstring06 longestPalindrome;

    @BeforeEach
    void setUp() {
        longestPalindrome = new LongestPalindromeSubstring06();
    }

    @Test
    void longestPalindrome() {
        String result1 = longestPalindrome.longestPalindrome("babad");
        String result2 = longestPalindrome.longestPalindrome("abccd");
        String result3 = longestPalindrome.longestPalindrome("cbbd");
        String result4 = longestPalindrome.longestPalindrome("a");
        String result5 = longestPalindrome.longestPalindrome("ab");

        assertEquals("bab", result1);
        assertEquals("cc", result2);
        assertEquals("bb", result3);
        assertEquals("a", result4);
        assertEquals("b", result5);
    }
}