package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GroupAnagrams05Test {
    private GroupAnagrams05 groupAnagrams05;

    @BeforeEach
    void setUp() {
        groupAnagrams05 = new GroupAnagrams05();
    }

    @Test
    void groupAnagrams() {
        String[] strArr = {"eat", "tea", "tan", "ate", "ant", "cat"};
        List<List<String>> expected = Arrays.asList(
                Arrays.asList("eat", "tea", "ate"),
                List.of("cat"),
                Arrays.asList("tan", "ant")
        );

        List<List<String>> result = groupAnagrams05.groupAnagrams(strArr);

        assertEquals(expected, result);
    }
}