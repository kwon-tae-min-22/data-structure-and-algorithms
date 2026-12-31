package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlightTicket42Test {
    private FlightTicket42 flightTicket42;

    @BeforeEach
    void setUp() {
        flightTicket42 = new FlightTicket42();
    }

    @Test
    void solution() {
        String[][] tickets1 = {
                {"ICN", "SFO"},
                {"ICN", "ATL"},
                {"SFO", "ATL"},
                {"ATL", "ICN"},
                {"ATL", "SFO"}
        };
        String[] expected1 = {"ICN", "ATL", "ICN", "SFO", "ATL", "SFO"};

        String[] result1 = flightTicket42.solution(tickets1);

        assertArrayEquals(expected1, result1);
    }
}