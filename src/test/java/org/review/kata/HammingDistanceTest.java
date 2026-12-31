package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HammingDistanceTest {
    private HammingDistance hammingDistance;

    @BeforeEach
    void setUp() {
        hammingDistance = new HammingDistance();
    }

    @Test
    void hammingDistance() {
        int result1 = hammingDistance.hammingDistance(1, 6);
        int result2 = hammingDistance.hammingDistance(3, 6);
        int result3 = hammingDistance.hammingDistance(13, 7);

        assertEquals(3, result1);
        assertEquals(2, result2);
        assertEquals(2, result3);
    }
}