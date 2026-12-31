package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class LetterCombinations36Test {
    private LetterCombinations36 letterCombinations36;
    @BeforeEach
    void setUp() {
        letterCombinations36 = new LetterCombinations36();
    }

    @Test
    void letterCombinations() {
        String digit1 = "23";
        String digit2 = "2";

        List<String> expected1 = new ArrayList<>(Arrays.asList("ad","ae","af","bd","be","bf","cd","ce","cf"));
        List<String> expected2 = new ArrayList<>(Arrays.asList("a","b","c"));

        List<String> result1 = letterCombinations36.letterCombinations(digit1);
        List<String> result2 = letterCombinations36.letterCombinations(digit2);

        assertArrayEquals(expected1.toArray(new String[0]), result1.toArray(new String[0]));
        assertArrayEquals(expected2.toArray(new String[0]), result2.toArray(new String[0]));
    }
}