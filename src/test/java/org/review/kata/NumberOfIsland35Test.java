package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumberOfIsland35Test {
    private NumberOfIsland35 numberOfIsland35;

    @BeforeEach
    void setUp() {
        numberOfIsland35 = new NumberOfIsland35();
    }

    @Test
    void numIslands() {
        char[][] grid = {
                {'1','1','1','1','0'},
                {'1','1','0','1','0'},
                {'1','1','0','0','0'},
                {'0','0','0','0','1'}
        };
        int expected = 2;

        int result = numberOfIsland35.numIslands(grid);

        assertEquals(expected, result);
    }
}