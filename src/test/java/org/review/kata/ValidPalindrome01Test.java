package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidPalindrome01Test {
    private ValidPalindrome01 validPalindrome1;

    @BeforeEach
    void setUp() {
        validPalindrome1 = new ValidPalindrome01();
    }

    @Test
    void isPalindrome() {
        boolean result1 = validPalindrome1.isPalindrome("A man, a plan, a canal: Panama");
        boolean result2 = validPalindrome1.isPalindrome("ab_a");
        assertTrue(result1);
        assertTrue(result2);
    }
}