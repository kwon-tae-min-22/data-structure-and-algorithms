package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.util.TreeTestUtils;
import org.study.algorithm.TreeNode;

import static org.junit.jupiter.api.Assertions.*;

class RangeSumOfBST938Test {
    private RangeSumOfBST938 rangeSumOfBST938;

    @BeforeEach
    void setUp() {
        rangeSumOfBST938 = new RangeSumOfBST938();
    }

    @Test
    void rangeSumBST() {
        TreeNode root1 = TreeTestUtils.buildTree(new Integer[] {10, 5, 15, 3, 7, null, 18});
        int result1 = rangeSumOfBST938.rangeSumBST(root1, 7, 15);
        assertEquals(32, result1);
    }
}