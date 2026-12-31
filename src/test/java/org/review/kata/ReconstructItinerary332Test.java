package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class ReconstructItinerary332Test {
    private ReconstructItinerary332 reconstructItinerary332;

    @BeforeEach
    void setUp() {
        reconstructItinerary332 = new ReconstructItinerary332();
    }

    @Test
    void testFindItinerary_case1() {
        List<List<String>> tickets = Arrays.asList(
                Arrays.asList("MUC","LHR"),
                Arrays.asList("JFK","MUC"),
                Arrays.asList("SFO","SJC"),
                Arrays.asList("LHR","SFO")
        );

        List<String> expected = Arrays.asList("JFK","MUC","LHR","SFO","SJC");
        List<String> result = reconstructItinerary332.findItinerary(tickets);

        assertEquals(expected, result);
    }

    @Test
    void testFindItinerary_case12() {
        List<List<String>> tickets = Arrays.asList(
                Arrays.asList("JFK", "SFO"),
                Arrays.asList("JFK", "ATL"),
                Arrays.asList("SFO", "JFK"),
                Arrays.asList("ATL", "AAA"),
                Arrays.asList("AAA", "ATL"),
                Arrays.asList("ATL", "NNN"),
                Arrays.asList("NNN", "ATL")
        );

        List<String> expected = Arrays.asList(
                "JFK", "SFO", "JFK", "ATL", "AAA", "ATL", "NNN", "ATL"
        );
        List<String> result = reconstructItinerary332.findItinerary(tickets);

        assertEquals(expected, result);
    }
}