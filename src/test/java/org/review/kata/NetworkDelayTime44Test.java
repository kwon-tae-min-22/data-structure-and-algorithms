package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NetworkDelayTimeTest44 {
    private NetworkDelayTime44 networkDelayTime;

    @BeforeEach
    void setUp() {
        networkDelayTime = new NetworkDelayTime44();
    }

    @Test
    void networkDelayTime() {
        /**
         * 2 ─> 1
         * └──> 3 ─> 4
         */
        int[][] times1 = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        int[][] times2 = {{1, 2, 1}};

        int result1 = networkDelayTime.networkDelayTime(times1, 4, 2);
        int result2 = networkDelayTime.networkDelayTime(times2, 2, 1);

        assertEquals(2, result1);
        assertEquals(1, result2);
    }

    @Test
    void networkDelayTime2() {
        /**
         * 2 ─> 1
         * └──> 3 ─> 4
         * 5 -> 6
         */
        int[][] times1 = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}, {5, 6, 1}};

        int result1 = networkDelayTime.networkDelayTime(times1, 6, 2);

        assertEquals(-1, result1);
    }

    @Test
    void networkDelayTime3() {
         // 1 <─> 2
        int[][] times1 = {{1,2,1},{2,1,3}};
        int result1 = networkDelayTime.networkDelayTime(times1, 4, 2);
        assertEquals(-1, result1);
    }

    @Test
    void networkDelayTime4() {
        /**
         * 2 ─> 1
         * ├──> 3 ─> 4
         * └──> 4
         */
        int[][] times1 = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}, {2, 4, 1}};
        int[][] times2 = {{1, 2, 1}};

        int result1 = networkDelayTime.networkDelayTime(times1, 4, 2);
        int result2 = networkDelayTime.networkDelayTime(times2, 2, 1);

        assertEquals(1, result1);
        assertEquals(1, result2);
    }
}