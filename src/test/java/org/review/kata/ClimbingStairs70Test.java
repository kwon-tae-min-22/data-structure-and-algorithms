package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClimbingStairs70Test {
    private ClimbingStairs70 climbingStairs70;

    @BeforeEach
    void setUp() {
        climbingStairs70 = new ClimbingStairs70();
    }

    @Test
    void climbStairsT() {
        int result1 = climbingStairs70.climbStairsT(1);
        int result2 = climbingStairs70.climbStairsT(2);
        int result3 = climbingStairs70.climbStairsT(3);
        int result4 = climbingStairs70.climbStairsT(4);

        assertEquals(1, result1);
        assertEquals(2, result2);
        assertEquals(3, result3);
        assertEquals(5, result4);
    }

    @Test
    void climbStairsB() {
        int result1 = climbingStairs70.climbStairsB(1);
        int result2 = climbingStairs70.climbStairsB(2);
        int result3 = climbingStairs70.climbStairsB(3);
        int result4 = climbingStairs70.climbStairsB(4);

        assertEquals(1, result1);
        assertEquals(2, result2);
        assertEquals(3, result3);
        assertEquals(5, result4);
    }
}