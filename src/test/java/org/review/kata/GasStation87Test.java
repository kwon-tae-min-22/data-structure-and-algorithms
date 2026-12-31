package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GasStation87Test {
    private GasStation87 gasStation87;

    @BeforeEach
    void setUp() {
        gasStation87 = new GasStation87();
    }

    @Test
    void canCompleteCircuit() {
        int[] gas1 = {5, 1, 2, 3, 4};
        int[] cost1 = {4, 4, 1, 5, 1};

        int[] gas2 = {2, 3, 4};
        int[] cost2 = {3, 4, 3};

        int[] gas3 = {5};
        int[] cost3 = {4};

        int[] gas4 = {1,2,3,7,4,8,6};
        int[] cost4 = {3,2,1,6,5,4,8};

        int[] gas5 = {1, 2, 3, 4, 5};
        int[] cost5 = {3, 4, 5, 1, 2};

        int result1 = gasStation87.canCompleteCircuit(gas1, cost1);
        int result2 = gasStation87.canCompleteCircuit(gas2, cost2);
        int result3 = gasStation87.canCompleteCircuit(gas3, cost3);
        int result4 = gasStation87.canCompleteCircuit(gas4, cost4);
        int result5 = gasStation87.canCompleteCircuit(gas5, cost5);

        assertEquals(4, result1);
        assertEquals(-1, result2);
        assertEquals(0, result3);
        assertEquals(1, result4);
        assertEquals(3, result5);
    }
}