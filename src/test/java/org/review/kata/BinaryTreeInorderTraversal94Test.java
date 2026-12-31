package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeInorderTraversal94Test {
    private BinaryTreeInorderTraversal94 btit94;

    @BeforeEach
    void setUp() {
        btit94 = new BinaryTreeInorderTraversal94();
    }

    @Test
    void inorderTraversal_emptyTree() {
        // If the tree is empty (root == null or no nodes inserted),
        // we expect an empty list (or however your code handles an empty tree).
        // For example:
        List<Integer> result = btit94.inorderTraversal(null);
        assertNotNull(result);
        assertTrue(result.isEmpty(), "In-order of an empty tree should be empty.");
    }

    @Test
    void inorderTraversal_smallTree() {
        // Suppose we have a TreeNode-based API:
        // Build a tree manually:
        //         1
        //          \
        //           2
        //          /
        //         3
        // The in-order of this tree is [1, 3, 2].

        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(2);
        root.right.left = new TreeNode(3);

        List<Integer> result = btit94.inorderTraversal(root);
        assertEquals(Arrays.asList(1, 3, 2), result);
    }

    @Test
    void inorderTraversal_balancedTree() {
        // Another example:
        //       4
        //      / \
        //     2   6
        //    / \ / \
        //   1  3 5  7
        //
        // In-order: [1, 2, 3, 4, 5, 6, 7]

        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(7);

        List<Integer> result = btit94.inorderTraversal(root);
        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6, 7), result);
    }

    @Test
    void inorderTraversalWithStackWithStack_emptyTree() {
        List<Integer> result = btit94.inorderTraversalWithStack(null);
        assertNotNull(result);
        assertTrue(result.isEmpty(), "In-order of an empty tree should be empty.");
    }

    @Test
    void inorderTraversalWithStack_smallTree() {
        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(2);
        root.right.left = new TreeNode(3);
        List<Integer> result = btit94.inorderTraversalWithStack(root);
        assertEquals(Arrays.asList(1, 3, 2), result);
    }

    @Test
    void inorderTraversalWithStack_balancedTree() {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(7);
        List<Integer> result = btit94.inorderTraversalWithStack(root);
        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6, 7), result);
    }
}