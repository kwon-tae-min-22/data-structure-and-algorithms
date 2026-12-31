package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ValidParentheses20Test {
    private ValidParentheses20 validParentheses;
    @BeforeEach
    void setUp() {
        validParentheses = new ValidParentheses20();
    }

    @ParameterizedTest
    @CsvSource({
            "()",
            "()[]{}",
            "([])",
    })
    void itShouldReturnTrueWhenIsValidParentheses(String s) {
        boolean result = validParentheses.isValid(s);
        assertTrue(result);
    }
    @ParameterizedTest
    @CsvSource({
            "(]",
            "([)]"
    })
    void itShouldReturnFalseWhenIsNotValidParentheses(String s) {
        boolean result = validParentheses.isValid(s);
        assertFalse(result);
    }
}