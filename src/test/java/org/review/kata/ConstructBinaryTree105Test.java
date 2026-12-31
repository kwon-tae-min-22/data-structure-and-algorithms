package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.study.algorithm.TreeNode;
import org.util.TreeTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class ConstructBinaryTree105Test {
    private ConstructBinaryTree105 constructBinaryTree105;

    @BeforeEach
    void setUp() {
        constructBinaryTree105 = new ConstructBinaryTree105();
    }

    @Test
    void buildTree() {
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};

        TreeNode value = constructBinaryTree105.buildTree(preorder, inorder);
        TreeNode expected = TreeTestUtils.buildTree(new Integer[] {3, 9, 20, null, null, 15, 7});
        boolean result = TreeTestUtils.isSameTree(value, expected);
        assertTrue(result);
    }

    @Test
    void testBuildTree_singleNode() {
        int[] preorder = {1};
        int[] inorder  = {1};

        TreeNode value    = constructBinaryTree105.buildTree(preorder, inorder);
        TreeNode expected = TreeTestUtils.buildTree(new Integer[] {1});
        boolean result = TreeTestUtils.isSameTree(value, expected);
        assertTrue(result);
    }

    @Test
    void testBuildTree_leftSkewed() {
        // Tree:   4
        //         /
        //        3
        //       /
        //      2
        //     /
        //    1
        int[] preorder = {4, 3, 2, 1};
        int[] inorder  = {1, 2, 3, 4};

        TreeNode value    = constructBinaryTree105.buildTree(preorder, inorder);
        TreeNode expected = TreeTestUtils.buildTree(new Integer[] {4, 3, null, 2, null, 1});
        boolean result = TreeTestUtils.isSameTree(value, expected);
        assertTrue(result);
    }

    @Test
    void testBuildTree_rightSkewed() {
        // Tree: 1
        //         \
        //          2
        //           \
        //            3
        //             \
        //              4
        int[] preorder = {1, 2, 3, 4};
        int[] inorder  = {1, 2, 3, 4};

        TreeNode value    = constructBinaryTree105.buildTree(preorder, inorder);
        TreeNode expected = TreeTestUtils.buildTree(new Integer[] {1, null, 2, null, 3, null, 4});
        boolean result = TreeTestUtils.isSameTree(value, expected);
        assertTrue(result);
    }

    @Test
    void testBuildTree_fullBalanced() {
        // Tree:
        //       4
        //     /   \
        //    2     6
        //   / \   / \
        //  1  3  5  7
        int[] preorder = {4, 2, 1, 3, 6, 5, 7};
        int[] inorder  = {1, 2, 3, 4, 5, 6, 7};

        TreeNode value    = constructBinaryTree105.buildTree(preorder, inorder);
        TreeNode expected = TreeTestUtils.buildTree(
                new Integer[] {4,
                        2, 6,
                        1, 3, 5, 7}
        );
        boolean result = TreeTestUtils.isSameTree(value, expected);
        assertTrue(result);
    }

    @Test
    void testBuildTree_generalCase() {
        // LeetCode example:
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder  = {9, 3, 15, 20, 7};

        TreeNode value    = constructBinaryTree105.buildTree(preorder, inorder);
        TreeNode expected = TreeTestUtils.buildTree(
                new Integer[] {3,
                        9, 20,
                        null, null, 15, 7}
        );
        boolean result = TreeTestUtils.isSameTree(value, expected);
        assertTrue(result);
    }
}