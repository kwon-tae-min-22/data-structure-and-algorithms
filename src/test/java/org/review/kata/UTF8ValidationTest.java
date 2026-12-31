package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UTF8ValidationTest {
    private UTF8Validation393 utf8Validation393;
    @BeforeEach
    void setUp() {
        utf8Validation393 = new UTF8Validation393();
    }

    @Test
    void validUtf8() {
        int[] data1 = {197, 130, 1};
        int[] data2 = {235, 140, 4};

        boolean result1 = utf8Validation393.validUtf8(data1);
        boolean result2 = utf8Validation393.validUtf8(data2);

        assertTrue(result1);
        assertFalse(result2);
    }
}