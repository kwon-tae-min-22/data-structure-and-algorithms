package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TrappingRainWater08Test {
    private TrappingRainWater08 trappingRain;

    @BeforeEach
    void setUp() {
        trappingRain = new TrappingRainWater08();
    }

    @Test
    void trap() {
        int result1 = trappingRain.trap(new int[] {0,1,0,2,1,0,1,3,2,1,2,1});
        int result2 = trappingRain.trap(new int[] {4,2,0,3,2,5});

        assertEquals(6, result1);
        assertEquals(9, result2);
    }
}