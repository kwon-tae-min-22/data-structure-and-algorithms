package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class WordBreak139Test {
    private WordBreak139 wordBreak139;
    @BeforeEach
    void setUp() {
        wordBreak139 = new WordBreak139();
    }

    @Test
    void wordBreak() {
        boolean result1 = wordBreak139.wordBreak("leetcode", List.of("leet", "code"));
        boolean result2 = wordBreak139.wordBreak("applepenapple", List.of("apple", "pen"));
        boolean result3 = wordBreak139.wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat"));

        assertTrue(result1);
        assertTrue(result2);
        assertFalse(result3);
    }
}