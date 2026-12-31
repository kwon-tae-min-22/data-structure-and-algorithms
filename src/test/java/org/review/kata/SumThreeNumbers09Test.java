package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class SumThreeNumbers09Test {
    private SumThreeNumbers09 sumThreeNumbers;

    @BeforeEach
    void setUp() {
        sumThreeNumbers = new SumThreeNumbers09();
    }

    @Test
    void threeSum() {
        int[] arr1 = {-1, 0, 1, 2, -1, -5};
        int[] arr2 = {0, 0, 0, 0};
        int[] arr3 = {0, 0, 0, 0};

        List<List<Integer>> expected1 = new ArrayList<>();
        expected1.add(Arrays.asList(-1, -1, 2));
        expected1.add(Arrays.asList(-1, 0, 1));

        List<List<Integer>> expected2 = new ArrayList<>();
        expected2.add(Arrays.asList(0, 0, 0));

        List<List<Integer>> expected3 = new ArrayList<>();
        expected3.add(Arrays.asList(0, 0, 0));

        List<List<Integer>> result1 = sumThreeNumbers.threeSum(arr1);
        List<List<Integer>> result2 = sumThreeNumbers.threeSum(arr2);
        List<List<Integer>> result3 = sumThreeNumbers.threeSum(arr3);

        assertArrayEquals(expected1.toArray(), result1.toArray());
        assertArrayEquals(expected2.toArray(), result2.toArray());
        assertArrayEquals(expected3.toArray(), result3.toArray());
    }
}