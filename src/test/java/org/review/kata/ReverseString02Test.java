package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReverseString02Test {
    private ReverseString02 reverseString02;

    @BeforeEach
    void setUp() {
        reverseString02 = new ReverseString02();
    }

    @Test
    void reverseString() {
        char[] s = {'h','e','l','l','o'};
        char[] expected = {'o','l','l','e','h'};

        char[] result = reverseString02.reverseString(s);

        assertArrayEquals(expected, result);
    }
}