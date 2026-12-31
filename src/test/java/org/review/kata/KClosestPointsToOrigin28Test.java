package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KClosestPointsToOrigin28Test {
    private KClosestPointsToOrigin28 kClosestPointsToOrigin;

    @BeforeEach
    void setUp() {
        kClosestPointsToOrigin = new KClosestPointsToOrigin28();
    }

    @Test
    void kClosest() {
        int[][] points = {{3, 3}, {5, -1}, {-2, 4}};
        int[][] expected = {{3, 3}, {-2, 4}};
        int k = 2;

        int[][] result = kClosestPointsToOrigin.kClosest(points, k);
        assertArrayEquals(expected, result);
    }
}