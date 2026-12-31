package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FibonacciNumber509Test {
    private FibonacciNumber509 fibonacciNumber509;
    @BeforeEach
    void setUp() {
        fibonacciNumber509 = new FibonacciNumber509();
    }

    @Test
    void fib() {
        int result1 = fibonacciNumber509.fib(1);
        int result2 = fibonacciNumber509.fib(2);
        int result3 = fibonacciNumber509.fib(3);
        int result4 = fibonacciNumber509.fib(4);
        int result5 = fibonacciNumber509.fib(5);

        assertEquals(1, result1);
        assertEquals(1, result2);
        assertEquals(2, result3);
        assertEquals(3, result4);
        assertEquals(5, result5);
    }
}