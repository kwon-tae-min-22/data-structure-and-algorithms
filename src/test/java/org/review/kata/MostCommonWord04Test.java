package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MostCommonWord04Test {
    private MostCommonWord04 mostCommonWord04;

    @BeforeEach
    void setUp() {
        mostCommonWord04 = new MostCommonWord04();
    }

    @Test
    void mostCommonWord() {
        String s1 = "Ross hit a ball, the hit BALL flew far away after it was hit.";
        String[] banned1 = {"hit"};

        String s2 = "a.";
        String[] banned2 = {};

        String s3 = "Bob. hIt, baLl";
        String[] banned3 = {"bob", "hit"};

        String expected1 = "ball";
        String expected2 = "a";
        String expected3 = "ball";

        String result1 = mostCommonWord04.mostCommonWord(s1, banned1);
        String result2 = mostCommonWord04.mostCommonWord(s2, banned2);
        String result3 = mostCommonWord04.mostCommonWord(s3, banned3);

        assertEquals(expected1, result1);
        assertEquals(expected2, result2);
        assertEquals(expected3, result3);
    }
}