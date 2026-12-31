package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class Subsets40Test {
    private Subsets40 subsets40;
    @BeforeEach
    void setUp() {
        subsets40 = new Subsets40();
    }

    @Test
    void subsets() {
        int[] nums = {1, 2, 3};
        List<List<Integer>> expected = new ArrayList<>();
        expected.add(List.of()); // Empty subset
        expected.add(List.of(1));
        expected.add(List.of(2));
        expected.add(List.of(3));
        expected.add(Arrays.asList(1, 2));
        expected.add(Arrays.asList(1, 3));
        expected.add(Arrays.asList(2, 3));
        expected.add(Arrays.asList(1, 2, 3));

        List<List<Integer>> results = subsets40.subsets(nums);

        // Sort the result for comparison
        results.forEach(Collections::sort);
        results.sort(Comparator.comparingInt(List::size));

        assertEquals(expected, results);
    }
}