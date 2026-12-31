package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AssignCookies88Test {
    private AssignCookies88 assignCookies;

    @BeforeEach
    void setUp() {
        assignCookies = new AssignCookies88();
    }

    @Test
    void findContentChildren() {
        int[] g1 = {1, 2, 3};
        int[] s1 = {1, 1};

        int[] g2 = {10, 9, 8, 7};
        int[] s2 = {5, 6, 7, 8};

        int[] g3 = {1, 3, 2};
        int[] s3 = {2, 1};

        int result1 = assignCookies.findContentChildren(g1, s1);
        int result2 = assignCookies.findContentChildren(g2, s2);
        int result3 = assignCookies.findContentChildren(g3, s3);

        assertEquals(1, result1);
        assertEquals(2, result2);
        assertEquals(2, result3);
    }
}