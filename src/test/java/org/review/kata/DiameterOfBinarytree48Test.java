package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.study.algorithm.TreeNode;
import org.util.TreeTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class DiameterOfBinarytree48Test {
    private DiameterOfBinaryTree48 diameterOfBinaryTree;
    @BeforeEach
    void setUp() {
        diameterOfBinaryTree = new DiameterOfBinaryTree48();
    }

    @Test
    void diameterOfBinaryTree1() {
        TreeNode root = TreeTestUtils.buildTree(new Integer[] {1,2,3,4,5, null, null, null, null, 6, 7});
        int result = diameterOfBinaryTree.diameterOfBinaryTree(root);
        assertEquals(4, result);
    }

    @Test
    void diameterOfBinaryTree2() {
        TreeNode root = TreeTestUtils.buildTree(new Integer[] {1, 2});
        int result = diameterOfBinaryTree.diameterOfBinaryTree(root);
        assertEquals(1, result);
    }
}
