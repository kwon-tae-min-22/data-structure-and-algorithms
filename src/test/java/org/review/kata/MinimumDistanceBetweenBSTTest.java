package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.util.TreeTestUtils;
import org.study.algorithm.TreeNode;

import static org.junit.jupiter.api.Assertions.*;

class MinimumDistanceBetweenBSTTest {
    private MinimumDistanceBetweenBST minimumDistanceBetweenBST;

    @BeforeEach
    void setUp() {
        minimumDistanceBetweenBST = new MinimumDistanceBetweenBST();
    }

    @Test
    void minDiffInBST() {
        TreeNode root1 = TreeTestUtils.buildTree(new Integer[] {4,2,6,1,3});
        TreeNode root2 = TreeTestUtils.buildTree(new Integer[] {1,0,48,null,null,12,49});
        TreeNode root3 = TreeTestUtils.buildTree(new Integer[] {90,69,null,49,89,null,52});

        int result1 = minimumDistanceBetweenBST.minDiffInBST(root1);
        int result2 = minimumDistanceBetweenBST.minDiffInBST(root2);
        int result3 = minimumDistanceBetweenBST.minDiffInBST(root3);

        assertEquals(1, result1);
        assertEquals(1, result2);
        assertEquals(1, result3);
    }
}