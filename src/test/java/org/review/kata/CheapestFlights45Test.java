package org.review.kata;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CheapestFlights45Test {
    private final CheapestFlights45 solution = new CheapestFlights45();

    @Test
    void testBasicCase() {
        // Path: 0 -> 1 -> 3 (cost 700) is within k=1
        // Path: 0 -> 1 -> 2 -> 3 (cost 400) exceeds k=1
        int[][] flights = {{0,1,100}, {1,2,100}, {2,0,100}, {1,3,600}, {2,3,200}};
        assertEquals(700, solution.findCheapestPrice(4, flights, 0, 3, 1));
        assertEquals(700, solution.findCheapestPrice(4, flights, 0, 3, 1));
    }

    @Test
    void testWithMoreStops() {
        // With k=2, we can take the cheaper path: 0 -> 1 -> 2 -> 3 (cost 400)
        int[][] flights = {{0,1,100}, {1,2,100}, {2,0,100}, {1,3,600}, {2,3,200}};
        assertEquals(400, solution.findCheapestPrice(4, flights, 0, 3, 2));
        assertEquals(400, solution.findCheapestPrice(4, flights, 0, 3, 2));
    }

    @Test
    void testDirectFlight() {
        // Direct flight is cheapest
        int[][] flights = {{0,1,100}, {1,2,100}, {0,2,500}};
        assertEquals(200, solution.findCheapestPrice(3, flights, 0, 2, 1));
        assertEquals(200, solution.findCheapestPrice(3, flights, 0, 2, 1));
    }

    @Test
    void testNoPath() {
        // No path from 0 to 3
        int[][] flights = {{0,1,100}, {1,2,100}, {2,0,100}};
        assertEquals(-1, solution.findCheapestPrice(4, flights, 0, 3, 2));
        assertEquals(-1, solution.findCheapestPrice(4, flights, 0, 3, 2));
    }

    @Test
    void testZeroStops() {
        // k=0 means direct flight only
        int[][] flights = {{0,1,100}, {1,2,100}, {0,2,500}};
        assertEquals(500, solution.findCheapestPrice(3, flights, 0, 2, 0));
        assertEquals(500, solution.findCheapestPrice(3, flights, 0, 2, 0));
    }

    @Test
    void testZeroStopsNoDirectFlight() {
        // k=0 but no direct flight
        int[][] flights = {{0,1,100}, {1,2,100}};
        assertEquals(-1, solution.findCheapestPrice(3, flights, 0, 2, 0));
        assertEquals(-1, solution.findCheapestPrice(3, flights, 0, 2, 0));
    }

    @Test
    void testCheaperPathWithMoreStops() {
        // Multiple paths with different costs
        // 0 -> 2: 500 (direct, 0 stops)
        // 0 -> 1 -> 2: 200 (1 stop, cheaper!)
        int[][] flights = {{0,1,100}, {1,2,100}, {0,2,500}};
        assertEquals(200, solution.findCheapestPrice(3, flights, 0, 2, 1));
        assertEquals(200, solution.findCheapestPrice(3, flights, 0, 2, 1));
    }

    @Test
    void testSameSourceAndDestination() {
        // Edge case: src == dst
        int[][] flights = {{0,1,100}};
        assertEquals(0, solution.findCheapestPrice(2, flights, 0, 0, 0));
        assertEquals(0, solution.findCheapestPrice(2, flights, 0, 0, 0));
    }

    @Test
    void testCycle() {
        // Graph with cycle: 0 -> 1 -> 2 -> 0
        // Should not get stuck in infinite loop
        int[][] flights = {{0,1,100}, {1,2,100}, {2,0,100}, {1,3,600}};
        assertEquals(700, solution.findCheapestPrice(4, flights, 0, 3, 1));
        assertEquals(700, solution.findCheapestPrice(4, flights, 0, 3, 1));
    }

    @Test
    void testLargeK() {
        // k is larger than necessary
        int[][] flights = {{0,1,100}, {1,2,100}};
        assertEquals(200, solution.findCheapestPrice(3, flights, 0, 2, 10));
        assertEquals(200, solution.findCheapestPrice(3, flights, 0, 2, 10));
    }

    @Test
    void testMultiplePathsSameCost() {
        // Multiple paths with same cost
        // 0 -> 1 -> 3: 200
        // 0 -> 2 -> 3: 200
        int[][] flights = {{0,1,100}, {1,3,100}, {0,2,100}, {2,3,100}};
        assertEquals(200, solution.findCheapestPrice(4, flights, 0, 3, 1));
        assertEquals(200, solution.findCheapestPrice(4, flights, 0, 3, 1));
    }

    @Test
    void testLeetCodeExample1() {
        // LeetCode Example 1
        int[][] flights = {{0,1,100}, {1,2,100}, {0,2,500}};
        assertEquals(200, solution.findCheapestPrice(3, flights, 0, 2, 1));
        assertEquals(200, solution.findCheapestPrice(3, flights, 0, 2, 1));
    }

    @Test
    void testLeetCodeExample2() {
        // LeetCode Example 2
        int[][] flights = {{0,1,100}, {1,2,100}, {0,2,500}};
        assertEquals(500, solution.findCheapestPrice(3, flights, 0, 2, 0));
        assertEquals(500, solution.findCheapestPrice(3, flights, 0, 2, 0));
    }
}

