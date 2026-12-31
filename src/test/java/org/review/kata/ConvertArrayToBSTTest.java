package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConvertArrayToBSTTest {
    private ConvertArrayToBST108 convertArrayToBST108;

    @BeforeEach
    void setUp() {
        convertArrayToBST108 = new ConvertArrayToBST108();
    }

    @Test
    void sortedArrayToBST() {
        int[] nums = {-10,-3,0,5,9};
        TreeNode result = convertArrayToBST108.sortedArrayToBST(nums);

        assertEquals(0, result.val);
        assertEquals(-10, result.left.val);
        assertEquals(-3, result.left.right.val);
        assertEquals(5, result.right.val);
        assertEquals(9, result.right.right.val);
    }
}