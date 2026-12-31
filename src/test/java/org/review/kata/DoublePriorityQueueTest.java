package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DoublePriorityQueueTest {
    private DoublePriorityQueue61 dpq;
    @BeforeEach
    void setUp() {
        dpq = new DoublePriorityQueue61();
    }

    @Test
    void solution() {
        String[] strs1 = {"I 16", "I -5643", "D -1", "D 1", "D 1", "I 123", "D -1"};
        String[] strs2 = {"I -45", "I 653", "D 1", "I -642", "I 45", "I 97", "D 1", "D -1", "I 333"};

        int[] expected1 = {0, 0};
        int[] expected2 = {333, -45};

        int[] result1 = dpq.solution(strs1);
        int[] result2 = dpq.solution(strs2);

        assertArrayEquals(result1, expected1);
        assertArrayEquals(result2, expected2);
    }
}