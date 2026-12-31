package org.review.kata;

public class SellStockII122 {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int value = 0;

        for (int i = 1; i < prices.length; i++) {
            if (0 < prices[i] - min) {
                value += prices[i] - min;
                min = prices[i];
            } else {
                min  = Math.min(min, prices[i]);
            }
        }

        return value;
    }
}
