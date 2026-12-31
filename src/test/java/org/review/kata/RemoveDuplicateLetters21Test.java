package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicateLetters21Test {
    private RemoveDuplicateLetters21 removeDuplicateLetters;
    @BeforeEach
    void setUp() {
        removeDuplicateLetters = new RemoveDuplicateLetters21();
    }

    @Test
    void solution() {
        String s1 = "dbacdcbc";
        String s2 = "abacb"; // for 문 내 if sentence 디버깅 용
        String s3 = "bacbc"; // for 문 내 if sentence 디버깅 용

        String expected1 = "acdb";
        String expected2 = "abc";
        String expected3 = "abc";

        String result1 = removeDuplicateLetters.removeDuplicateLetters(s1);
        String result2 = removeDuplicateLetters.removeDuplicateLetters(s2);
        String result3 = removeDuplicateLetters.removeDuplicateLetters(s3);

        assertEquals(expected1, result1);
        assertEquals(expected2, result2);
        assertEquals(expected3, result3);
    }
}