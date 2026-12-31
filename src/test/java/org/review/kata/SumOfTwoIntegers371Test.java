package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SumOfTwoIntegers371Test {
    private SumOfTwoIntegers371 sumOfTwoIntegers371;
    @BeforeEach
    void setUp() {
        sumOfTwoIntegers371 = new SumOfTwoIntegers371();
    }

    @Test
    void getSum1() {
        int result1 = sumOfTwoIntegers371.getSum1(5, 8);
        // 음수의 덧셈
        int result3 = sumOfTwoIntegers371.getSum1(-12, -8);

        assertEquals(13, result1);
        assertEquals(-20, result3);
    }

    @Test
    void getSum2() {
        int result1 = sumOfTwoIntegers371.getSum2(5, 8);
        // 음수의 덧셈
        int result2 = sumOfTwoIntegers371.getSum2(-12, -8);

        assertEquals(13, result1);
        assertEquals(-20, result2);
    }
}