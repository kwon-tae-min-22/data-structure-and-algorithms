package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SellStock12Test {
    private
    SellStock12 sellStock;

    @BeforeEach
    void setUp() {
        sellStock = new SellStock12();
    }

    @Test
    void maxProfit() {
        int[] num = {7,1,5,3,6,4};
        int expected = 5;

        int result = sellStock.maxProfit(num);

        assertEquals(expected, result);
    }
}