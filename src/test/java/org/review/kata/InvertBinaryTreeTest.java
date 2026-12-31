package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.study.algorithm.TreeNode;
import org.util.TreeTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class InvertBinaryTreeTest {
    private InvertBinaryTree50 invertBinaryTree;

    @BeforeEach
    void setUp() {
        invertBinaryTree = new InvertBinaryTree50();
    }

    @Test
    void invertTree() {
        TreeNode root = TreeTestUtils.buildTree(new Integer[] {1, 2, 3, 4, 5, 6, 7});
        TreeNode expected = TreeTestUtils.buildTree(new Integer[] {1, 3, 2, 7, 6, 5, 4});
        TreeNode result = invertBinaryTree.invertTree(root);
        assertTrue(areTreesEqual(expected, result));
    }

    // 두 트리가 동일한 구조와 값을 가지고 있는지 확인하는 헬퍼 메서드
    private boolean areTreesEqual(TreeNode t1, TreeNode t2) {
        if (t1 == null && t2 == null) return true;
        if (t1 == null || t2 == null) return false;
        if (t1.val != t2.val) return false;

        return areTreesEqual(t1.left, t2.left) && areTreesEqual(t1.right, t2.right);
    }
}