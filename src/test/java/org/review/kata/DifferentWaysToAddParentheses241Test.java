package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class DifferentWaysToAddParentheses241Test {
    private DifferentWaysToAddParentheses241 solver;
    @BeforeEach
    void setUp() {
        solver = new DifferentWaysToAddParentheses241();
    }
    /**
     * Helper to compare two lists of Integers as multisets (ignore order, but respect duplicates).
     */
    private void assertListEqualsIgnoringOrder(List<Integer> expected, List<Integer> actual) {
        List<Integer> exp = new ArrayList<>(expected);
        List<Integer> act = new ArrayList<>(actual);
        Collections.sort(exp);
        Collections.sort(act);
        assertEquals(exp, act, "Expected elements (ignoring order) to match");
    }

    @Test
    void example1() {
        String expr = "2-1-1";
        List<Integer> result = solver.diffWaysToCompute(expr);
        List<Integer> expected = Arrays.asList(2, 0);
        assertListEqualsIgnoringOrder(expected, result);
    }

    @Test
    void example2() {
        String expr = "2*3-4*5";
        List<Integer> result = solver.diffWaysToCompute(expr);
        // LeetCode allows any order; the multiset of values should be:
        List<Integer> expected = Arrays.asList(-34, -10, -14, -10, 10);
        assertListEqualsIgnoringOrder(expected, result);
    }

    @Test
    void singleNumber() {
        // no operator → just the number itself
        String expr = "123";
        List<Integer> result = solver.diffWaysToCompute(expr);
        List<Integer> expected = Collections.singletonList(123);
        assertEquals(expected, result);
    }
}