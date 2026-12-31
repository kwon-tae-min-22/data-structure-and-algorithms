package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HouseRobber198Test {
    private HouseRobber198 houseRobber198;
    @BeforeEach
    void setUp() {
        houseRobber198 = new HouseRobber198();
    }

    @Test
    void rob() {
        // Test cases
        assertEquals(4, houseRobber198.rob(new int[] {1, 2, 3, 1}));
        assertEquals(23, houseRobber198.rob(new int[] {2, 7, 9, 16, 1}));
        assertEquals(23, houseRobber198.rob(new int[] {7, 2, 9, 16, 1}));
        assertEquals(24, houseRobber198.rob(new int[] {7, 2, 16, 9, 1}));
        assertEquals(5, houseRobber198.rob(new int[] {5, 5}));
        // Edge cases
        assertEquals(0, houseRobber198.rob(new int[] {}));
        assertEquals(5, houseRobber198.rob(new int[] {5}));
    }
}