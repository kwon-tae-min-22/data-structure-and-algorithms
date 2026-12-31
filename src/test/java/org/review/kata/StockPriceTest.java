package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StockPriceTest {
    private StockPrice stockPrice;
    @BeforeEach
    void setUp() {
        stockPrice = new StockPrice();
    }

    @Test
    void solution() {
        int[] prices = {1, 2, 3, 2, 3};
        int[] expected = {4, 3, 1, 1, 0};
        assertArrayEquals(expected, stockPrice.solution(prices));
    }
}