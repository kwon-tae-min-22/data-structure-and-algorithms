package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SellStockII122Test {
    private SellStockII122 sellStockII122;
    @BeforeEach
    void setUp() {
        sellStockII122 = new SellStockII122();
    }

    @Test
    void maxProfit() {
        int[] prices1 = {7,1,5,3,6,4};
        int[] prices2 = {1,2,3,4,5};
        int[] prices3 = {7,6,4,3,1};

        int result1 = sellStockII122.maxProfit(prices1);
        int result2 = sellStockII122.maxProfit(prices2);
        int result3 = sellStockII122.maxProfit(prices3);

        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
    }
}