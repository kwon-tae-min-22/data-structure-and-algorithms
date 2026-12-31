package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@DisplayName("Test minimum height tree")
class MinimumHeightTreesTest {
    private MinimumHeightTrees54 minimumHeightTrees;

    @BeforeEach
    void setUp() {
        minimumHeightTrees = new MinimumHeightTrees54();
    }

    @Test
    @DisplayName("find min height trees")
    void findMinHeightTrees() {
        int[][] edges = {
                {0, 2}, {1, 2}, {2, 3}, {2, 4},
                {3, 5}, {5, 9}, {4, 6}, {4, 7}, {7, 8}};
        List<Integer> expected = new ArrayList<>(Arrays.asList(2));

        List<Integer> result = minimumHeightTrees.findMinHeightTrees(10, edges);
        assertArrayEquals(expected.toArray((new Integer[0])), result.toArray(new Integer[0]));
    }
}