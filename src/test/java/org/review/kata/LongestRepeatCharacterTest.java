package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LongestRepeatCharacterTest {
    private LongestRepeatCharacter83 longestRepeatCharacter83;

    @BeforeEach
    void setUp() {
        longestRepeatCharacter83 = new LongestRepeatCharacter83();
    }

    @Test
    void characterReplacement() {
        int result1 = longestRepeatCharacter83.characterReplacement("ABAB", 2);
        int result2 = longestRepeatCharacter83.characterReplacement("AABABBA", 1);
        int result3 = longestRepeatCharacter83.characterReplacement("AAAA", 2);

        assertEquals(4, result1);
        assertEquals(4, result2);
        assertEquals(4, result3);
    }
}