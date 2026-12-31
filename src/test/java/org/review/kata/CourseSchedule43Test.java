package org.review.kata;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseSchedule43Test {
    private CourseSchedule43 courseSchedule;

    @Test
    void itShouldReturnTrueWhenCourseIsNotCycliGraph() {
        courseSchedule = new CourseSchedule43();
        int n = 3;
        int[][] prerequisites = {{1, 0}, {2, 1}};

        boolean result = courseSchedule.canFinish(n, prerequisites);
        assertTrue(result);
    }

    @Test
    void itShouldReturnTrueWhenCourseIsNotCycliGraph2() {
        courseSchedule = new CourseSchedule43();
        int n = 2;
        int[][] prerequisites = {{1, 0}};

        boolean result = courseSchedule.canFinish(n, prerequisites);
        assertTrue(result);
    }

    // 이 예시로 공부하기 좋음
    @Test
    void itShouldReturnTrueWhenCourseIsNotCycliGraph3() {
        courseSchedule = new CourseSchedule43();
        int n = 6;
        int[][] prerequisites = {{1, 0}, {2, 1}, {3, 1}, {4, 2}, {4, 3}, {5, 4}};

        boolean result = courseSchedule.canFinish(n, prerequisites);
        assertTrue(result);
    }

    @Test
    void itShouldReturnFalseWhenCourseIsCyclicGraph() {
        courseSchedule = new CourseSchedule43();
        int n = 2;
        int[][] prerequisites = {{1, 0}, {0, 1}};

        boolean result = courseSchedule.canFinish(n, prerequisites);
        assertFalse(result);
    }

    @Test
    void itShouldReturnTrueWhenCourseIsNotCyclicGraphWithMultipleEdges() {
        courseSchedule = new CourseSchedule43();
        int n = 5;
        int[][] prerequisites = {{0, 1}, {1, 2}, {0, 4}, {1, 3}, {3, 4}};

        boolean result = courseSchedule.canFinish(n, prerequisites);
        assertTrue(result);
    }
}