package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.study.algorithm.TreeNode;
import org.util.TreeTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class MaximumDepthOfTree47Test {
    private MaximumDepthOfTree47 maxDepthOfTree;

    @BeforeEach
    void setUp() {
        maxDepthOfTree = new MaximumDepthOfTree47();
    }

    @Test
    void maxDepth() {
        Integer[] input = {3, 9, 20, null, null, 15, 7};
        TreeNode node = TreeTestUtils.buildTree(input);
        int result = maxDepthOfTree.maxDepth(node);
        int expected = 3;
        assertEquals(expected, result);
    }
}