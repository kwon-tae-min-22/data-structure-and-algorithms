package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReverseInteger7Test {
    private ReverseInteger7 reverseInteger7;

    @BeforeEach
    void setUp() {
        reverseInteger7 =new ReverseInteger7();
    }

    @Test
    void reverse() {
        int result1 = reverseInteger7.reverse(123);
        int result2 = reverseInteger7.reverse(-123);
        int result3 = reverseInteger7.reverse(120);
        int result4 = reverseInteger7.reverse(2147483647);
        int result5 = reverseInteger7.reverse(-2147483648);
        int result6 = reverseInteger7.reverse(-2147483412);
        int result7 = reverseInteger7.reverse(0);

        assertEquals(321, result1);
        assertEquals(-321, result2);
        assertEquals(21, result3);
        assertEquals(0, result4); // Overflow
        assertEquals(0, result5); // Overflow
        assertEquals(-2143847412, result6);
        assertEquals(0, result7);
    }
}