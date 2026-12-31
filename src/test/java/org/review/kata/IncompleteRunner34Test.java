package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IncompleteRunner34Test {
    private IncompleteRunner34 incompleteRunner34;

    @BeforeEach
    void setUp() {
        incompleteRunner34 = new IncompleteRunner34();
    }

    @Test
    void checker() {
        String[] a1 = {"leo", "kiki", "eden"};
        String[] b1 = {"eden", "kiki"};
        String expected1 = "leo";

        String[] a2 = {"marina", "josipa", "nikola", "vinko", "filipa"};
        String[] b2 = {"marina", "josipa", "nikola", "filipa"};
        String expected2 = "vinko";

        String[] a3 = {"mislav", "stanko", "mislav", "ana"};
        String[] b3 = {"stanko", "ana", "mislav"};
        String expected3 = "mislav";

        String result1 = incompleteRunner34.checker(a1, b1);
        String result2 = incompleteRunner34.checker(a2, b2);
        String result3 = incompleteRunner34.checker(a3, b3);

        assertEquals(expected1, result1);
        assertEquals(expected2, result2);
        assertEquals(expected3, result3);
    }
}