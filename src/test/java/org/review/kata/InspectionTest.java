package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InspectionTest {
    private Inspection75 inspection75;
    @BeforeEach
    void setUp() {
        inspection75 = new Inspection75();
    }

    @Test
    void solution() {
        int[] times = {7, 10};
        long result = inspection75.solution(6, times);
        assertEquals(28, result);
    }
}