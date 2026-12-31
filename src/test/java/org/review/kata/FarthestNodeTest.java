package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FarthestNodeTest {
    private FarthestNode farthestNode;
    @BeforeEach
    void setUp() {
        farthestNode = new FarthestNode();
    }

    @Test
    void solution() {
        int result = farthestNode.solution(6, new int[][] {{3, 6}, {4, 3}, {3, 2}, {1, 3}, {1, 2}, {2, 4}, {5, 2}});
        assertEquals(3, result);
    }
}
