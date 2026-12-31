package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WayToSchoolTest {
    private WayToSchool wayToSchool;
    @BeforeEach
    void setUp() {
        wayToSchool = new WayToSchool();
    }

    @Test
    void solution() {
        int result1 = wayToSchool.solution(3, 3, new int[][] {{2, 2}});
        int result2 = wayToSchool.solution(3, 3, new int[][] {{2, 1}});
        int result3 = wayToSchool.solution(3, 3, new int[][] {{1, 2}, {2, 1}});

        assertEquals(2, result1);
        assertEquals(3, result2);
        assertEquals(0, result3);
    }

    @Test
    void solution2() {
        int result1 = wayToSchool.solution2(3, 3, new int[][] {{2, 2}});
        int result2 = wayToSchool.solution2(3, 3, new int[][] {{2, 1}});
        int result3 = wayToSchool.solution2(3, 3, new int[][] {{1, 2}, {2, 1}});

        assertEquals(2, result1);
        assertEquals(3, result2);
        assertEquals(0, result3);
    }
}