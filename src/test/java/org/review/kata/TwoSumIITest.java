package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TwoSumIITest {
    private TwoSumII167 twoSumII167;
    @BeforeEach
    void setUp() {
        twoSumII167 = new TwoSumII167();
    }

    @Test
    void twoSum() {
        int[] numbers1 = {2, 7, 11, 15};
        int[] numbers2 = {5,25,75};
        int[] numbers3 = {1,2,3,4,4,9,56,90};

        int[] result1 = twoSumII167.twoSum(numbers1, 9);
        int[] result2 = twoSumII167.twoSum(numbers2, 100);
        int[] result3 = twoSumII167.twoSum(numbers3, 8);

        assertArrayEquals(new int[] {1, 2}, result1);
        assertArrayEquals(new int[] {2, 3}, result2);
        assertArrayEquals(new int[] {4, 5}, result3);
    }
}